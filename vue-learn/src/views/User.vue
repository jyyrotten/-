
<template>
<div class="box">
  <el-form :inline="true" :model="queryParams" class="demo-form-inline">

    <el-form-item label="用户名">
      <el-input v-model="queryParams.username" placeholder="请输入用户名" clearable />
    </el-form-item>

    <el-form-item label="昵称">
      <el-input v-model="queryParams.nickname" placeholder="请输入昵称" clearable />
    </el-form-item>

    <el-form-item label="用户类型">
      <el-select
          v-model="queryParams.type"
          placeholder="请选择类型"
          clearable
          style="width: 200px"
      >
        <el-option label="管理员" value="管理员" />
        <el-option label="普通用户" value="普通用户" />
        <el-option label="助农" value="助农" />
      </el-select>
    </el-form-item>

    <el-form-item>
      <el-button type="primary" icon="Search" @click="search">查询</el-button>
      <el-button type="warning" icon="Refresh" @click="reset00">重置</el-button>
    </el-form-item>
  </el-form>

</div>
  <div class="box" style="display: flex">
    <el-button type="primary" icon="Plus" @click="handleAdd">添加</el-button>
    <el-button type="success" icon="EditPen" @click="handleEdit">修改</el-button>
    <el-button type="info" icon="Remove" @click="handleDelete">批量删除</el-button>
    <el-button type="warning" icon="Download" @click="handleExport">批量导出</el-button>
    <el-upload
        class="upload-demo"
        style="margin-left: 10px"
        :show-file-list="false"
        :on-success="handleImportSuccess"
        :action="uploadUrl"
    >
      <el-button type="danger" icon="Upload">批量导入</el-button>
    </el-upload>

  </div>
  <div class="box">
      <!--展示数据库信息-->
    <el-table :data="data.tableData" style="width: 100%" @selection-change="handleSelectionChange">
      <!--添加复选框-->
      <el-table-column type="selection" prop="userId"></el-table-column>
      <el-table-column prop="avatar" label="头像" width="80">
        <template #default="scope">
          <el-image :src="scope.row.avatar" style="width: 50px; height: 50px"></el-image>
        </template>
      </el-table-column>
      <el-table-column prop="userId" label="编号" width="180" />
      <el-table-column prop="username" label="用户名" width="180" />
      <el-table-column prop="nickname" label="昵称" width="180" />
      <el-table-column prop="type" label="类型" />
      <el-table-column label="操作">
        <template #default="scope"><!--这个scope是关于有多少列的-->
          <el-button size="small" icon="EditPen" @click="handleEdit(scope.row)">
            Edit
          </el-button>
          <el-button
              size="small"
              type="danger"
              icon="Remove"
              @click="handleDelete(scope.row)"
          >
            Delete
          </el-button>
        </template>
      </el-table-column>
    </el-table>
  </div>
  <div class="box">
    <el-pagination background layout="total,sizes,prev, pager, next"
                   :page-sizes="[5,10,20,50]"
                   v-model:page-size="queryParams.pageSize"
                   v-model:current-page="queryParams.pageNum"
                   @current-change="handleCurrentChange"
                   @size-change="handleSizeChange"
                   :total="data.total" />
  </div>
<!--  添加对话框-->
  <el-dialog v-model="Visible" :title="title" width="800">
    <el-form :model="form" :leble-width="85" :rules="rules" ref="form1">
      <el-form-item label="用户名" prop="username">
        <el-input v-model="form.username" autocomplete="off" />
      </el-form-item>



      <el-form-item label="密码" prop="password">
        <el-input v-model="form.password" autocomplete="off" />
      </el-form-item>

      <el-form-item label="昵称" >
        <el-input v-model="form.nickname" autocomplete="off" />
      </el-form-item>

      <el-form-item label="性别" >
        <el-radio-group v-model="form.sex">
          <el-radio value="1" size="default">男</el-radio>
          <el-radio value="0" size="default">女</el-radio>
        </el-radio-group>
      </el-form-item>

      <el-form-item lebel="头像">
        <el-row style="width:100%" :gutter="10">
          <el-col :span="20">
            <el-input v-model="form.avatar" readonly disabled autocomplete="off" />
          </el-col>
          <el-col span="4">
            <el-upload
                action="http://localhost:8080/upload"
                :show-file-list="false"
                :on-success="avatarUploadSuccess"
            >
              <el-button type="primary">上传头像</el-button>
            </el-upload>
          </el-col>
        </el-row>
      </el-form-item>
        <el-form-item label="电话" >
          <el-input v-model="form.phone" autocomplete="off" />
        </el-form-item>

        <el-form-item label="邮箱" >
          <el-input v-model="form.email" autocomplete="off" />
        </el-form-item>

      <el-form-item label="用户类型" >
        <el-select v-model="form.type" placeholder="Please select a zone">
          <el-option label="管理员" value="管理员" />
          <el-option label="普通用户" value="普通用户" />
          <el-option label="助农" value="助农" />
        </el-select>
      </el-form-item>

    </el-form>
    <template #footer>
      <div class="dialog-footer">
        <el-button @click="Visible= false">取消</el-button>
        <el-button type="primary" @click="submitForm">
         确定
        </el-button>
      </div>
    </template>
  </el-dialog>


</template>

<script setup>
import {reactive,ref} from "vue"
import {listuser,deleteuser,adduser,getuser,updateuser} from'@/api/sysuser.js'
import {ElMessage,ElMessageBox} from "element-plus";
import {download} from '@/utils/request.js'
const ids=ref([]);//选中数据的编号
const Visible=ref(false);//对话框是否可见
const title=ref('添加用户');//对话框标题
const form=ref({});//表单数据
const form1=ref();//表单引用
const uploadUrl=ref(import.meta.env.VITE_API_BASE_URL+'/sysUser/import')
//表单校验规则
const rules=reactive({
  username: [
      {required: true, message: '请输入用户名', trigger: 'blur' },
  ],
  password: [
          { required: true, message: '请输入密码', trigger: 'blur' },
          {min:6, message: '密码长度不能小于6位', trigger: 'blur'}
  ]
});

const formInline=reactive({
  user: '',
  region: ''
})

//定义分页相关参数
const queryParams=ref({
  pageNum:1,//当前页码
  pageSize:5,//参数不能随便乱写，要和服务端BaseEntity.java中定义的参数一致
})

const data = reactive({
  total:0,//总数据条数
  tableData:[],//用户列表

})

const avatarUploadSuccess=(res)=>{
  form.value.avatar=res.data;
}

const handleCurrentChange = (val) => {
getUserList();
}

const handleSizeChange = (val) => {
  queryParams.value.pageNum=1;
  getUserList();
}
//导出
const handleExport=()=>{
  download("/sysUser/export",queryParams.value)
}
const handleAdd = () => {
  Visible.value=true;
  title.value='添加用户';
  resetForm();
}
//批量导入
const handleImportSuccess=(res)=>{
  ElMessage.success("导入成功，共导入"+res.data+"条数据");
}

const handleEdit = (row) => {
  // 如果没有传入row参数，说明是点击顶部的编辑按钮
  if (!row) {
    // 检查是否有选中的数据
    if (ids.value.length === 0) {
      ElMessage.error("请选择要修改的数据");
      return;
    }
    // 使用选中的ID获取数据
    getuser(ids.value).then(res => {
      form.value = res.data;
      title.value = '修改用户';
      Visible.value = true;
    });
  } else {
    // 如果传入了row参数，说明是点击表格行内的编辑按钮
    // 直接使用该行的数据ID
    const id = row.userId;
    getuser(id).then(res => {
      form.value = res.data;
      title.value = '修改用户';
      Visible.value = true;
    });
  }
}


//重置表单
const resetForm = () => {
  form.value = {
    username: '',
    password: '',
    nickname: '',
    sex: '',
    phone: '',
    email: '',
    type: '',
    avatar: '',
  }
}

const handleSelectionChange = selections => {
  //selection：当前选中的行的数量
  ids.value=[];
  selections.map(item => ids.value.push(item.userId))
  console.log(ids.value)
}

//条件查询
 const search=() => {
  queryParams.value.pageNum=1;//变成第一页
  getUserList();
}
const reset00=()=>{
  queryParams.value.username='';
  queryParams.value.nickname='';
  queryParams.value.type='';
  queryParams.value.pageNum=1;//变成第一页
  getUserList();
}

//查询用户列表,封装成函数
const getUserList = () => {
//发送一个网络请求，用于获取所有数据
  listuser(queryParams.value).then(res=> {
    if(res.code === 200){
      data.tableData=res.data.list;//数据绑定
      data.total=res.data.total;
    }else{
      ElMessage.error('接口调用异常')
    }
  });
}

//删除用户
const handleDelete = (row) => {
  let id;
  // 如果是单行删除，使用 row.userId；否则使用批量选中的 ids
  if (row && row.userId) {
    id = row.userId;
  } else {
    id = ids.value;
    if (id.length === 0) {
      ElMessage.warning('请选择要删除的数据！');
      return;
    }
  }
  ElMessageBox.confirm(
      '确定要删除编号是' + (Array.isArray(id) ? id.join(', ') : id) + '的数据吗？',
      '提示',
      {
        confirmButtonText: '确定',
        cancelButtonText: '取消',
        type: 'warning'
      }
  ).then(() => {
    deleteuser(id).then(res => {
      ElMessage.success('删除数据成功！');
      getUserList();
    });
  });
};

//提交表单
const submitForm = () => {
  form1.value.validate(valid => {
    if (valid) {
      if (!form.value.userId) {
        // 添加用户逻辑
        adduser(form.value).then(res => {
          ElMessage.success('添加用户成功！');
          Visible.value = false;
          getUserList();
        });
      } else {
        // 编辑用户逻辑 - 确保userId在请求数据中
        updateuser(form.value).then(res => {
          ElMessage.success('修改用户成功！');
          Visible.value = false;
          getUserList();
        });
      }
      // 重置表单验证状态
      form1.value.resetFields();
    }
  });
};




getUserList();

</script>

<style scoped>

</style>