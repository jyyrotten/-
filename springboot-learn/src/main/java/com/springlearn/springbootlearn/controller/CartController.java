package com.springlearn.springbootlearn.controller;


import com.auth0.jwt.JWT;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.springlearn.springbootlearn.common.Result;
import com.springlearn.springbootlearn.entity.Cart;
import com.springlearn.springbootlearn.service.CartService;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import javax.annotation.processing.Generated;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/cart")
public class CartController {
    @Autowired
    private CartService cartService;

    @PostMapping
    public Result add(@RequestBody Cart cart){
        cartService.save(cart);
        return Result.success();
    }

    @GetMapping("/list")
    public Result list(HttpServletRequest request,Cart  cart){
        //查询条件
        String token = request.getHeader("token");
       String userId= JWT.decode( token).getAudience().get(0);
        QueryWrapper<Cart>queryWrapper=new QueryWrapper<>();
        queryWrapper.eq("user_id",userId);

        //设置分页
        Page<Cart> page= Page.of(cart.getPageNum(),cart.getPageSize());
        List<Cart> list= cartService.list(page,queryWrapper);

        Map<String,Object> map=new HashMap<>();
        map.put("total",page.getTotal());
        map.put("list",list);

        return Result.success(map);
    }

    @DeleteMapping("/{ids}")
    public Result delete(@PathVariable Long[] ids) {
    cartService.removeByIds(Arrays.asList(ids));
    return Result.success();
    }
}
