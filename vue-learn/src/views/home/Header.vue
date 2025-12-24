
<template>
<header>
  <div class="logo">
  <img src="@/assets/img/logo.png">
    <h3>乡村振兴平台</h3>
  </div>

  <div class="menu">
  <el-menu
      :default-active="activeName"
      mode="horizontal"
      router
      style="flex: 1; border-bottom: none;"
  >
    <el-menu-item index="/index">首页</el-menu-item>
    <el-menu-item index="/products" >农产品</el-menu-item>
    <el-menu-item index="/carts">我的购物车</el-menu-item>
    <el-menu-item index="/orders">我的订单</el-menu-item>
    <el-menu-item index="/apply">助农申请</el-menu-item>
    <el-menu-item index="/advise">网站公告</el-menu-item>
    <el-menu-item index="/message">在线留言</el-menu-item>
  </el-menu>

  <el-input
      v-model="keyword"
      placeholder="搜索产品"
      style="height: 35px;width: 300px"
      @keyup.enter="searchKeyword"
  >
    <template #append>
      <el-button icon="Search" @click="searchKeyword"/>
    </template>
  </el-input>
  </div>

  <div class="user">
    <el-link v-if="user==null" type="primary" href="/login">登录</el-link>
    <el-dropdown v-else>
        <span class="el-dropdown-link">
          {{ user?.nickname }}
          <el-icon class="el-icon--right">
            <arrow-down />
          </el-icon>
        </span>
      <template #dropdown>
        <el-dropdown-menu>
          <el-dropdown-item>个人中心</el-dropdown-item>
          <el-dropdown-item @click="handleLogout">注销登录</el-dropdown-item>
        </el-dropdown-menu>
      </template>
    </el-dropdown>

  </div>
</header>

</template>

<script setup>
import {ref,defineProps,onMounted}from'vue'
import{ useRouter}from 'vue-router'
import{getUser,removeUser}from'@/utils/user.js'


const router=useRouter();
const user= ref(null);
const keyword= ref('');//搜索的关键词

const handleLogout = () => {
  //清除用户信息
  removeUser();
  user.value=null;
  //跳转到登录页面
  router.push('/index');
};

//获取登录用户信息
user.value=getUser();

const searchKeyword = () => {
  router.push('/search?words=' + keyword.value);
};

//定义一个activeName
const props=defineProps({
  activeName:{
    type:String,
    default:'/index'
  }
})


</script>

<style scoped>
header{
  display: flex;
  align-items: center;
  border-bottom: 1px solid #eee;
  height: 60px;
}
 div.logo img{
  width:45px;
  height:45px;
}
div.logo{
  display: flex;
  width:240px;
}
div.user{
  width: 200px;
 text-align: right;
  padding-right: 25px;
}
div.menu{
  flex:1;
  display: flex;
  align-items: center;
}
.el-dropdown-link{
  outline: none;
  cursor: pointer;
}
</style>