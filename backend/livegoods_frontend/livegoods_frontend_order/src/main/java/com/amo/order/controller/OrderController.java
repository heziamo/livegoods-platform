package com.amo.order.controller;

import com.amo.commons.vo.LivegoodsResult;
import com.amo.order.serice.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 订单接口
 */
@RestController
public class OrderController {
    @Autowired
    private OrderService orderService;

    @GetMapping("/order")
    public LivegoodsResult order(String user){
        return orderService.showOrder(user);
    }
}
