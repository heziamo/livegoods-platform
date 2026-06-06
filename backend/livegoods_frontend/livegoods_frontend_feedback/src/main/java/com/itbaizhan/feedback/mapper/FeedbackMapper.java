package com.itbaizhan.feedback.mapper;

import com.itbaizhan.pojo.Feedback;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface FeedbackMapper {

    /**
     * 查询房屋下的所有评论
     * @param id 房屋主键
     * @param pageStart 起始行号
     * @param pageSize 每页大小
     * @return 查询结果
     */
    List<Feedback> selectFeedbackByHouseId(Long id,Integer pageStart,Integer pageSize);

    /**
     * 查询出房屋下有多少条评论
     * @param id
     * @return
     */
    Integer selectCountByHouseId(Long id);

    /**
     * 新增数据
     * @param feedback
     * @return
     */
    int insertFeedback(Feedback feedback);
}
