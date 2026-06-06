package com.itbaizhan.order.serice;

import com.itbaizhan.commons.vo.LivegoodsResult;
import com.itbaizhan.pojo.Order;

/**
 * 订单API接口
 */
public interface OrderService {
    /**
     * 创建订单
     * @param order
     * @return
     */
    LivegoodsResult insertOrder(Order order);

    /**
     * 显示用户所有订单信息
     * @param phone
     * @return
     */
    LivegoodsResult showOrder(String phone);

    /**
     * 根据订单主键获取订单信息
     * @param id 订单主键
     * @return 返回值data中包含订单信息
     */
    LivegoodsResult selectOrderById(Long id);

    /**
     * 修改状态
     * @param id
     * @param state
     * @return
     */
    LivegoodsResult updateStateById(Long id,Integer state);
}
