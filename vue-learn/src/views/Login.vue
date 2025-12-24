
<template>
  <div class="main">
    <div class="login-box">
      <h2 style="text-align: center; font-weight:200;font-size: 25px;">请登录系统</h2>
      <el-form :model="form" :rules="rules"label-width="auto" ref="loginForm">
        <el-form-item prop="username">
          <el-input v-model="form.username" autofocus prefix-icon="User" placeholder="请输入用户名"/>
        </el-form-item>

        <el-form-item prop="password">
          <el-input
              v-model="form.password"
              type="password"
              @keyup.enter.native="handleLogin"
              show-password
              prefix-icon="Lock"
              placeholder="请输入密码"
          />
        </el-form-item>

        <el-form-item>
          <el-button type="primary"  style="width:100%" @click="handleLogin">登录系统</el-button>
        </el-form-item>
      </el-form>

      <div style="text-align: right;">
        没有账号，<router-link to="/register">去注册</router-link>
      </div>
    </div>
  </div>
</template>


<script setup>
import{ reactive,ref}  from "vue";
import {login} from "@/api/login.js";
import {ElMessage} from "element-plus";
import{useRouter}from 'vue-router'
import{storeUser}from '@/utils/user.js'
const router=useRouter();
const form =reactive( {
  username: '',
  password: ''
})//表单数据
const loginForm=ref();//表单引用
//表单校验规则
const rules=reactive({
  username:[
    {required:true,message:"请输入用户名" ,trigger:'blur'}
  ],
  password:[
    {required:true,message:"请输入密码" ,trigger:'blur'},

  ]
});

//处理用户登录
  const handleLogin=()=>{
  loginForm.value.validate(valid=>{
    if(valid){
    login(form).then(res=>{
      if(res.code===500){
      ElMessage.error("登录失败"+res.message);
      }else{
        //将用户信息存储到本地存储
      storeUser(res.data);
        //判断登录用户的身份类型
        if(res.data.type =='普通用户'){
          router.push({ path: '/index' })
        }else{
          router.push({ path: '/manager/home' })
        }
      }
    })
    }
  })
  }

</script>

<style scoped>
.main{
  width: 100%;
  height:calc(100vh);
  background: url("@/assets/img/login_bg.jpg") no-repeat center;
  background-size:cover ;
  display: flex;
  align-items: center;
  justify-content: center;
}
.login-box{
  width: 400px;
  height: 320px;
  background-color: white;
  border-radius: 5px;
  padding: 15px;
}
</style>