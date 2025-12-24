package com.springlearn.springbootlearn.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.springlearn.springbootlearn.entity.ProductComment;
import com.springlearn.springbootlearn.mapper.ProductCommentMapper;
import com.springlearn.springbootlearn.service.ProductCommentService;
import org.springframework.stereotype.Service;

@Service
public class ProductCommentServiceImpl extends ServiceImpl<ProductCommentMapper, ProductComment> implements ProductCommentService {
}
