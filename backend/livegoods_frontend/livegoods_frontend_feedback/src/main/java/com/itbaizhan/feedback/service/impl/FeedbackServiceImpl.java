package com.itbaizhan.feedback.service.impl;

import com.itbaizhan.commons.vo.HasMoreResult;
import com.itbaizhan.commons.vo.LivegoodsResult;
import com.itbaizhan.feedback.mapper.FeedbackMapper;
import com.itbaizhan.feedback.service.FeedbackService;
import com.itbaizhan.order.serice.OrderService;
import com.itbaizhan.pojo.Feedback;
import com.itbaizhan.pojo.Order;
import io.seata.spring.annotation.GlobalTransactional;
import org.apache.dubbo.config.annotation.DubboReference;
import org.apache.dubbo.config.annotation.DubboService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@DubboService
public class FeedbackServiceImpl implements FeedbackService {
    @Autowired
    private FeedbackMapper feedbackMapper;
    // 获取到order服务
    @DubboReference
    private OrderService orderService;
    @Override
    public LivegoodsResult showFeedback(Long id, Integer pageNumber, Integer pageSize) {
        List<Feedback> list = feedbackMapper.selectFeedbackByHouseId(id, pageNumber * pageSize, pageSize);
        list.forEach(feedback -> {
            // 脱敏数据
            String username = feedback.getUsername().replaceAll("(\\d{3})\\d{4}(\\d{4})","$1****$2");
            feedback.setUsername(username);
        });
        HasMoreResult hasMoreResult = new HasMoreResult();
        hasMoreResult.setContents(list);
        // 判断是否还有下一页
        Integer total = feedbackMapper.selectCountByHouseId(id);
        Integer totalPage = total%pageSize==0?total/pageSize:total/pageSize+1;
        if(totalPage>pageNumber+1){
            hasMoreResult.setHasMore(true);
        }else{
            hasMoreResult.setHasMore(false);
        }
        return LivegoodsResult.ok(hasMoreResult);
    }

    @Transactional
    @GlobalTransactional
    @Override
    public LivegoodsResult feedback(Long orderId, String feedback, Integer rate) {
        Feedback fb = new Feedback();
        fb.setComment(feedback);
        fb.setOrderId(orderId);
        fb.setStar(rate);
        LivegoodsResult lg = orderService.selectOrderById(orderId);
        Order order = (Order) lg.getData();
        fb.setHouseId(order.getHouseId());
        fb.setUsername(order.getUserPhone());
        int index = feedbackMapper.insertFeedback(fb);
        if(index==1){
            LivegoodsResult lg2 = orderService.updateStateById(orderId, 2);
//            int i = 5/0;
            if(lg2.getStatus()==200){
                return LivegoodsResult.ok();
            }
        }
        return LivegoodsResult.error("订单评论失败");
    }
}
