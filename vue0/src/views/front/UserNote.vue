<template>
  <div style="display: flex;justify-content: center">
    <div style="margin: 15px auto;width: 52%">
      <div class="card" style="min-height: 330px">
        <div style="display: flex;margin-bottom: 20px;padding: 10px 10px 20px 10px;border-bottom-style:inset">
          <div style="flex: 1;display:flex;align-items: center;line-height: 14px">
            <div @click="load"
                 style="padding-left: 10px;cursor: pointer;color: #8c939d;color: #478181;font-weight: bold;font-size: 18px"> 发布的笔记
            </div>
          </div>
          <el-button @click="handleAdd" size="large" type="success" style="font-size: 16px">发布</el-button>
        </div>

        <div style="padding: 5px 20px 0 20px">
          <el-row :gutter="20">
            <el-col :span="8" v-for="item in data.noteList" :key="item.id">
              <div style="cursor: pointer" @click="goNote('/front/notebookDetail?id=' + item.id)">
                <img :src="item.cover" alt="" style="width: 100%;height: 200px;border-radius: 5px">
                <div style="display:flex;align-items: center;margin: 5px 0 8px 0;font-weight: bold">
                  <div style="flex: 1;width: 0;font-size: 16px;text-align: center" class="line1">{{ item.title }}</div>
                  <el-tag v-if="item.status === '待审核'" type="primary" size="mini">{{ item.status }}</el-tag>
                  <el-tag v-if="item.status === '审核通过'" type="warning" size="mini">{{ item.status }}</el-tag>
                  <el-tag v-if="item.status === '审核拒绝'" type="danger" size="mini">{{ item.status }}</el-tag>
                </div>
                <div
                     style="color: #666;font-size: 14px;display: flex;align-items: center;margin-bottom: 25px">
                  <div>{{ item.date }}</div>
                  <div style="flex: 1;text-align: right">
                    <span @click.stop="handleUpdate(item)" style="cursor: pointer"><el-icon size="25px"><EditPen/></el-icon></span>
                    <span @click.stop="del(item.id)" style="padding-left: 15px;cursor: pointer"><el-icon size="25px"><Delete/></el-icon></span>
                  </div>
                </div>
              </div>
            </el-col>
          </el-row>
        </div>
      </div>
    </div>
    <el-dialog title="鸟类笔记" v-model="data.formVisible" width="800" destroy-on-close style="margin-top: 200px">
      <el-form ref="formRef" :rules="data.rules" :model="data.form" label-width="80px"
               style="padding-right: 40px;padding-top:30px">
        <el-form-item label="标题" prop="title">
          <el-input v-model="data.form.title" autocomplete="off" placeholder="请输入标题"/>
        </el-form-item>
        <el-form-item label="图片" prop="cover">
          <el-upload
              action="http://localhost:8080/files/upload"
              :on-success="handlePictureSuccess"
              list-type="picture"
          >
            <el-button type="primary">上传图片</el-button>
          </el-upload>
        </el-form-item>
        <el-form-item prop="content" label="介绍">
          <el-input  type="textarea" v-model="data.form.content" placeholder="请输入介绍"/>
        </el-form-item>
      </el-form>
      <template #footer>
        <div class="dialog-footer" style="padding-right: 30px">
          <el-button @click="data.formVisible = false" style="margin-right: 10px">取 消</el-button>
          <el-button type="primary" @click="save">
            发布
          </el-button>
        </div>
      </template>
    </el-dialog>
    <el-dialog title="鸟类笔记"
               v-model="data.contentVisible"
               width="60%"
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
import {reactive, ref} from "vue";
import request from "@/utils/request.js";
import router from "@/router/index.js";
import {ElMessage, ElMessageBox} from "element-plus";
import {Edit} from "@element-plus/icons-vue";

const data = reactive({
  noteList: [],
  formVisible: false,
  contentVisible: false,
  form: {},
  user: JSON.parse(localStorage.getItem('sys-user') || '{}'),
  rules: {
    title: [
      {required: true, message: '请输入标题', trigger: 'change'},
    ],
    content: [
      {required: true, message: '请输入文案', trigger: 'change'},
    ],
    cover: [
      {required: true, message: '请上传图片', trigger: 'change'},
    ],
  }
})

const formRef = ref()
const load = () => {
  let url = '/notebook/selectAll?' + "userId=" + data.user.id
  request.get(url).then(res => {
    data.noteList = res.data || []
  })
}
load()

const handlePictureSuccess = (res) => {
  console.log(res.data)
  data.form.cover = res.data
}
const goNote = (url) => {
  location.href = url
}

const handleAdd = () => {
  data.formVisible = true
  data.form = {}
}

const handleUpdate =(row) => {
  data.form = JSON.parse(JSON.stringify(row)) //深拷贝一个新的对象 用于编辑 这样就不会影响行对象
  data.formVisible = true
}

const save = () => {
  formRef.value.validate((valid) => {
    if(valid){
      data.form.userId = data.user.id
      data.form.id ? update() : add()
    }
  })
}

const add =() =>{
  request.post('/notebook/add',data.form).then(res =>{  //新增的对象里面没有ID
    if (res.code === '200'){
      data.formVisible = false
      ElMessage.success('发布成功')
      load() //新增后一定要重新加载最新的数据\
    } else {
      ElMessage.error(res.msg)
    }
  })
}

const update =() =>{ //在一个保存方法里做两种操作，一个是新增一个是编辑

  request.put('/notebook/update',data.form).then(res =>{ //剪辑的对象化里面包含ID
    if (res.code === '200'){
      data.formVisible = false
      ElMessage.success('更新成功')
      load() //更新后一定要重新加载最新的数据
    } else {
      ElMessage.error(res.msg)
    }
  })
}

const del = (id) => {
  ElMessageBox.confirm('删除数据后无法恢复，您确认删除吗？', '删除确认', {type: 'warning'}).then(() => {
    request.delete('/notebook/deleteById/' + id).then(res => {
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