package com.amo.details.mapper;

import com.amo.pojo.House;
import org.apache.ibatis.annotations.Mapper;

/**
 * 详情服务数据访问接口
 */
@Mapper
public interface DetailsMapper {
    /**
     * 根据主键进行查询
     * @param id 主键
     * @return 查询到的结果
     */
    House selectById(Long id);
}
