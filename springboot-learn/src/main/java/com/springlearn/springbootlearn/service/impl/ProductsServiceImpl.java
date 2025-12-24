package com.springlearn.springbootlearn.service.impl;

import com.baomidou.mybatisplus.core.conditions.Wrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.springlearn.springbootlearn.entity.Products;
import com.springlearn.springbootlearn.mapper.ProductsMapper;
import com.springlearn.springbootlearn.service.ProductsService;
import com.springlearn.springbootlearn.service.SysUserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public class ProductsServiceImpl extends ServiceImpl<ProductsMapper, Products> implements ProductsService {
    @Autowired
    private SysUserService sysUserService;
    @Override//标记该方法是对父类或接口中方法的重写
    public List<Products> list(IPage<Products> page, Wrapper<Products> queryWrapper) {

        List<Products> list=super.list(page, queryWrapper);

        //查询关联的用户信息
        list.forEach(item->{//遍历查询结果列表；用途: 为每个农产品对象补充关联的用户信息
            //->用于连接参数和方法体。
            item.setSysUser(sysUserService.getById(item.getUserId()));
        });
        return list;
    }
    @Override
    public List<Map<String, Object>> selectCategoryCount(){
        return baseMapper.selectCategoryCount();
        //用 baseMapper.selectCategoryCount() 从数据库获取分类统计信息
    }

    public List<Products> selectRecommednList(int count){
        //设置随机排序
        QueryWrapper<Products> queryWrapper = new QueryWrapper<>();
        queryWrapper.orderByAsc("rand()");
        Page<Products> page = Page.of(1,count);
            List<Products> products=baseMapper.selectList(page, queryWrapper);
        return products;
        }

}
