package com.itbaizhan.hot.service;

import com.itbaizhan.commons.vo.LivegoodsResult;

/**
 * 热销和热门接口
 */
public interface HotService {
    /**
     * 显示热销商品
     * @param city
     * @return
     */
    LivegoodsResult showHotSales(String city);

    /**
     * 显示热门推荐商品
     * @param city
     * @return
     */
    LivegoodsResult showRecommendation(String city);
}
