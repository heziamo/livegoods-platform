package com.itbaizhan.seckill.service;

import com.itbaizhan.commons.vo.LivegoodsResult;

/**
 * 秒杀服务API接口
 */
public interface SeckillService {
    public LivegoodsResult buytime(Long id);
    /**
     * 预订功能
     * @param houseId 房屋主键
     * @param phone 预订人手机号
     * @return 预订结果
     */
    LivegoodsResult buyaction(Long houseId,String phone);
}
