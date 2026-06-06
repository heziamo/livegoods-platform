package com.amo.search.service;

import com.amo.commons.vo.LivegoodsResult;

/**
 * 搜索服务API接口
 */
public interface SearchService {
    /**
     * 搜索内容
     * @param city
     * @param content
     * @param page
     * @param size
     * @return
     */
    LivegoodsResult search(String city,String content,Integer page,Integer size);
}
