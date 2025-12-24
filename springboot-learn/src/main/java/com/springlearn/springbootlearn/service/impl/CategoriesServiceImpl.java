package com.springlearn.springbootlearn.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.springlearn.springbootlearn.entity.Categories;
import com.springlearn.springbootlearn.mapper.CategoriesMapper;
import com.springlearn.springbootlearn.service.CategoriesService;
import org.springframework.stereotype.Service;

@Service
public class CategoriesServiceImpl extends ServiceImpl<CategoriesMapper, Categories> implements CategoriesService {
}
