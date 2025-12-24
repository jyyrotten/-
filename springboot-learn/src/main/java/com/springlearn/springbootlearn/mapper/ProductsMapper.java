package com.springlearn.springbootlearn.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.springlearn.springbootlearn.entity.Products;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

import java.util.List;
import java.util.Map;

@Mapper
public interface ProductsMapper extends BaseMapper<Products> {

    //分组统计商品的数量
    @Select("SELECT  category as name,count(id) as value from r_products GROUP BY category")
    public List<Map<String, Object>> selectCategoryCount();

    @Update("update r_products set stock = stock - #{quantity} where id = #{id}")
    public int updateStock(@Param("id") Long id, @Param("quantity") long quantity);


}
