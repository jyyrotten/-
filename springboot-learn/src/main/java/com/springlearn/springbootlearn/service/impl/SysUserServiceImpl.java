package com.springlearn.springbootlearn.service.impl;

import cn.hutool.crypto.SecureUtil;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.springlearn.springbootlearn.entity.SysUser;
import com.springlearn.springbootlearn.mapper.SysUserMapper;
import com.springlearn.springbootlearn.service.SysUserService;
import org.springframework.stereotype.Service;

@Service
public class SysUserServiceImpl extends ServiceImpl<SysUserMapper, SysUser> implements SysUserService {
    @Override
    public boolean save(SysUser entity) {
        //对密码进行MD5加密
        entity.setPassword(SecureUtil.md5(entity.getPassword()));
        //SecureUtil.md5(entity.getPassword())entity.getPassword() - 从实体对象中获取的原始明文密码；返回值: 加密后的密码字符串
        return super.save(entity);
    }
}
