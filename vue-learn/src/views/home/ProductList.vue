
<template>
<Header active-name="/products"></Header>
  <div class="container">
<div class="title">
  农产品列表
</div>
    <div class="categories">
      <el-link type="primary" @click="searchProduct('')">全部</el-link>
      <el-link type="primary" v-for="item in categoryList" @click="searchProduct(item.name)">{{item.name}}</el-link>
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
    <el-pagination background layout="prev, pager, next" v-model:page-size="queryParams.pageSize" v-model:current-page="queryParams.pageNum" :total="total" @current-change="loadProducts"/>
  </div>
</template>

<script setup>
import {ref,onMounted} from'vue'
import Header from "@/views/home/Header.vue";
import {listAllcategories}from'@/api/categories.js'
import{listProducts}from '@/api/products.js'

const categoryList=ref([]);//农产品类别列表
const productList=ref([]);
const total=ref(0);//农产品总条数
//查询参数：查询条件，分页参数，排序参数
const queryParams=ref({
  pageNum:1,
  pageSize:8,
  category:'',
});

const searchProduct=category=>{
  queryParams.value.category=category;
  loadProducts();
}

const loadProducts=()=>{
  //查询农产品信息
  listProducts((queryParams.value)).then(res=>{
    productList.value=res.data.list;
    total.value=res.data.total;
  })
}

onMounted(()=>{
  //查询所有农产品类别
  listAllcategories().then(res=>{
  categoryList.value=res.data;
  })
  loadProducts();

})

</script>


<style scoped>

.categories a{
  margin-right:10px ;
}
</style>