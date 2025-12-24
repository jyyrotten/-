
<template>
  <Header active-name="/carts"></Header>
  <div class="container">
    <div class="title">
      我的购物车
    </div>

  <el-table :data="cartList">
    <el-table-column label="商品名称" prop="name"></el-table-column>
    <el-table-column label="图片" prop="image">
      <template #default="scope">
        <el-image :src="scope.row.image" style="width: 50px; height: 50px"/>
      </template>
    </el-table-column>
    <el-table-column label="商品价格" prop="price"></el-table-column>
    <el-table-column label="单位" prop="unit"></el-table-column>
    <el-table-column label="数量" prop="count"></el-table-column>

    <el-table-column label="操作" prop="image">
      <template #default="scope">
        <el-button type="danger"  @click="removeCartItem(scope.row)">删除</el-button>
      </template>
    </el-table-column>
  </el-table>
  <el-pagination style="margin-top: 15px" v-model:current-page="queryParams.pageNum" v-model:page-size="queryParams.pageSize" background layout="prev, pager, next" :total="total" @current-change="loadCartList" />
<div class="order" style="background-color: #eeee; display: flex;align-items: center;padding: 15px 0px;justify-content: flex-end;margin-top:15px ">
  <div style="margin-right: 20px">订单总金额：￥{{ totalMoney }}</div>
  <el-button type="danger" icon="Plus" @click="toAddOrder">确认下单</el-button>
</div>
    <el-dialog title="添加收获人信息" v-model="linkman_Visible" width="800">
      <el-form :model="linkForm" label-width="auto" >
        <el-form-item label="收货人">
          <el-input v-model="linkForm.linkUser" />
        </el-form-item>
        <el-form-item label="联系方式">
          <el-input v-model="linkForm.linkPhone" />
        </el-form-item>
        <el-form-item label="收货地址">
          <el-cascader
              style="width: 100%;"
              v-model="linkForm.tem"
              :options="regionData"
              placeholder="请选择地区"
              clearable
              @change="handleChange"
          />

        </el-form-item>
        <el-form-item label="详细地址">
          <el-input v-model="linkForm.address" />
        </el-form-item>
      </el-form>
      <template #footer>
        <el-button type="success" @click="handleSubmit">提交订单</el-button>
        <el-button type="danger" @click="linkman_Visible=false">取消</el-button>
      </template>
    </el-dialog>


  </div>
</template>

<script setup>
import Header from "@/views/home/Header.vue";
import {ref,computed} from'vue'
import{listCarts,deleteCart}from'@/api/cart.js'
import {ElMessage} from "element-plus";
import{addOrders}from '@/api/order.js'
import{regionData,codeToText} from "element-china-area-data";

const cartList=ref([]);//购物车列表
const total=ref(0);//数据条数
const queryParams=ref({
  pageNum:1,
  pageSize:10
});
const linkman_Visible=ref(false);
const linkForm=ref({});


const totalMoney=computed(()=>{
  let money=0;
  cartList.value.forEach(item=>{
    money+=item.price*item.count;
  })
  return money.toFixed(2);
})

const handleSubmit=()=>{
  //给购物车条目添加收货人相关信息
  cartList.value.forEach(item=>{
    item.linkUser=linkForm.value.linkUser;
    item.linkPhone=linkForm.value.linkPhone;
    item.linkAddress=linkForm.value.linkAddress+linkForm.value.address;
    item.productId=item.goodsId;
  })
  addOrders(cartList.value).then(res => {
    if (res.code === 200) {
      ElMessage.success({ options: "下单成功！" });
      linkman_Visible.value = false;
      loadCartList();
    } else {
      ElMessage.error(res.message);
    }
  });



}

const handleChange = (value) => {
  linkForm.value.linkAddress = value.map((code) => codeToText[code]).join("");
};

const toAddOrder=()=>{
  linkman_Visible.value=true;
}


const removeCartItem=row=>{
  let id=row.id;
  deleteCart(id).then(res=>{
    ElMessage.success("删除成功");
    loadCartList();
  })
}


const loadCartList=()=>{
  listCarts(queryParams.value).then(res=>{
    cartList.value=res.data.list;
    total.value=res.data.total;
  })
}

loadCartList();
</script>


<style scoped>

</style>