package com.springlearn.springbootlearn.controller;


import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.springlearn.springbootlearn.common.Result;
import com.springlearn.springbootlearn.entity.ProductComment;
import com.springlearn.springbootlearn.service.ProductCommentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/comment")
public class ProductCommentController {
    @Autowired
    private ProductCommentService productCommentService;

    @GetMapping("/list")
    public Result list(ProductComment comment){
            return Result.success(productCommentService.list(new QueryWrapper<ProductComment>().eq("pid",comment.getPid())));
        }
}
