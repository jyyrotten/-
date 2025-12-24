
<template>
<Header active-name="/index"></Header>
<div class="container">
  <el-carousel :interval="4000" type="card" height="350px" style="margin-top:20px ">
    <el-carousel-item v-for="item in bannerList" :key="item">
     <el-image :src="item.bannerImg"/>
    </el-carousel-item>
  </el-carousel>

<div class="title">
  <h2>最新上架的农产品</h2>
  <el-link type="primary">更多农产品</el-link>
</div>
  <el-row style="margin-top:10px " :gutter="15">
    <el-col :span="6" v-for="item in productList" style="margin-bottom: 10px">
      <el-card shadow="hover">
        <router-link :to="'/details/'+item.id">
          <el-image :src="item.imageUrl" fit="fill" style="width:100%;height:200px"/>
        </router-link>
        <template #footer>
          <div style="margin: 5px 0px;font-size:16px">{{ item.name }}</div>
          <el-text line-clamp="2">
            {{ item.description }}
          </el-text>
        </template>
      </el-card>
    </el-col>

  </el-row>

  <div class="title">
    <h2>农产品推荐</h2>
  </div>
  <el-row style="margin-top:10px " :gutter="15">
    <el-col :span="6" v-for="item in recommendList" style="margin-bottom: 10px">
      <el-card shadow="hover">
        <router-link :to="'/details/'+item.id">
          <el-image :src="item.imageUrl" fit="fill" style="width:100%;height:200px"/>
        </router-link>
        <template #footer>
          <div style="margin: 5px 0px;font-size:16px">{{ item.name }}</div>
          <el-text line-clamp="2">
            {{ item.description }}
          </el-text>
        </template>
      </el-card>
    </el-col>
  </el-row>



</div>
</template>

<script setup>
import {ref,onMounted} from'vue'
import Header from './Header.vue'
import {listAllBanners} from'@/api/banner.js'
import{listProducts,ListRecommendProducts} from "@/api/products.js";

const bannerList=ref([]);//轮播图集合
const productList=ref([]);//最新上架的产品集合
const recommendList=ref([]);//推荐商品集合



onMounted(()=>{
  //查询所有轮播图
  listAllBanners().then(res=>{
    bannerList.value=res.data;
  })
  //查询最新发布的产品
  listProducts({pageNum:1,pageSize:8,"column":"create_time","sort":"desc"}).then(res=>{
    productList.value=res.data.list;
  })

  //查询推荐商品
  ListRecommendProducts().then(res=>{
    recommendList.value=res.data;
  })


})






</script>

<style scoped>
div.title{
  display: flex;
  align-items: center;
  justify-content: space-between;
  border-left: 4px solid #409eff;
  margin-top: 15px;
}
div.title h2{
  font-weight: lighter;
  margin: 5px 0px;
  padding: 0;
  padding-left: 10px;

}
</style>