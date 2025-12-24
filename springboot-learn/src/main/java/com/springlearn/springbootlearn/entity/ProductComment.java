package com.springlearn.springbootlearn.entity;


import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

@Data
@TableName("r_product_comment")
public class ProductComment extends BaseEntity{
@TableId(type = IdType.AUTO)
  private long id;
  private long userId;
  private long pid;
  private String name;
  private String comment;
  private String createUser;
  private java.sql.Timestamp createTime;


}
