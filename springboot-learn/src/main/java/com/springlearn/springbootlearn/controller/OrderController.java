package com.springlearn.springbootlearn.controller;


import cn.hutool.core.util.StrUtil;
import com.auth0.jwt.JWT;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.springlearn.springbootlearn.common.Result;
import com.springlearn.springbootlearn.entity.Order;
import com.springlearn.springbootlearn.service.OrderService;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/order")
public class OrderController {
    @Autowired
    private OrderService orderService;

    @PostMapping
    public Result add(@RequestBody List<Order> orders){
        //@RequestBody Order order - 接收客户端发送的订单JSON数据并转换为Order对象
        orderService.saveBatch(orders);
        return Result.success();
    }
    @GetMapping("/list")
    public Result list(HttpServletRequest request, Order order){
        //添加条件: 登录用户  时间段查询  状态
        QueryWrapper<Order> queryWrapper = new QueryWrapper<>();
        String token = request.getHeader("token");
        String userId = JWT.decode(token).getAudience().get(0);
        queryWrapper.eq("user_id", userId);
        queryWrapper.eq(order.getStatus() != null && !"-1".equals(order.getStatus()), "status", order.getStatus());

        queryWrapper.ge(order.getParams() != null && order.getParams().get("begin") != null && StrUtil.isNotBlank(order.getParams().get("begin").toString()), "create_time", order.getParams().get("begin"));
        //order 对象存在有效的 params 属性
        //只有当 params 不为空时，才会继续检查其中的 "begin" 键值
        //避免因 params 为 null 而导致后续的 get("begin") 调用抛出空指针异常
        queryWrapper.le(order.getParams() != null && order.getParams().get("end") != null && StrUtil.isNotBlank(order.getParams().get("end").toString()), "create_time", order.getParams().get("end") + " 23:59:59");

        //设置分页
        Page<Order> page = Page.of(order.getPageNum(), order.getPageSize());
        List<Order> list = orderService.list(page, queryWrapper);

        Map<String, Object> map = new HashMap<>();
        map.put("total", page.getTotal());
        map.put("list", list);

        return Result.success(map);
    }
    @PutMapping
    public Result update(@RequestBody Order order) {
        orderService.updateById(order);
        return Result.success();
    }

    @DeleteMapping("/{id}")
    public Result delete(@PathVariable Long id) {
        orderService.removeById(id);
        return Result.success();
    }

}
