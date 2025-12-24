package com.springlearn.springbootlearn.controller;


import cn.hutool.core.util.StrUtil;
import com.auth0.jwt.JWT;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.springlearn.springbootlearn.common.Result;
import com.springlearn.springbootlearn.entity.Products;
import com.springlearn.springbootlearn.entity.SysUser;
import com.springlearn.springbootlearn.service.ProductsService;

import com.springlearn.springbootlearn.service.SysUserService;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/products")
public class ProductsController {
    @Autowired
    private ProductsService productsService;
    @Autowired
    private SysUserService sysUserService;

    @GetMapping("/recommendList")
    public Result recommendList(){
        return Result.success(productsService.selectRecommednList(4));
    }

    @GetMapping("/list")
    public Result list(HttpServletRequest request,Products products) {
        //参数类型: Products - 农产品实体类
        //参数名: products - 参数变量名
        // 设置查询条件
        QueryWrapper<Products> queryWrapper = new QueryWrapper<>();//建MyBatis-Plus条件构造器，用于构建动态查询条件
        queryWrapper.like(StrUtil.isNotBlank(products.getName()), "name", products.getName());
        //模糊查询当products.getName()不为空时，添加name LIKE '%value%'条件
        queryWrapper.eq(StrUtil.isNotBlank(products.getCategory()), "category", products.getCategory());
        //精准查询添加category = value条件

     /*   // 获取登录用户的编号，从token中获取
        String token = request.getHeader("token");
        if(StrUtil.isNotBlank(token)){
            String audience = JWT.decode(token).getAudience().get(0);
            SysUser sysUser = sysUserService.getById(Integer.parseInt(audience));
            // 根据用户类型设置不同的查询条件
            if ("普通用户".equals(sysUser.getType())) {
                // 普通用户只能查看自己发布的农产品信息
                queryWrapper.eq("user_id", sysUser.getUserId());
            }
            // 管理员无需额外条件，可以查看所有信息
        }*/

        //设置排序
        queryWrapper.orderBy(StrUtil.isNotBlank(products.getColumn()),"asc".equalsIgnoreCase(products.getSort()), products.getColumn());
        //products.getSort() - 从BaseEntity继承的getter方法，作用: 判断排序方式是否为升序(true为升序，false为降序)
        //trUtil.isNotBlank(products.getColumn())，功能: 条件判断是否需要排序
        //执行: 检查 products 对象的 column 字段是否非空
        //结果: 返回布尔值，决定是否应用排序


        // 设置分页
        Page<Products> page = Page.of(products.getPageNum(), products.getPageSize());
        //Page.of创建分页对象: 用于创建 Page 实例的便捷方法
        List<Products> list = productsService.list(page, queryWrapper);

        Map<String, Object> map = new HashMap<>();
        map.put("total", page.getTotal());
        map.put("list", list);
        return Result.success(map);
    }
//添加
    @PostMapping
    public  Result add(@RequestBody Products products){
        productsService.save(products);// save将 Products 对象数据保存到数据库中
        return Result.success();
    }

    //修改
    @PutMapping
    public  Result update(@RequestBody Products products){
        productsService.updateById(products);//根据主键 ID 更新 Products 对象数据
        return Result.success();
    }
//详情查询
    @GetMapping("/{id}")
    public Result detail(@PathVariable Long id) //detail(@PathVariable Long id)据ID获取单个农产品的详细信息
    {
        return Result.success(productsService.getById(id));
    }
    @DeleteMapping("/{ids}")
    public Result delete(@PathVariable Long[] ids){
        productsService.removeByIds(Arrays.asList(ids));
    return Result.success();
    }


}
