package com.itbaizhan.pojo;

import lombok.Data;

import java.io.Serializable;

/**
 * 轮播图实体类
 */
@Data
public class Banner implements Serializable {
    // 主键
    private Long id;
    // 图片地址，不包含nginx地址
    private String url;
    // 显示排序
    private Integer sort;
    // 是否显示
    private Boolean visible;
}
