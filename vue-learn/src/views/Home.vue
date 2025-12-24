
<template>
<div >
<el-row :gutter="15" >
  <el-col :span="6">
    <el-card style="max-width: 480px" >
      <template #header>
        <div class="card-header">
          <span>今日营业额</span>
        </div>
      </template>
      <p>￥{{ (daily_data.total || 0).toFixed(2) }}</p>
    </el-card>
  </el-col>
  <el-col :span="6">
    <el-card style="max-width: 480px">
      <template #header>
        <div class="card-header">
          <span>今日订单数量</span>
        </div>
      </template>
      <p>{{  daily_data.order_count }}笔</p>
    </el-card>
  </el-col>
  <el-col :span="6">
    <el-card style="max-width: 480px">
      <template #header>
        <div class="card-header">
          <span>今日新增用户</span>
        </div>
      </template>
      <p>{{  daily_data.user_count }}个</p>
    </el-card>
  </el-col>
  <el-col :span="6">
    <el-card style="max-width: 480px">
      <template #header>
        <div class="card-header">
          <span>今日新增农产品</span>
        </div>
      </template>
      <p>{{ daily_data.product_count }}种</p>
    </el-card>
  </el-col>
</el-row>

  <el-row :span="24">
    <div id="month_order">
    </div>


  </el-row>
  <el-row>
    <el-col :span="10">
      <div id="categories"></div>
    </el-col>
    <el-col :span="14">
      <div id="month_user"></div>
    </el-col>
  </el-row>


  </div>

</template>

<script setup>
import{ref,onMounted} from 'vue'
import{selectDailyData,selectMonthOrder,selectCategoriesCount}from '@/api/dashboard.js'
import * as echarts from 'echarts';

const daily_data = ref({
  total: 0,
  order_count: 0,
  user_count: 0,
  product_count: 0
});
//当日营业额数据
const month_order = ref({
  x_data:[],
  y_data:[]
});

//当日新增用户
const month_user = ref({
  x_data:[],
  y_data:[]
});

const categories = ref([]);

const initCharts =(id,option)=>{
  // 基于准备好的dom，初始化echarts实例
  var chartDom = document.getElementById(id);
  var myChart = echarts.init(chartDom);
  option && myChart.setOption(option);  // 修改这里：options -> option
  return myChart;
}

const option = {
  title: {
    show: true,
    text: '近一个月的营业额'
  },
  xAxis: {
    type: 'category',
    name: '订单日期',
    nameLocation: 'center',
    data: month_order.value.x_data,
  },
  yAxis: {
    type: 'value',
    name: '营业额/元',
    nameLocation: 'center'
  },
  series: [
    {
      data: month_order.value.y_data,
      type: 'bar'
    }
  ]
};

const option2 = {
  title: {
    text: '农产品分类统计'
  },
  legend: {
    orient: 'vertical',
    left: 'auto',
    top:'middle'
  },
  series: [
    {
      name: '农产品分类',  // 修改为有意义的名称
      type: 'pie',
      radius: '50%',
      data: categories.value,
      center: ['60%', '50%'],  // 将饼图向右移动
      left: '50',
    }
  ]
};

 const option3 = {
   title: {
     show: true,
     text: '近一个月的新增用户数量'
   },
   xAxis: {
     type: 'category',
     name: '注册日期',
     nameLocation: 'center',
     data: month_order.value.x_data,
   },
   yAxis: {
     type: 'value',
     name: '数量',
     nameLocation: 'center'
   },
   series: [
     {
       data: month_order.value.y_data,
       type: 'Line'
     }
   ]
};

onMounted(()=>{
  selectDailyData().then(res=>{
    daily_data.value=res.data;
  });

  // 检索当月的营业额
  selectMonthOrder().then(res=>{
    res.data.map(item=>{
      month_order.value.x_data.push(item.order_date);
      month_order.value.y_data.push(item.m);
    });
    // 在数据填充完成后初始化图表
    initCharts("month_order", option);
  });

  //渲染饼图
  selectCategoriesCount().then(res=>{
    res.data.map(item=>{
      categories.value.push(item)
    });
    initCharts("categories",option2);
  });

  //检索当月的新增用户
  // 检索当月的营业额
  selectMonthOrder().then(res=>{
    res.data.map(item=>{
      month_user.value.x_data.push(item.order_date);
      month_user.value.y_data.push(item.m);
    });
    // 在数据填充完成后初始化图表
    initCharts("month_user", option3);
  });

})

</script>

<style scoped>
#month_order,#categories,#month_user{
  height: 320px;
  width: 100%;
  /* 添加以下属性确保容器可见 */
  min-height: 380px;
  min-width: 200px;
}


</style>