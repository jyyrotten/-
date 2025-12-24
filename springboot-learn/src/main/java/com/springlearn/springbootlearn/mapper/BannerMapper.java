package com.springlearn.springbootlearn.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.springlearn.springbootlearn.entity.Banner;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface BannerMapper extends BaseMapper<Banner> {
}//BaseMapper MyBatis-Plus 框架提供的一个核心接口，提供通用的 CRUD（增删改查）操作方法
