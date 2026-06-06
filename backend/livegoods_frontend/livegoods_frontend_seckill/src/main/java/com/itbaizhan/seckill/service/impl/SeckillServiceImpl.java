package com.itbaizhan.seckill.service.impl;

import com.itbaizhan.commons.vo.LivegoodsResult;
import com.itbaizhan.seckill.mapper.SeckillMapper;
import com.itbaizhan.seckill.service.SeckillService;
import org.apache.dubbo.config.annotation.DubboService;
import org.springframework.amqp.core.AmqpTemplate;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

@DubboService
public class SeckillServiceImpl implements SeckillService {
    @Autowired
    private SeckillMapper seckillMapper;
    // Spring AMQP对象
    @Autowired
    private AmqpTemplate amqpTemplate;
    @Override
    public LivegoodsResult buytime(Long id) {
        Date buytime = seckillMapper.selectBuytimeById(id);
        return LivegoodsResult.ok(buytime.getTime());
    }

    @Override
    public LivegoodsResult buyaction(Long houseId, String phone) {
        // 如果发送的消息超时，未被消费，将不会继续阻塞线程。返回null结果
        Boolean result = (Boolean) amqpTemplate.convertSendAndReceive("livegoods.exchange.seckill","livegoods.queue.seckill",houseId);
        if(result!=null&&result){
            // 说明用户可以预订房屋，创建订单
            Map<String, Object> param = new HashMap<>();
            param.put("id",houseId);
            param.put("phone",phone);
            amqpTemplate.convertAndSend("livegoods.exchange.order","",param);
            return LivegoodsResult.ok();
        }
        return LivegoodsResult.error("预订失败");
    }
}
