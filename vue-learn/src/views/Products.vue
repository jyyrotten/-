
<template>
  <div class="box">
    <el-form :inline="true" :model="queryParams" class="demo-form-inline">

      <el-form-item label="农产品名称">
        <el-input v-model="queryParams.name" placeholder="请输入农产品名称" clearable />
      </el-form-item>

      <el-form-item label="农产品类别">
        <el-select
            v-model="queryParams.category"
            placeholder="请选择类型"
            clearable
            style="width: 200px"
        >
          <el-option v-for="item in categoriesList" :label="item.name" :value="item.name" />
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
      <el-table-column type="selection" prop="id"></el-table-column>
      <el-table-column prop="imageUrl" label="商品图片" width="80">
        <template #default="scope">
          <el-image :src="scope.row.imageUrl" style="width: 50px; height: 50px"></el-image>
        </template>
      </el-table-column>
      <el-table-column prop="id" label="编号" width="180" />
      <el-table-column prop="name" label="商品名称" width="180" />
      <el-table-column prop="category" label="分类" width="180" />
      <el-table-column prop="price" label="价格" />
      <el-table-column prop="unit" label="单位" />
      <el-table-column prop="producer" label="产地" />
      <el-table-column prop="stock" label="库存" />
      <el-table-column label="操作" width="200">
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
  <el-dialog v-model="Visible" :title="title" width="900">
    <el-form :model="form" :leble-width="85" :rules="rules" ref="form1">
      <el-form-item label="商品名称" prop="name">
        <el-input v-model="form.name" autocomplete="off" />
      </el-form-item>



      <el-form-item label="价格" >
        <el-input v-model="form.price" autocomplete="off" />
      </el-form-item>

      <el-form-item label="单位" >
        <el-input v-model="form.unit" autocomplete="off" />
      </el-form-item>

      <el-form-item label="简介" >
        <el-input v-model="form.description" type="textarea" autocomplete="off" />
      </el-form-item>

      <el-form-item label="农产品类别">
        <el-select
            v-model="form.category"
            placeholder="请选择类型"
            clearable
            style="width: 200px"
        >
          <el-option v-for="item in categoriesList" :label="item.name" :value="item.name" />
        </el-select>
      </el-form-item>

      <el-form-item lebel="商品图片">
        <el-row style="width:100%" :gutter="10">
          <el-col :span="20">
            <el-input v-model="form.imageUrl" readonly disabled autocomplete="off" />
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
      <el-form-item label="产地" >
        <el-input v-model="form.producer" autocomplete="off" />
      </el-form-item>
      <el-form-item label="库存" >
        <el-input v-model="form.stock" autocomplete="off" />
      </el-form-item>

      <el-form-item label="详细介绍">
        <div style="border: 1px solid #ccc; width: 100%;">
          <Toolbar
              style="border-bottom: 1px solid #ccc"
              :editor="editorRef"
              :defaultConfig="toolbarConfig"
              :mode="mode"
          />
          <Editor
              style="height: 200px; overflow-y: hidden;"
              v-model="form.content"
              :defaultConfig="editorConfig"
              :mode="mode"
              @onCreated="handleCreated"
          />
        </div>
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
import {reactive,ref,onMounted,shallowRef,onBeforeUnmount} from "vue"
import {listProducts,deleteProducts,addProducts,getProducts,updateProducts} from'@/api/products.js'
import {listAllcategories}from'@/api/categories.js'
import {ElMessage,ElMessageBox} from "element-plus";
import {download} from '@/utils/request.js'
import {Editor,Toolbar} from '@wangeditor/editor-for-vue'
import '@wangeditor/editor/dist/css/style.css'


const ids=ref([]);//选中数据的编号
const Visible=ref(false);//对话框是否可见
const title=ref('添加农产品');//对话框标题
const form=ref({});//表单数据
const form1=ref();//表单引用
const uploadUrl=ref(import.meta.env.VITE_API_BASE_URL+'/sysUser/import')
const categoriesList=ref([]);//类别变量

// 编辑器实例，必须用 shallowRef
const editorRef = shallowRef()
const mode = ref('default')
// 内容 HTML
const toolbarConfig = {}
const editorConfig = { placeholder: '请输入内容...' ,MENU_CONF:{}}
// 上传图片配置
editorConfig.MENU_CONF['uploadImage'] = {
  server: import.meta.env.VITE_API_BASE_URL + '/wang/upload', // 图片上传地址
  headers: {
    token: JSON.parse(sessionStorage.getItem('login_user')).token
  },
  fieldName: 'file'
};

// 组件销毁时，也及时销毁编辑器
onBeforeUnmount(() => {
  const editor = editorRef.value
  if (editor && editor.destroy) {  // 修改这一行
    editor.destroy()
  }
})


//富文本编辑器方法
const handleCreated = (editor) => {
  editorRef.value = editor // 记录 editor 实例，重要！
}


// 修正表单校验规则
const rules=reactive({
  name: [
    { required: true, message: '请输入农产品名', trigger: 'blur' },
  ],
  price: [
    { required: true, message: '请输入价格', trigger: 'blur' }
  ]
});


const formInline=reactive({
  Products: '',
  region: ''
})

onMounted(()=>{
  listAllcategories().then(res=>{
    categoriesList.value = res.data;// 确保赋值给正确的变量
  })
})


//定义分页相关参数
const queryParams=ref({
  pageNum:1,//当前页码
  pageSize:5,//参数不能随便乱写，要和服务端BaseEntity.java中定义的参数一致
})

const data = reactive({
  total:0,//总数据条数
  tableData:[],//农产品列表

})

const avatarUploadSuccess=(res)=>{
  form.value.imageUrl=res.data;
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
  resetForm();
  Visible.value=true;
  title.value='添加农产品';
  //设置农产品 从user->login_user
  let user=JSON.parse(sessionStorage.getItem("login_user"));
  form.value.userId=user.userId;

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
    getProducts(ids.value).then(res => {
      form.value = res.data;
      title.value = '修改农产品';
      Visible.value = true;
    });
  } else {
    // 如果传入了row参数，说明是点击表格行内的编辑按钮
    // 直接使用该行的数据ID
    const id = row.id;
    getProducts(id).then(res => {
      form.value = res.data;
      title.value = '修改农产品';
      Visible.value = true;
    });
  }
}


//重置表单
const resetForm = () => {
  form.value = {

  }
}

const handleSelectionChange = selections => {
  //selection：当前选中的行的数量
  ids.value=[];
  selections.map(item => ids.value.push(item.id))
  console.log(ids.value)
}

//条件查询
const search=() => {
  queryParams.value.pageNum=1;//变成第一页
  getUserList();
}
const reset00=()=>{
  queryParams.value.name='';
  queryParams.value.category='';
  queryParams.value.pageNum=1;//变成第一页
  getUserList();
}

//查询农产品列表,封装成函数
const getUserList = () => {
//发送一个网络请求，用于获取所有数据
  listProducts(queryParams.value).then(res=> {
    if(res.code === 200){
      data.tableData=res.data.list;//数据绑定
      data.total=res.data.total;
    }else{
      ElMessage.error('接口调用异常')
    }
  });
}

//删除农产品
const handleDelete = (row) => {
  let id;
  // 如果是单行删除，使用 row.id；否则使用批量选中的 ids
  if (row && row.id) {
    id = row.id;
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
    deleteProducts(id).then(res => {
      ElMessage.success('删除数据成功！');
      getUserList();
    });
  });
};

//提交表单
const submitForm = () => {
  form1.value.validate(valid => {
    if (valid) {
      if (!form.value.id) {
        // 添加农产品逻辑
        addProducts(form.value).then(res => {
          ElMessage.success('添加农产品成功！');
          Visible.value = false;
          getUserList();
        });
      } else {
        // 编辑农产品逻辑 - 确保id在请求数据中
        updateProducts(form.value).then(res => {
          ElMessage.success('修改农产品成功！');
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