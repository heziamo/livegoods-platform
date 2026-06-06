package com.itbaizhan.hot.mapper;

import com.itbaizhan.pojo.Product;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * 持久层，实现热销和热门
 */
@Mapper
public interface HotMapper {
    /**
     * 按照城市查询销量最高的4个产品。
     * @param city
     * @return
     */
    List<Product> selectSales(String city);

    /**
     * 按照城市查询热门的4个产品
     * @param city 城市
     * @return 查询结果
     */
    List<Product> selectRecommendationByCity(String city);
}
