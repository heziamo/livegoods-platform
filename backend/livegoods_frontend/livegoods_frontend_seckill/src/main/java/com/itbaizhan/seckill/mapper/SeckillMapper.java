package com.itbaizhan.seckill.mapper;

import org.apache.ibatis.annotations.Mapper;

import java.util.Date;

/**
 * 秒杀服务，数据访问层
 */
@Mapper
public interface SeckillMapper {
    /**
     * 根据主键查询预订时间
     * @param id 房屋主键
     * @return 可以预订的时间
     */
    Date selectBuytimeById(Long id);
}
