
<template>
  <Header active-name="/orders"></Header>
  <div class="container">
    <div class="title">
      我的订单
    </div>


    <div class="box">
      <el-form :inline="true" :model="queryParams" class="demo-form-inline">
        <el-form-item label="开始时间">
          <el-date-picker
              v-model="queryParams.params.begin"
              type="date"
              value-format="YYYY-MM-DD"
              placeholder="开始时间"
          />
        </el-form-item>

        <el-form-item label="结束时间">
          <el-date-picker
              v-model="queryParams.params.end"
              type="date"
              value-format="YYYY-MM-DD"
              placeholder="结束时间"
          />
        </el-form-item>

        <el-form-item>
          <el-button type="primary" icon="Search" @click="loadOrderList">查询</el-button>
          <el-button type="warning" icon="Refresh" @click="reset02">重置</el-button>
        </el-form-item>
      </el-form>

    </div>

    <el-tabs v-model="activeName" class="demo-tabs" @tab-change="handleStatusChange">
      <el-tab-pane label="全部" name="-1"></el-tab-pane>
      <el-tab-pane label="未发货" name="0"></el-tab-pane>
      <el-tab-pane label="已发货" name="1"></el-tab-pane>
      <el-tab-pane label="已收货" name="2"></el-tab-pane>
    </el-tabs>
  <el-table :data="orderList">
    <el-table-column label="订单编号" prop="orderId"></el-table-column>
    <el-table-column label="商品名称" prop="name"></el-table-column>
    <el-table-column label="图片" prop="image">
      <template #default="scope">
        <el-image :src="scope.row.image" style="width: 50px; height: 50px"/>
      </template>
    </el-table-column>
    <el-table-column label="商品价格" prop="price">
      <template #default="scope">
        {{scope.row.price}}/{{scope.row.unit}}
      </template>
    </el-table-column>

    <el-table-column label="数量" prop="count"></el-table-column>
    <el-table-column label="收货人" prop="linkUser"></el-table-column>
    <el-table-column label="联系电话" prop="linkPhone"></el-table-column>
    <el-table-column label="收货地址" prop="linkAddress"></el-table-column>
    <el-table-column label="下单日期" prop="createTime"></el-table-column>
    <el-table-column label="订单状态" prop="image">
      <template #default="scope">
      <el-tag type="info" v-if="scope.row.status==0">未发货</el-tag>
        <el-tag type="warning" v-else-if="scope.row.status==1">已发货</el-tag>
        <el-tag type="success" v-else-if="scope.row.status==2">已收货</el-tag>
      </template>
    </el-table-column>


    <el-table-column label="操作" prop="image">
      <template #default="scope">
        <el-button type="danger"  @click="removeCartItem(scope.row)">删除</el-button>
      </template>
    </el-table-column>
  </el-table>
  <el-pagination style="margin-top: 15px" v-model:current-page="queryParams.pageNum" v-model:page-size="queryParams.pageSize" background layout="prev, pager, next" :total="total" @current-change="loadOrderList" />

  </div>
</template>

<script setup>
import Header from "@/views/home/Header.vue";
import {ref,computed} from'vue'
import{listOrders}from'@/api/order.js'

const orderList=ref([]);//订单列表
const total=ref(0);//数据条数
const queryParams=ref({
  pageNum:1,
  pageSize:10,
  params:{}
});
const linkman_Visible=ref(false);
const linkForm=ref({});
const activeName=ref('-1');

const handleStatusChange = (name) => {
  queryParams.value.status = name;
  loadOrderList();
}

const reset02=()=>{
  queryParams.value={
    pageNum:1,
    pageSize:10,
    params:{}
  }
  loadOrderList();
}

const loadOrderList=()=>{
  listOrders(queryParams.value).then(res=>{
    orderList.value=res.data.list;
    total.value=res.data.total;
  })
}

loadOrderList();
</script>


<style scoped>

</style>