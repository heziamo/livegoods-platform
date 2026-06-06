package com.itbaizhan.commons.vo;

import lombok.Data;

import java.io.Serializable;

/**
 * info中的信息
 */
@Data
public class DetailsInfoVo implements Serializable {
    private String type,years,level,style,orientation;
}
