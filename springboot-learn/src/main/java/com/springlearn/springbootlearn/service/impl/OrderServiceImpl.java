package com.springlearn.springbootlearn.service.impl;

import cn.hutool.core.date.DateUtil;
import cn.hutool.core.util.RandomUtil;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.springlearn.springbootlearn.common.CustomException;
import com.springlearn.springbootlearn.entity.Order;
import com.springlearn.springbootlearn.entity.Products;
import com.springlearn.springbootlearn.mapper.CartMapper;
import com.springlearn.springbootlearn.mapper.OrderMapper;
import com.springlearn.springbootlearn.mapper.ProductsMapper;
import com.springlearn.springbootlearn.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Collection;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class OrderServiceImpl extends ServiceImpl<OrderMapper, Order> implements OrderService {
    @Autowired
    private ProductsMapper productsMapper;
    @Autowired
    private CartMapper cartMapper;
    @Override
    public Double selectDailyMoney(Date begin, Date end) {
        //查询指定时间范围内的订单总金额
        return baseMapper.selectDailyMoney(begin, end);
    }
    @Override
    public List<Map<String, Object>> selectMonthMoney(Date begin, Date end) {
        return baseMapper.selectMonthMoney(begin, end);
    }
    @Override
    public boolean saveBatch(Collection<Order> entityList) {
        // 判断所购买的农产品库存是否充足，如果不充足，下单失败
        entityList.forEach(order -> {
            Products products = productsMapper.selectById(order.getProductId());
            if (products.getStock() - order.getCount() < 0) {
                throw new CustomException(500, "农产品库存不足，不能下单！");
            }
        });
        // 库存充足则下单（每个产品生成一个订单）：订单号按照规范生成：用户编号+时间戳+4位随机数字
        entityList.forEach(item -> {
            String orderId = item.getUserId() + DateUtil.format(new Date(), "yyyyMMddHHmm") + RandomUtil.randomNumbers(4);
            item.setOrderId(orderId);

            baseMapper.insert(item);
        });
        // 更新商品库存
        entityList.forEach(item -> {
            productsMapper.updateStock(item.getProductId(), item.getCount());
        });
        //并且清空购物车
// 获取要删除的购物车条目的编号
        List<Long> ids = entityList.stream().map(item -> item.getId()).collect(Collectors.toList());
        cartMapper.deleteByIds(ids);

        return true;
    }

}
