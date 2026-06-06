package com.itbaizhan.pojo;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.elasticsearch.annotations.Document;
import org.springframework.data.elasticsearch.annotations.Field;
import org.springframework.data.elasticsearch.annotations.FieldType;

@Data
@Document(indexName = "lg_index")
public class SearchPojo {
    // 主键
    @Id
    @Field(name = "id",type = FieldType.Keyword)
    private String id;
    // 标题
    @Field(name = "title",type = FieldType.Text,analyzer = "ik_max_word")
    private String title;
    // 租赁类型
    @Field(name = "rentType",type = FieldType.Text,analyzer = "ik_max_word")
    private String rentType;
    // 房屋类型
    @Field(name = "houseType",type = FieldType.Text,analyzer = "ik_max_word")
    private String houseType;
    // 图片地址
    @Field(name = "img",type = FieldType.Text)
    private String img;
    // 价格
    @Field(name = "price",type = FieldType.Long)
    private Long price;
    // 城市
    @Field(name = "city",type = FieldType.Keyword)
    private String city;
}
