<template>
  <div>
    <div class="card" style="margin-bottom: 5px">
      <el-input style="width: 240px;margin-right: 10px" v-model="data.name" placeholder="请输入名称查询"
                prefix-icon="Search"></el-input>
      <el-button type="primary" @click="load">查 询</el-button>
      <el-button type="warning" @click="reset">重 置</el-button>
    </div>
    <div class="card" style="margin-bottom: 5px">
      <el-button type="primary" @click="handleAdd">新 增</el-button>
      <el-button type="danger" @click="delBatch">批量删除</el-button>
      <!--      <el-button type="info">导 入</el-button>-->
      <!--      <el-button type="success">导 出</el-button>-->
    </div>
    <div class="card" style="margin-bottom: 5px">
      <el-table :data="data.tableData" stripe @selection-change="handleSelectionChange">
        <el-table-column type="selection" width="60"/>
        <el-table-column label="图片名称"  width="400px" prop="name"/>
        <el-table-column label="图片" >
          <template #default="scope">
            <img
                v-if="scope.row.img"
                :src="scope.row.img"
                alt=""
                style="display: block;width: 250px;height: 160px;border-radius: 5px"
            />
          </template>
        </el-table-column>
        <el-table-column label="操作" width="120" align="center">
          <template #default="scope">
            <el-button @click="handleUpdate(scope.row)" type="primary" :icon="Edit" circle style="margin-right: 10px"/>
            <el-button @click="del(scope.row.id)" type="danger" :icon="Delete" circle/>
          </template>
        </el-table-column>
      </el-table>
      <div style="margin-top: 15px">
        <el-pagination
            @size-change="load"
            @current-change="load"
            v-model:current-page="data.pageNum"
            v-model:page-size="data.pageSize"
            background
            layout="total,prev,pager,next,jumper"
            :total=data.total
        />
      </div>
    </div>
    <el-dialog title="分类信息" v-model="data.formVisible" width="500" destroy-on-close>
      <el-form ref="formRef" :rules="data.rules" :model="data.form" label-width="80px" style="padding-right: 40px;padding-top:30px">
        <el-form-item  label="名称" prop="name">
          <el-input v-model="data.form.name" autocomplete="off" placeholder="请输入图片名称"/>
        </el-form-item>
        <el-form-item label="图片">
          <el-upload
              action="http://localhost:8080/files/upload"
              :on-success="handleImgSuccess"
              list-type="picture"
          >
            <el-button type="primary">上传图片</el-button>
          </el-upload>
        </el-form-item>
      </el-form>
      <template #footer>
        <div class="dialog-footer" style="padding-right: 30px">
          <el-button @click="data.formVisible = false" style="margin-right: 10px">取 消</el-button>
          <el-button type="primary" @click="save">
            保 存
          </el-button>
        </div>
      </template>
    </el-dialog>
  </div>
</template>

<script setup>
import {reactive, ref} from "vue";
import {Edit, Delete, Search} from "@element-plus/icons-vue";
import request from "@/utils/request.js";
import {ElMessage, ElMessageBox} from "element-plus";

const data = reactive({
  name: null,
  tableData: [],
  pageNum: 1,
  pageSize: 3,
  total: 0,
  formVisible: false,
  form: {},
  ids: [],
  user: JSON.parse(localStorage.getItem('sys-user') || '{}'),
  rules: {
    name: [
      {required: true, message: '请输入图片名称', trigger: 'blur'},
    ],
  }
})

const formRef = ref()

const handleImgSuccess = (res) => {
  console.log(res.data)
  data.form.img = res.data
}

const load = () => {
  request.get('/sideshow/selectPage', {
    params: {
      pageNum: data.pageNum,
      pageSize: data.pageSize,
      name: data.name
    }
  }).then(res => {
    data.tableData = res.data.list
    data.total = res.data.total
  })
}
load()

const reset = () => {
  data.name = null
  load()
}
const handleAdd = () => {
  data.formVisible = true
  data.form = {}
}

const save = () => {  //在一个保存方法里做两种操作，一个是新增一个是编辑
  formRef.value.validate((valid) => {
    if (valid) {
      data.form.id ? update() : add()
    }
  })
}

const add = () => {
  request.post('/sideshow/add', data.form).then(res => {  //新增的对象里面没有ID
    if (res.code === '200') {
      data.formVisible = false
      ElMessage.success('操作成功')
      load() //新增后一定要重新加载最新的数据\
    } else {
      ElMessage.error(res.msg)
    }
  })
}

const update = () => { //在一个保存方法里做两种操作，一个是新增一个是编辑
  request.put('/sideshow/update', data.form).then(res => { //剪辑的对象化里面包含ID
    if (res.code === '200') {
      data.formVisible = false
      ElMessage.success('操作成功')
      load() //更新后一定要重新加载最新的数据
    } else {
      ElMessage.error(res.msg)
    }
  })
}


const handleUpdate = (row) => {
  data.form = JSON.parse(JSON.stringify(row)) //深拷贝一个新的对象 用于编辑 这样就不会影响行对象
  data.formVisible = true
}

const del = (id) => {
  ElMessageBox.confirm('删除数据后无法恢复，您确认删除吗？', '删除确认', {type: 'warning'}).then(() => {
    request.delete('/sideshow/deleteById/' + id).then(res => {
      if (res.code === '200') {
        ElMessage.success('操作成功')
        load() //删除后一定要重新加载最新的数据
      } else {
        ElMessage.error(res.msg)
      }
    })
  }).catch()
}
const handleSelectionChange = (rows) => { //返回所有选中的行对象数组
  // 从选中的行数组里面，取出所有行的ID，组成一个新的数组
  data.ids = rows.map(row => row.id)
  console.log(data.ids)
}

const delBatch = () => {
  if (data.ids.length === 0) {
    ElMessage.warning('请选择数据')
    return
  }
  ElMessageBox.confirm('删除数据后无法恢复，您确认删除吗？', '删除确认', {type: 'warning'}).then(() => {
    request.delete('/sideshow/deleteBatch', {data: data.ids}).then(res => {
      if (res.code === '200') {
        ElMessage.success('操作成功')
        load() //删除后一定要重新加载最新的数据
      } else {
        ElMessage.error(res.msg)
      }
    })
  }).catch()
}
</script>

<style scoped>

</style>