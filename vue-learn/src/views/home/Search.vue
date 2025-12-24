
<template>
<Header active-name="/products"></Header>
  <div class="container">
<div class="title">
  搜索结果
</div>
    <el-row style="margin-top:10px " :gutter="15">
      <el-col :span="6" v-for="item in productList" style="margin-bottom: 10px">
        <el-card shadow="hover">
          <el-image :src="item.imageUrl" fit="fill" style="width:100%;height:200px"/>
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
import {ref,onMounted,watch} from'vue'
import Header from "@/views/home/Header.vue";
import {useRoute}from 'vue-router'
import{listProducts}from '@/api/products.js'

const route=useRoute();
const productList=ref([]);
const total=ref(0);//农产品总条数
//查询参数：查询条件，分页参数，排序参数
const queryParams=ref({
  pageNum:1,
  pageSize:8,
  category:'',
  name:'',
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
// 修改 watch 监听器中的错误
watch(
    () => route.query,
    (newValue, oldValue) => {
      queryParams.value.name = route.query.words; // 修复：从 word 改为 words
      loadProducts();
    },
    { immediate: true }
);

// 移除 onMounted 中的参数设置
onMounted(()=>{
  loadProducts();
})


</script>


<style scoped>
div.title{
  font-size:25px;
  font-weight: lighter;
  margin: 15px 0px;
  border-bottom:1px solid #eee;
  padding: 10px 0px;
}
.categories a{
  margin-right:10px ;
}
</style>