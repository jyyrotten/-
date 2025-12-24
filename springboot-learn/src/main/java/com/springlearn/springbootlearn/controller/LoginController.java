package com.springlearn.springbootlearn.controller;


import cn.hutool.crypto.SecureUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.springlearn.springbootlearn.common.Result;
import com.springlearn.springbootlearn.entity.SysUser;
import com.springlearn.springbootlearn.service.SysUserService;
import com.springlearn.springbootlearn.utils.TokenUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;
@RestController
public class LoginController {
    @Autowired
    private SysUserService sysUserService; // 确保字段声明正确


    @PostMapping("/login")
    public Result login(@RequestBody Map<String,String> map) {
        //@RequestBody 注解将 HTTP 请求的 Body 内容绑定到方法参数上.
        //Map<String, String> 表示键值对集合，键和值都为字符串类型，通常用于接收用户名和密码等登录信息
        // 根据用户名查询用户信息
        SysUser sysUser = sysUserService.getOne(new QueryWrapper<SysUser>().eq("username", map.get("username")));
       //getOne():MyBatis-Plus提供的方法，用于查询单条记录
        // 判断用户是否存在
        if (sysUser != null) {
            // 检查密码是否正确
            if(sysUser.getPassword().equals(SecureUtil.md5(map.get("password")))){
                //sysUser.getPassword():获取数据库中存储的用户密码（已加密）
                //map.get("password"): 从请求中获取用户输入的明文密码
                //SecureUtil.md5(): 使用Hutool工具将明文密码转换为MD5加密格式
                // 密码正确时生成 token
                String token = TokenUtils.createToken(sysUser.getUserId()+"", sysUser.getPassword());
                //调用 TokenUtils.createToken() 方法生成JWT令牌
                //参数1: sysUser.getUserId()+"" 将用户ID转换为字符串作为载荷
                //参数2: sysUser.getPassword() 使用用户密码作为签名密钥
                //Token设置:sysUser.setToken(token) 将生成的token设置到用户对象中
                sysUser.setToken(token);  // 将 token 设置到用户对象中
                return Result.success(sysUser);
            }
            return Result.error("密码错误");
        }
        return Result.error("账号不存在");
    }


    @PostMapping("/register")
    public Result register(@RequestBody SysUser sysUser) {
        // 设置默认用户类型为"普通用户"
        sysUser.setType("普通用户");
        sysUserService.save(sysUser);//将 SysUser 对象数据保存到数据库中
        return Result.success();
    }

}


