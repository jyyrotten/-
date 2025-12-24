package com.springlearn.springbootlearn.entity;


import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import java.util.Date;


@Data
@TableName("r_products")
public class Products extends BaseEntity{
@TableId(type = IdType.AUTO)
  private Long id;
  private String name;
  private String price;
  private String description;
  private String category;
  private String imageUrl;
  private String producer;
  private String unit;
  private long sellCount;
  private String content;
  private long stock;
  private String status = "0";
  private Long userId;
  @TableField(exist = false)
  private SysUser sysUser;//发布该农产品的用户信息
  private String createUser;
  private Date createTime =  new Date();
  private Date updateTime =  new Date();
  private long deleted;


}
