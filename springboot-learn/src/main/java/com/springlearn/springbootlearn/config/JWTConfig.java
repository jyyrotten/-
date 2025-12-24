package com.springlearn.springbootlearn.config;
import com.springlearn.springbootlearn.common.JWTInterceptor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class JWTConfig implements WebMvcConfigurer
{//WebMvcConfigurer 允许添加拦截器、视图解析器等Web相关配置
    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        //registry 是 InterceptorRegistry 类型的参数用于管理和注册自定义拦截器
        registry.addInterceptor(jwtInterceptor())
                .addPathPatterns("/**")//添加拦截器实例
                .excludePathPatterns("/login","/register","/upload","/api/**","/download/**","/import","/banner/**","/products/list","/products/recommendList","/categories/all","/products/*","comment/**", "/list","/sysUser/import", "/cart" );//导入数据没有权限
    }

    @Bean//创建并管理 JWTInterceptor 实例，使其可以被其他组件通过依赖注入使用
    public JWTInterceptor jwtInterceptor(){//创建并返回 JWTInterceptor 拦截器实例
        return new JWTInterceptor();//实例化JWT拦截器对象
    }
}


