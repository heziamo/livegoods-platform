package com.itbaizhan.banner.mapper;

import com.itbaizhan.pojo.Banner;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * 轮播图数据访问层
 */
@Mapper
public interface BannerMapper {
    /**
     * 按序查询所有可见banner信息
     * @return
     */
    List<Banner> selectBannerVisible();
}
