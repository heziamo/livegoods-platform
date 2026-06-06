package com.itbaizhan.pojo;

import lombok.Data;

import java.io.Serializable;
import java.util.Date;

@Data
public class House implements Serializable {
    // 主键
    private Long id;
    // 标题
    private String title;
    // 租赁类型
    private String rentType;
    // 价格
    private Long price;
    // 房屋类型
    private String houseType;
    // 房屋信息
    private String info;
    // 图片
    private String imgs;
    // 所属城市
    private String city;
    // 允许预定时间
    private Date buyTime;
    // 是否已经被预定
    private Boolean buy;

}
