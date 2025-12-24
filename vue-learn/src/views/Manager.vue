
<template>
<div>
  <!--  头部布局开始-->
  <header>
    <div class="logo">
      <img src="@/assets/logo.svg" alt="">
      乡村振兴助农平台
    </div>

    <div class="nav">
    首页/用户管理
    </div>

    <div class="user">
      <el-dropdown>

        <span class="el-dropdown-link">
           <img src="@/assets/img/avatar.jpg" alt="">
          {{ user.nickname }}
          <el-icon class="el-icon--right">
            <arrow-down />
          </el-icon>
        </span>
        <template #dropdown>
          <el-dropdown-menu>
            <el-dropdown-item>个人信息</el-dropdown-item>
            <el-dropdown-item>修改密码</el-dropdown-item>
            <el-dropdown-item @click="logout">注销登录</el-dropdown-item>

          </el-dropdown-menu>
        </template>
      </el-dropdown>
    </div>
  </header>
  <!--  头部布局结束-->
      <div class="container01">
    <!--  左侧导航开始-->
        <aside>

          <el-menu
              active-text-color="#ffd04b"
              background-color="#545c64"
              class="el-menu-vertical-demo"
              default-active="/manager/home"
              text-color="#fff"
              router
              style="height: calc(100vh - 60px)"
          >

            <el-menu-item index="/manager/home">
              <el-icon><HomeFilled/></el-icon>
              <span>首页</span>
            </el-menu-item>

            <el-sub-menu index="1">
              <template #title>
                <el-icon><location/></el-icon>
                <span>系统管理</span>
              </template>

              <el-menu-item index="2">
                <el-icon><Discount/></el-icon>
                <span>角色管理</span>
              </el-menu-item>

              <el-menu-item index="/manager/user">
                <el-icon><UserFilled/></el-icon>
                <span>用户管理</span>
              </el-menu-item>
            </el-sub-menu>

            <el-sub-menu index="2">
              <template #title>
                <el-icon><location/></el-icon>
                <span>平台管理</span>
              </template>

              <el-menu-item index="/manager/orderManager">
                <el-icon><Discount/></el-icon>
                <span>订单管理</span>
              </el-menu-item>

              <el-menu-item index="/manager/products">
                <el-icon><UserFilled/></el-icon>
                <span>农产品管理</span>
              </el-menu-item>
            </el-sub-menu>
          </el-menu>
        </aside>
    <!--    左侧导航结束-->
        <!--    主显示区域开始-->
        <div class="main">
         <router-view/>
        </div>
        <!--    主显示区域结束-->


      </div>
</div>
</template>

<script setup>
import {Discount, UserFilled} from "@element-plus/icons-vue";
import{ElMessageBox}from 'element-plus'
import {useRouter} from "vue-router";
import{ref}from'vue';


const user=ref({})
const router=useRouter();

const logout=()=>{
ElMessageBox.confirm('确定要注销登录吗？', '提示', {
  confirmButtonText:'确定',
  cancelButtonText:'取消',
  type:'warning'
}).then(res=>{
  sessionStorage.removeItem('login_user');
  router.push({ path: '/login' })
})
}

user.value=JSON.parse(sessionStorage.getItem('login_user'))||{};
</script>

<style scoped>
header{
  height:60px;
  display: flex;
  align-items: center;
  justify-content: center;
}
header div.logo{
  display: flex;
  align-items: center;
  background-color: #545c64;
  color: white;
  font-family: "微软雅黑";
  font-size: 18px;
  padding: 5px 8px;
  margin-right: 20px;
  width: 239px;
  height: 60px;
}
header div.logo img{
  width:40px;
  height:40px;
}
header div.nav{
  flex:1;
  border-bottom: 1px solid #eee;
  height: 100%;
  display: flex;
  align-items: center;
}
header div.user{
padding-right: 15px;
  height:100%;
  border-bottom: 1px solid #eee;
display: flex;
  align-items: center;
}
header div.user img{
  width:30px;
  height:30px;
  border-radius: 50%;
  margin-right: 6px;
}
header div.user .el-dropdown-link{
  display: flex;
  align-items: center;
  outline: none;
  cursor: pointer;
}
.container01{
display: flex;
}
.container01 aside{
width: 240px;

}
.container01 .main{
  flex:1;
  padding:10px;
}

</style>