package com.springlearn.springbootlearn.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.springlearn.springbootlearn.entity.SysUser;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;
//使用plus不用自定义方法
@Mapper
public interface SysUserMapper extends BaseMapper<SysUser> {

}
