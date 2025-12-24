
<template>
<Header active-name="/details"></Header>
<div class="container">
  <div class="title">
  农产品详情
</div>
<div class="details">
  <el-image  class="image" :src="product.imageUrl" />
  <div class="info">
    <h3>{{product.name}}</h3>
    <div class="item">
      <label>价格：</label>
      <span>￥{{product.price}}/{{product.unit}}</span>
    </div>
    <div class="item">
      <label>产地：</label>
      <span>{{product.producer}}</span>
    </div>
    <div class="item">
      <label>库存：</label>
      <span>{{product.stock}}</span>
    </div>
    <div class="item"  style="color: #cccc">
      {{product.description}}
    </div>
    <div class="item" style="margin-top:25px ">
      <el-input-number v-model="cartForm.count" :min="1"  style="margin-right: 15px" />

      <el-button type="danger" icon="ShoppingCart" @click="addToCart">加入购物车</el-button>
    </div>

  </div>
</div>

  <el-tabs v-model="activeName"  style="margin-top:20px">
    <el-tab-pane label="商品详情" name="details">
      <div v-html="product.content"></div>
    </el-tab-pane>
    <el-tab-pane label="评价" name="comment">
      <el-form :model="form" label-width="auto" >

        <el-form-item >
          <el-input v-model="form.desc" type="textarea" placeholder="请填写您的评价"/>
        </el-form-item>
        <el-form-item>
          <el-button type="primary">发表评论</el-button>
        </el-form-item>
        </el-form>
      <div class="comments">
        <div class="comment" v-for="item in commentList">
          <div class="user">
            {{ item.createUser}}于 {{ item.createTime }} 发布了评论
          </div>
          <div style="color:brown">{{ item.comment }}</div>
        </div>
      </div>
    </el-tab-pane>
  </el-tabs>

</div>

</template>

<script setup>
import{useRoute}from'vue-router'
import{ref,onMounted} from "vue";
import Header from "@/views/home/Header.vue";
import{getProducts}from '@/api/products.js';
import {listComment}from'@/api/comment.js'
import {addCart} from "@/api/cart.js";
import {getUser} from "@/utils/user.js";
import {ElMessage} from "element-plus";


const route=useRoute();
const product=ref({});//农产品信息
const activeName=ref('details');
const form=ref({});
const commentList=ref([]);//评论信息
const cartForm=ref({
  count:1
});//购物车表单


const addToCart=()=>{
  //判断用户是否登录
let user=getUser();
if(user==null){
  ElMessage.error("请先登录");
  return;
}
  addCart(cartForm.value).then(res=>{
    ElMessage.success("加入购物车成功");
  })
}

onMounted(()=>{
  //查询农产品信息
getProducts(route.params.id).then(res=>{
  product.value=res.data;
  cartForm.value.name=res.data.name;
  cartForm.value.type=res.data.category;
  cartForm.value.price=res.data.price;
  cartForm.value.unit=res.data.unit;
  let user =getUser();
  cartForm.value.userId=user.userId;
  cartForm.value.createUser=user.nickname;
  cartForm.value.goodsId=res.data.id;
  cartForm.value.image=res.data.imageUrl;
})

  //查询评价信息
  listComment(route.params.id).then(res=>{
    commentList.value=res.data;
  })
})

</script>

<style scoped>
.details{
  display: flex;
}
.details .image{
  width:350px;
  height: 270px;
  margin-right: 20px;
}
div.item{
  line-height: 35px;
}
div.item label{
  font-weight: bold;
}

div.comment{
  background-color: #eeee;
  margin-bottom: 5px;
  padding: 10px;
}
div.user{
  margin-bottom: 10px;
}
</style>