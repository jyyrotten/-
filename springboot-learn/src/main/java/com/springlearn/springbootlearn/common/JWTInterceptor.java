package com.springlearn.springbootlearn.common;

import cn.hutool.core.util.StrUtil;
import com.auth0.jwt.JWT;
import com.auth0.jwt.algorithms.Algorithm;
import com.springlearn.springbootlearn.entity.SysUser;
import com.springlearn.springbootlearn.service.SysUserService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;
@Component
//拦截器
//HandlerInterceptor: Spring MVC提供的拦截器接口
public class JWTInterceptor implements HandlerInterceptor {
    @Autowired//SysUserService 的实现类实例注入到此字段
    private SysUserService sysUserService;
    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        //放过OPTIONS请求，如果对预检请求进行 JWT 验证会导致跨域请求失败
        if("OPTIONS".equalsIgnoreCase(request.getMethod())){
            //equalsIgnoreCase()方法，忽略大小写比较两个字符串是否相等
            return true;
        }
        //获取请求头获取token
        String token = request.getHeader("token");//从HTTP请求头中获取名为"token"的头部信息

        if(StrUtil.isBlank(token)){
            //StrUtil.isBlank(token) 是由 Hutool 工具库 提供的
            token=request.getParameter("token");//从URL查询参数中获取名为"token"的参数值
        }

        if(StrUtil.isBlank(token)){
            //没有token，无权限访问
            throw new CustomException(401,"你没有权限访问该资源");
        }
        //如果有token，则解析token的载荷信息
        String audience=JWT.decode(token).getAudience().get(0);
        //JWT.decode(token): 解码JWT令牌，getAudience(): 获取JWT载荷中的audience字段，get(0): 获取第一个受众值（通常是用户ID）
        SysUser sysUser=sysUserService.getById(Integer.parseInt(audience));//Integer.parseInt(audience): 将字符串形式的用户ID转换为整数
        if(sysUser==null){
            throw new CustomException(401,"你没有权限访问该资源");
        }

        //验证签名
        try{
            JWT.require(Algorithm.HMAC256(sysUser.getPassword())).build().verify(token);
            //Algorithm创建HMAC256算法实例，使用用户密码作为签名密钥
            //build()完成验证器的构建过程
            //verify(token) 方法检查令牌格式是否正确，验证签名是否有效，检查令牌是否过期（如果设置了过期时间）
        }catch(Exception e){
            throw new CustomException(401,"你没有权限访问该资源");
        }

        return true;
    }
}
