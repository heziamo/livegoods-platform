package com.itbaizhan.order.mapper;

import com.itbaizhan.pojo.Order;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface OrderMapper {

    /**
     * 新增订单信息
     * @param order
     * @return
     */
    int insertOrder(Order order);

    /**
     * 根据手机号，查询用户所有订单信息
     * @param phone
     * @return
     */
    List<Order> selectOrderByPhone(String phone);

    /**
     * 根据查询订单信息
     * @param id
     * @return
     */
    Order selectOrderById(Long id);

    /**
     * 修改订单的评论状态
     * @param id
     * @param state
     * @return
     */
    int updateStateById(Long id,Integer state);
}
