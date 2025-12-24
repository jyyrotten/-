package com.springlearn.springbootlearn.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.springlearn.springbootlearn.entity.SysUser;

public interface SysUserService extends IService<SysUser> {
}//IService<SysUser>提供更高级的功能，如批量操作、分页查询等，根据ID增删改查，批量查询，分页查询
