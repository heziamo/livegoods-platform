package com.itbaizhan.rabbitmq.seckill.mapper;

import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface RabbitmqSeckillMapper {

    /**
     * 查询房屋预订状态
     * @param id
     * @return
     */
    Boolean selectBuyById(Long id);

    /**
     * 状态房屋预订状态
     * @param id
     * @return
     */
    int updateBuyById(Long id);
}
