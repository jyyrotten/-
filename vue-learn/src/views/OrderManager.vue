<template>
  <div class="box">
    <el-form :inline="true" :model="queryParams" class="demo-form-inline">
      <el-form-item label="订单编号">
        <el-input v-model="queryParams.orderId" placeholder="请输入订单编号" clearable />
      </el-form-item>

      <el-form-item label="订单状态">
        <el-select v-model="queryParams.status" placeholder="请选择状态" clearable>
          <el-option label="未发货" value="0" />
          <el-option label="已发货" value="1" />
          <el-option label="已收货" value="2" />
        </el-select>
      </el-form-item>

      <el-form-item label="下单时间">
        <el-date-picker
            v-model="queryParams.params.begin"
            type="date"
            value-format="YYYY-MM-DD"
            placeholder="开始时间"
        />
      </el-form-item>

      <el-form-item label="至">
        <el-date-picker
            v-model="queryParams.params.end"
            type="date"
            value-format="YYYY-MM-DD"
            placeholder="结束时间"
        />
      </el-form-item>

      <el-form-item>
        <el-button type="primary" icon="Search" @click="search">查询</el-button>
        <el-button type="warning" icon="Refresh" @click="reset">重置</el-button>
      </el-form-item>
    </el-form>
  </div>

  <div class="box">
    <!--展示数据库信息-->
    <el-table :data="data.tableData" style="width: 100%">
      <el-table-column prop="orderId" label="订单编号" width="180" />
      <el-table-column prop="name" label="商品名称" width="120" />
      <el-table-column prop="price" label="单价" width="80" />
      <el-table-column prop="count" label="数量" width="80" />
      <el-table-column prop="linkUser" label="收货人" width="100" />
      <el-table-column prop="linkPhone" label="联系电话" width="120" />
      <el-table-column prop="linkAddress" label="收货地址" />
      <el-table-column prop="createTime" label="下单时间" width="160">
        <template #default="scope">
          {{ formatDateTime(scope.row.createTime) }}
        </template>
      </el-table-column>
      <el-table-column label="订单状态" width="100">
        <template #default="scope">
          <el-tag v-if="scope.row.status==='0'" type="info">未发货</el-tag>
          <el-tag v-else-if="scope.row.status==='1'" type="warning">已发货</el-tag>
          <el-tag v-else-if="scope.row.status==='2'" type="success">已收货</el-tag>
        </template>
      </el-table-column>
      <el-table-column label="操作" width="150">
        <template #default="scope">
          <el-button size="small" @click="editOrder(scope.row)">编辑</el-button>
          <el-button size="small" type="danger" @click="handleDeleteOrder(scope.row)">删除</el-button>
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

  <!-- 编辑订单对话框 -->
  <el-dialog v-model="editVisible" title="编辑订单" width="600">
    <el-form :model="editForm" label-width="100px">
      <el-form-item label="订单编号">
        <el-input v-model="editForm.orderId" disabled />
      </el-form-item>

      <el-form-item label="收货人">
        <el-input v-model="editForm.linkUser" />
      </el-form-item>

      <el-form-item label="联系电话">
        <el-input v-model="editForm.linkPhone" />
      </el-form-item>

      <el-form-item label="收货地址">
        <el-input v-model="editForm.linkAddress" type="textarea" />
      </el-form-item>

      <el-form-item label="订单状态">
        <el-select v-model="editForm.status">
          <el-option label="未发货" value="0" />
          <el-option label="已发货" value="1" />
          <el-option label="已收货" value="2" />
        </el-select>
      </el-form-item>
    </el-form>

    <template #footer>
      <el-button @click="editVisible = false">取消</el-button>
      <el-button type="primary" @click="saveOrder">保存</el-button>
    </template>
  </el-dialog>
</template>

<script setup>
import { reactive, ref, onMounted } from "vue"
import { listOrders, updateOrder, deleteOrder } from '@/api/orderManager.js'
import { ElMessage, ElMessageBox } from "element-plus";

const editVisible = ref(false)
const editForm = ref({})

//定义分页相关参数
const queryParams = ref({
  pageNum: 1,
  pageSize: 10,
  orderId: '',
  status: '',
  params: {
    begin: '',
    end: ''
  }
})

const data = reactive({
  total: 0,
  tableData: []
})

// 格式化日期时间
const formatDateTime = (dateTime) => {
  if (!dateTime) return '';
  // 如果是日期对象
  if (dateTime instanceof Date) {
    return dateTime.toLocaleString();
  }
  // 如果是字符串格式
  return dateTime;
};

const handleCurrentChange = (val) => {
  getOrderList();
}

const handleSizeChange = (val) => {
  queryParams.value.pageNum = 1;
  getOrderList();
}

//条件查询
const search = () => {
  queryParams.value.pageNum = 1;
  getOrderList();
}

const reset = () => {
  queryParams.value.orderId = '';
  queryParams.value.status = '';
  queryParams.value.params = {
    begin: '',
    end: ''
  };
  queryParams.value.pageNum = 1;
  getOrderList();
}

//查询订单列表,封装成函数
const getOrderList = () => {
  // 构造符合后端接口要求的查询参数
  const params = {
    pageNum: queryParams.value.pageNum,
    pageSize: queryParams.value.pageSize,
    status: queryParams.value.status !== '' ? queryParams.value.status : null,
    params: {
      begin: queryParams.value.params.begin,
      end: queryParams.value.params.end
    }
  };

  // 如果有订单编号查询条件，可以添加到params中
  if (queryParams.value.orderId) {
    // 根据实际后端接口要求添加订单编号查询参数
    params.orderId = queryParams.value.orderId;
  }

  listOrders(params).then(res => {
    if (res.code === 200) {
      data.tableData = res.data.list;
      data.total = res.data.total;
    } else {
      ElMessage.error('接口调用异常')
    }
  });
}

//编辑订单
const editOrder = (row) => {
  editForm.value = { ...row };
  editVisible.value = true;
}

//保存订单
const saveOrder = () => {
  updateOrder(editForm.value).then(res => {
    ElMessage.success('保存成功');
    editVisible.value = false;
    getOrderList();
  });
}

//删除订单 - 修改函数名以避免与导入的 deleteOrder 冲突
const handleDeleteOrder = (row) => {
  ElMessageBox.confirm(
      '确定要删除订单编号为 ' + row.orderId + ' 的数据吗？',
      '提示',
      {
        confirmButtonText: '确定',
        cancelButtonText: '取消',
        type: 'warning'
      }
  ).then(() => {
    deleteOrder(row.id).then(res => {
      ElMessage.success('删除数据成功！');
      getOrderList();
    });
  });
};

onMounted(() => {
  getOrderList();
});
</script>

<style scoped>
</style>
