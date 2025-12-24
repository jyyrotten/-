package com.springlearn.springbootlearn.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.springlearn.springbootlearn.entity.Order;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.Date;
import java.util.List;
import java.util.Map;

@Mapper
public interface OrderMapper extends BaseMapper<Order>{
    @Select("SELECT SUM(price * count) FROM r_order where create_time between #{begin} and #{end}")
    //@Param("begin") Date begin；作用: 指定 SQL 中 #{begin} 占位符对应的参数
    //@Param将方法参数与 SQL 语句中的 #{} 占位符进行绑定
    public Double selectDailyMoney(@Param("begin") Date begin, @Param("end")Date end);

    @Select("SELECT DATE_FORMAT(create_time,'%Y-%m-%d') as order_date,sum(price * count) as m from r_order where create_time between #{begin} and #{end} GROUP BY DATE_FORMAT(create_time,'%Y-%m-%d') ORDER BY order_date ASC")
    //@Select用于在接口方法上直接定义 SQL 查询语句
    public List<Map<String,Object>> selectMonthMoney(@Param("begin") Date begin, @Param("end")Date end);
}
