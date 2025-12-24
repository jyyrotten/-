package com.springlearn.springbootlearn.controller;



import cn.hutool.core.date.DateUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.springlearn.springbootlearn.common.Result;
import com.springlearn.springbootlearn.entity.Order;

import com.springlearn.springbootlearn.entity.Products;
import com.springlearn.springbootlearn.entity.SysUser;
import com.springlearn.springbootlearn.service.OrderService;
import com.springlearn.springbootlearn.service.ProductsService;
import com.springlearn.springbootlearn.service.SysUserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/dashboard")
public class DashboardController {

    @Autowired
    private OrderService orderService;//自动注入订单服务，用于查询订单相关统计数据
    @Autowired
    private SysUserService sysUserService;//自动注入用户服务，用于查询用户相关统计数据
    @Autowired
    private ProductsService productsService;//自动注入农产品服务，用于查询产品相关统计数据
@GetMapping("/daily")
    public Result daily_data(){

        Date begin = DateUtil.beginOfDay(new Date());
        Date end = DateUtil.endOfDay(new Date());
    //查询当日营业额
    Double total = orderService.selectDailyMoney(begin, end);//重写在控制层的方法
    //统计今日订单数量
     long order_count = orderService.count(new QueryWrapper<Order>().between("create_time",begin,end));
     //count，MyBatis-Plus 提供的通用查询方法，用于统计满足条件的记录数量
    //QueryWrapper MyBatis-Plus 提供的条件构造器，用于构建查询条件
//统计今日新增用户数量
    long user_count = sysUserService.count(new QueryWrapper<SysUser>().between("create_time",begin,end));
    //今日新增农产品数量
    // 今日新增农产品数量
    long product_count = productsService.count(new QueryWrapper<Products>().between("create_time", begin, end));

    Map<String,Object> map = new HashMap<>();//Java标准库 java.util.HashMap，创建一个键值对集合，用于存储各项统计数据
    map.put("total", total);
    map.put("order_count", order_count);//将当日订单数量存储到map中，键为"order_count"
    map.put("user_count", user_count);
    map.put("product_count", product_count);
    return Result.success(map);
}

@GetMapping("/month_order")
    public Result month_order(){
    Date begin = DateUtil.beginOfMonth(new Date());
    Date end = DateUtil.endOfMonth(new Date());

    List<Map<String,Object>> list =orderService.selectMonthMoney(begin, end);////重写在控制层的方法
    //键类型: String - 表示映射中的键必须是字符串类型
    //值类型: Object - 表示映射中的值可以是任意对象类型
    return Result.success(list);
}

@GetMapping("/categories")
    public Result categories(){
    return Result.success(productsService.selectCategoryCount());
}

}
