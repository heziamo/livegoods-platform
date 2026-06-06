package com.itbaizhan.rabbitmq.seckill.service;

import java.util.Map;

public interface RabbitmqSeckillService {
    Boolean seckill(Long houseId);


    void createOrder(Map<String,Object> param);
}
