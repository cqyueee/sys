<template>
  <div>
    <div class="card" style="margin-bottom: 5px">
      <el-input style="width: 240px;margin-right: 10px" v-model="data.name" placeholder="请输入名称查询" prefix-icon="Search"></el-input>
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
        <el-table-column type="selection" width="60" />
        <el-table-column label="名称" prop="name"  width="200px" align="center"/>
        <el-table-column label="分类" prop="category"  width="200px" align="center"/>
        <el-table-column label="图片" align="center" width="300px">
          <template #default="scope">
            <div style="justify-content: center;display: flex;padding-left: 30px">
              <img
                  v-if="scope.row.picture"
                  :src="scope.row.picture"
                  alt=""
                  style="display: block;width: 220px;height: 160px;border-radius: 5px"
              /></div>
          </template>
        </el-table-column>
        <el-table-column label="介绍" prop="descr" width="" align="center" show-overflow-tooltip>
          <template #default="scope">
            <el-button size="mini" @click="viewDescr(scope.row.descr)">查看内容</el-button>
          </template>
        </el-table-column>
        <el-table-column label="操作" width="200px" align="center" fixed="right">
          <template #default="scope">
            <el-button @click="handleUpdate(scope.row)" type="primary" :icon="Edit" circle  style="margin-right: 10px"/>
            <el-button @click="del(scope.row.id)" type="danger" :icon="Delete" circle />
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
    <el-dialog title="鸟类信息" v-model="data.formVisible" width="800" destroy-on-close style="margin-top: 200px">
      <el-form ref="formRef" :rules="data.rules" :model="data.form" label-width="80px"
               style="padding-right: 40px;padding-top:30px">
        <el-form-item label="名称" prop="name">
          <el-input v-model="data.form.name" autocomplete="off" placeholder="请输入名称"/>
        </el-form-item>
        <el-form-item prop="category" label="分类" style="width: 100%">
          <el-select v-model="data.form.category">
            <el-option v-for="item in data.categoryList" :key="item.id" :value="item.name"></el-option>
          </el-select>
        </el-form-item>
        <el-form-item label="图片" prop="picture">
          <el-upload
              action="http://localhost:8080/files/upload"
              :on-success="handlePictureSuccess"
              list-type="picture"
          >
            <el-button type="primary">上传图片</el-button>
          </el-upload>
        </el-form-item>
        <el-form-item prop="descr" label="简介">
          <el-input  type="textarea" v-model="data.form.descr" placeholder="请输入介绍"/>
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
    <el-dialog title="科普信息"
               v-model="data.descrVisible"
               width="50%"
               :close-on-click-modal="false"
               style="margin-top: 280px"
               destroy-on-close>
      <div>
        <div v-html="data.descr">
        </div>
      </div>
      <div slot="footer" class="el-dialog__footer">
        <el-button @click="data.descrVisible = false">关闭</el-button>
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
  categoryList: [],
  pageNum:1,
  pageSize:5,
  total:0,
  formVisible:false,
  form:{},
  ids:[],
  descr:{},
  descrVisible:false,
  user: JSON.parse(localStorage.getItem('sys-user') || '{}'),
  rules: {
    name: [
      {required: true, message: '请输入名称', trigger: 'change'},
    ],
    descr: [
      {required: true, message: '请输入描述', trigger: 'change'},
    ],
    picture: [
      {required: true, message: '请上传图片', trigger: 'change'},
    ],
    category: [
      {required: true, message: '请选择分类', trigger: 'change'},
    ]
  }
})

const formRef =ref()

const viewDescr =(descr)=> {
  data.descr = descr
  data.descrVisible = true
}

const changeStatus = (row,status) => {
   row.status = status
   request.put('/birds/update',row).then(res =>{
     if (res.code === '200'){
       data.formVisible = false
       ElMessage.success('操作成功')
       load() //新增后一定要重新加载最新的数据\
     } else {
       ElMessage.error(res.msg)
     }
   })
}

const handlePictureSuccess = (res) => {
  console.log(res.data)
  data.form.picture = res.data
}

const load = () => {
  request.get('/birds/selectPage',{
    params:{
      pageNum:data.pageNum,
      pageSize:data.pageSize,
      name:data.name
    }
  }).then(res =>{
    data.tableData = res.data.list
    data.total = res.data.total
  })
}
load()

const loadCategory = () => {
  request.get('/category/selectAll').then(res => {
    data.categoryList = res.data || []
    data.typeList = new Set(data.categoryList.map(v => v.type))
    console.log(data.typeList)
  })
}
loadCategory()
const reset = ()=>{
  data.name = null
  load()
}
const handleAdd = () =>{
  data.formVisible=true
  data.form = {}
}

const save = () => {  //在一个保存方法里做两种操作，一个是新增一个是编辑
  formRef.value.validate((valid) => {
    if(valid){
      data.form.id ? update() : add()
    }
  })
}

const add =() =>{
  request.post('/birds/add',data.form).then(res =>{  //新增的对象里面没有ID
    if (res.code === '200'){
      data.formVisible = false
      ElMessage.success('操作成功')
      load() //新增后一定要重新加载最新的数据\
    } else {
      ElMessage.error(res.msg)
    }
  })
}

const update =() =>{ //在一个保存方法里做两种操作，一个是新增一个是编辑
  request.put('/birds/update',data.form).then(res =>{ //剪辑的对象化里面包含ID
    if (res.code === '200'){
      data.formVisible = false
      ElMessage.success('操作成功')
      load() //更新后一定要重新加载最新的数据
    } else {
      ElMessage.error(res.msg)
    }
  })
}


const handleUpdate =(row) => {
  data.form = JSON.parse(JSON.stringify(row)) //深拷贝一个新的对象 用于编辑 这样就不会影响行对象
  data.formVisible = true
}

const del = (id) => {
  ElMessageBox.confirm('删除数据后无法恢复，您确认删除吗？','删除确认', { type:'warning'}).then(() =>{
    request.delete('/birds/deleteById/' + id).then(res =>{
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
    request.delete('/birds/deleteBatch',{ data:data.ids }).then(res =>{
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