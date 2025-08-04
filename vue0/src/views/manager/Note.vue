<template>
  <div>
    <div class="card" style="margin-bottom: 5px">
      <el-input style="width: 240px;margin-right: 10px" v-model="data.title" placeholder="请输入标题查询" prefix-icon="Search"></el-input>
      <el-button type="primary" @click="load">查 询</el-button>
      <el-button type="warning" @click="reset">重 置</el-button>
    </div>
    <div class="card" style="margin-bottom: 5px">
      <el-button type="danger" @click="delBatch" style="margin-left: 10px">批量删除</el-button>
      <!--      <el-button type="info">导 入</el-button>-->
      <!--      <el-button type="success">导 出</el-button>-->
    </div>
    <div class="card" style="margin-bottom: 5px">
      <el-table :data="data.tableData" stripe @selection-change="handleSelectionChange">
        <el-table-column type="selection" width="55" />
        <el-table-column label="标题" prop="title"  width="120px" align="center"/>
        <el-table-column label="封面" width="150px" align="center">
          <template #default="scope">
            <div style="justify-content: center;display: flex">
              <img
                  v-if="scope.row.cover"
                  :src="scope.row.cover"
                  :preview-src-list="[scope.row.cover]"
                  alt=""
                  style="display: block;width: 138px;height: 105px;border-radius: 5px"
              /></div>
          </template>
        </el-table-column>
        <el-table-column label="内容" prop="content" width="180" align="center" show-overflow-tooltip>
          <template #default="scope">
            <el-button size="mini" @click="viewContent(scope.row.content)">查看内容</el-button>
          </template>
        </el-table-column>
        <el-table-column label="用户ID" prop="userId" align="center"/>
        <el-table-column label="用户名称" prop="userName" align="center"/>
        <el-table-column label="发布日期" prop="date" align="center"/>
        <el-table-column label="审核状态" prop="status" align="center"/>
        <el-table-column label="审核" width="160" align="center" fixed="right">
          <template #default="scope">
            <el-button :disabled="scope.row.status !== '待审核'" type="primary" size="mini" @click="changeStatus(scope.row,'审核通过')">通过</el-button>
            <el-button :disabled="scope.row.status !== '待审核'" type="danger" size="mini" @click="changeStatus(scope.row,'审核拒绝')">拒绝</el-button>
          </template>
        </el-table-column>
        <el-table-column label="操作" width="80" align="center" fixed="right">
          <template #default="scope">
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
            :page-sizes="[5,10,15,20]"
            background
            layout="total,sizes,prev,pager,next,jumper"
            :total=data.total
        />
      </div>
    </div>
    <el-dialog title="笔记内容"
               v-model="data.contentVisible"
               width="40%"
               :close-on-click-modal="false"
               style="margin-top: 280px"
               destroy-on-close>
      <div>
        <div v-html="data.content">
        </div>
      </div>
      <div slot="footer" class="el-dialog__footer">
        <el-button @click="data.contentVisible = false">关闭</el-button>
      </div>
    </el-dialog>

  </div>
</template>

<script setup>
import {reactive,ref} from "vue";
import {Edit,Delete,Search} from "@element-plus/icons-vue";
import request from "@/utils/request.js";
import {ElMessage, ElMessageBox} from "element-plus";

const data = reactive({
  name:null,
  tableData:[

  ],
  pageNum:1,
  pageSize:10,
  total:0,
  ids:[],
  user: JSON.parse(localStorage.getItem('sys-user') || '{}'),
  content:{},
  contentVisible:false
})

const formRef =ref()

const changeStatus = (row,status) => {
  row.status = status
  request.put('/notebook/update',row).then(res =>{
    if (res.code === '200'){
      data.formVisible = false
      ElMessage.success('操作成功')
      load() //新增后一定要重新加载最新的数据\
    } else {
      ElMessage.error(res.msg)
    }
  })
}

const viewContent =(content)=> {

  data.content = content
  data.contentVisible = true
}


const load = () => {
  request.get('/notebook/selectPage',{
    params:{
      pageNum:data.pageNum,
      pageSize:data.pageSize,
      title:data.title
    }
  }).then(res =>{
    data.tableData = res.data.list
    data.total = res.data.total
  })
}
load()

const reset = ()=>{
  data.title = null
  load()
}

const del = (id) => {
  ElMessageBox.confirm('删除数据后无法恢复，您确认删除吗？','删除确认', { type:'warning'}).then(() =>{
    request.delete('/notebook/deleteById/' + id).then(res =>{
      if (res.code === '200'){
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
  if(data.ids.length === 0){
    ElMessage.warning('请选择数据')
    return
  }
  ElMessageBox.confirm('删除数据后无法恢复，您确认删除吗？','删除确认', { type:'warning'}).then(() =>{
    request.delete('/notebook/deleteBatch',{ data:data.ids }).then(res =>{
      if (res.code === '200'){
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