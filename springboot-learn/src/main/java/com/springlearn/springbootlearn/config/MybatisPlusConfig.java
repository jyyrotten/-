package com.springlearn.springbootlearn.config;

import com.baomidou.mybatisplus.annotation.DbType;
import com.baomidou.mybatisplus.extension.plugins.MybatisPlusInterceptor;
import com.baomidou.mybatisplus.extension.plugins.inner.PaginationInnerInterceptor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class MybatisPlusConfig {
    //分页插件
    @Bean
    public MybatisPlusInterceptor mybatisPlusInterceptor() {
        //返回值: MybatisPlusInterceptor - MyBatis-Plus核心拦截器
        MybatisPlusInterceptor interceptor = new MybatisPlusInterceptor();
        //创建MyBatis-Plus拦截器实例，用于添加各种内部拦截器
        interceptor.addInnerInterceptor(new PaginationInnerInterceptor(DbType.MYSQL));
        //addInnerInterceptor()，来源: MybatisPlusInterceptor 类的方法，作用: 向MyBatis-Plus拦截器中添加内部拦截器
        //PaginationInnerInterceptor 是 MyBatis-Plus 提供的分页拦截器，自动分页处理: 拦截 SQL 查询语句，自动添加分页逻辑，数据库适配: 根据不同数据库类型生成相应的分页 SQL 语句
        return interceptor;
    }
}
