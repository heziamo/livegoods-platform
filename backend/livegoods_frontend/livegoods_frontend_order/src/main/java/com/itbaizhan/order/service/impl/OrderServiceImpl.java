package com.itbaizhan.order.service.impl;

import com.itbaizhan.commons.vo.LivegoodsResult;
import com.itbaizhan.order.mapper.OrderMapper;
import com.itbaizhan.order.serice.OrderService;
import com.itbaizhan.pojo.Order;
import io.seata.spring.annotation.GlobalTransactional;
import org.apache.dubbo.config.annotation.DubboService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Random;

@DubboService
public class OrderServiceImpl implements OrderService {
    @Autowired
    private OrderMapper orderMapper;
    @Override
    public LivegoodsResult insertOrder(Order order) {
        // 生成订单主键
        long time = System.currentTimeMillis();
        Random random = new Random();
        Long id = Long.parseLong(time+""+random.nextInt(100));
        order.setId(id);
        int index = orderMapper.insertOrder(order);
        if(index==1){
            return LivegoodsResult.ok();
        }
        return LivegoodsResult.error("创建订单失败");
    }

    @Override
    public LivegoodsResult showOrder(String phone) {
        List<Order> list = orderMapper.selectOrderByPhone(phone);
        return LivegoodsResult.ok(list);
    }

    @Override
    public LivegoodsResult selectOrderById(Long id) {
        Order order = orderMapper.selectOrderById(id);
        return LivegoodsResult.ok(order);
    }

    @Transactional
    @GlobalTransactional
    @Override
    public LivegoodsResult updateStateById(Long id, Integer state) {
        int index = orderMapper.updateStateById(id, state);
        if(index==1){
            return LivegoodsResult.ok();
        }
        return LivegoodsResult.error("修改订单状态失败");
    }

    public static void main(String[] args) {
        int length = (System.currentTimeMillis() + "").length();
        System.out.println(length);
    }
}
