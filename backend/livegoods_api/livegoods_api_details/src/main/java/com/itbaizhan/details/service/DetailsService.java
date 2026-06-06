package com.itbaizhan.details.service;

import com.itbaizhan.commons.vo.LivegoodsResult;

/**
 * 详情服务API接口
 */
public interface DetailsService {
    /**
     * 显示房屋详情
     * @param id 房屋主键
     * @return 视图数据
     */
    LivegoodsResult showHouseDetails(Long id);

    /**
     * 清除房屋缓存
     * @param id
     * @return
     */
    LivegoodsResult clearHouseCache(Long id);
}
