package com.itbaizhan.pojo;

import lombok.Data;

import java.io.Serializable;

@Data
public class Feedback implements Serializable {
    // 主键
    private Long id;
    // 评论内容
    private String comment;
    // 评星
    private Integer star;
    // 用户名
    private String username;
    // 所属房屋
    private Long houseId;
    // 订单
    private Long orderId;

}
