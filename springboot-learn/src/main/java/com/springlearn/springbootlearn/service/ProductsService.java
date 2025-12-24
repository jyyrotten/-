package com.springlearn.springbootlearn.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.springlearn.springbootlearn.entity.Products;

import java.util.List;
import java.util.Map;

public interface ProductsService extends IService<Products> {
    public List<Map<String, Object>> selectCategoryCount();

    /**
     * 查询推荐列表
     * @param count 商品数量
     * @return
     */
    public List<Products> selectRecommednList(int count);
}
