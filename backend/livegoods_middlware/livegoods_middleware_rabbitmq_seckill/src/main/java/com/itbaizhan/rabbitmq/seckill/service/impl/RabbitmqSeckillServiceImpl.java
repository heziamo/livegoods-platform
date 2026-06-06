package com.itbaizhan.rabbitmq.seckill.service.impl;

import com.itbaizhan.commons.vo.DetailsVo;
import com.itbaizhan.commons.vo.LivegoodsResult;
import com.itbaizhan.details.service.DetailsService;
import com.itbaizhan.order.serice.OrderService;
import com.itbaizhan.pojo.Order;
import com.itbaizhan.rabbitmq.seckill.mapper.RabbitmqSeckillMapper;
import com.itbaizhan.rabbitmq.seckill.service.RabbitmqSeckillService;
import org.apache.dubbo.config.annotation.DubboReference;
import org.apache.dubbo.config.annotation.DubboService;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.Map;

@DubboService
public class RabbitmqSeckillServiceImpl implements RabbitmqSeckillService {
    @Autowired
    private RabbitmqSeckillMapper rabbitmqSeckillMapper;
    // 从注册中心获取到远程接口对象
    @DubboReference
    private DetailsService detailsService;
    // 从注册中心获取到Order接口
    @DubboReference
    private OrderService orderService;
    // 监听指定的队列
    @RabbitListener(queues = "livegoods.queue.seckill")
    @Override
    public Boolean seckill(Long houseId) {
        System.out.println("成功消费消息:"+houseId);
        LivegoodsResult lg = detailsService.showHouseDetails(houseId);
        DetailsVo detailsVo = (DetailsVo) lg.getData();
        if(detailsVo.getBuy()){// 如果if成立，如果已经预定
            return false;
        }
        // 如果缓存数据没有被预定
        // 严谨校验，判断数据库中buy是否为1
        Boolean result = rabbitmqSeckillMapper.selectBuyById(houseId);
        if(result){
            detailsService.clearHouseCache(houseId);
            detailsService.showHouseDetails(houseId);
            return false;
        }
        // 说明缓存和数据库中都表名房屋还没有被预定
        int index = rabbitmqSeckillMapper.updateBuyById(houseId);
        if(index==1){
            detailsService.clearHouseCache(houseId);
            detailsService.showHouseDetails(houseId);
            return true;
        }
        return false;
    }

    @RabbitListener(queues = "livegoods.queue.order")
    @Override
    public void createOrder(Map<String, Object> param) {
        System.out.println("创建订单参数："+param);
        Long id = Long.parseLong(param.get("id").toString());
        String phone = param.get("phone").toString();
        // 参数
        Order order = new Order();
        order.setUserPhone(phone);
        order.setHouseId(id);
        // 通过服务调用获取
        LivegoodsResult lg = detailsService.showHouseDetails(id);
        DetailsVo detailsVo = (DetailsVo) lg.getData();
        // 把DetailsVo中内容设置到Order对象中
        order.setImg(detailsVo.getImgs()[0]);
        order.setHouseTitle(detailsVo.getTitle());
        order.setRentType(detailsVo.getRentType());
        order.setHouseType(detailsVo.getHouseType());
        order.setPrice(detailsVo.getPrice());
        order.setCommentState(0);
        orderService.insertOrder(order);
    }
}
