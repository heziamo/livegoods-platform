package com.itbaizhan.feedback.service;

import com.itbaizhan.commons.vo.LivegoodsResult;

public interface FeedbackService {
    /**
     * 显示房屋评论
     * @param id
     * @param pageNumber
     * @param pageSize
     * @return
     */
    LivegoodsResult showFeedback(Long id,Integer pageNumber,Integer pageSize);

    /**
     * 评论业务
     * @param orderId
     * @param feedback
     * @param rate
     * @return
     */
    LivegoodsResult feedback(Long orderId,String feedback,Integer rate);
}
