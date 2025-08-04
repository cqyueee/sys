<template>
  <div class="box">
    <div class="card" style="width: 50%;padding: 40px 20px;position:relative;bottom: 15px;margin-bottom: 100px">
      <div style="padding-left: 20px">
        <el-icon size="20px" @click="back">
          <Back />
        </el-icon>
      </div>
      <el-form ref="formRef" :rules="data.rules" :model="data.form" label-width="80px"
               style="padding-right: 40px;padding-top:30px">
        <div style="width: 100%;display: flex;justify-content: center;margin-bottom: 20px;">
          <el-upload
              class="avatar-uploader"
              action="http://localhost:8080/files/upload"
              :show-file-list="false"
              :on-success="handleAvatarSuccess"
          >
            <img v-if="data.form.avatar" :src="data.form.avatar" class="avatar" />
            <el-icon v-else class="avatar-uploader-icon"><Plus /></el-icon>
          </el-upload>
        </div>
        <el-form-item label="账号" prop="username">
          <el-input disabled v-model="data.form.username" autocomplete="off" placeholder="请输入账号"/>
        </el-form-item>
        <el-form-item label="名称" prop="name">
          <el-input v-model="data.form.name" autocomplete="off" placeholder="请输入名称"/>
        </el-form-item>
        <div style="text-align: center;padding-top: 20px">
          <el-button @click="updateUser" type="primary" style="padding: 20px 30px">更新个人信息</el-button>
        </div>
      </el-form>
    </div>
  </div>
</template>
<script setup>
import {reactive, ref} from "vue";
import request from "@/utils/request.js";
import {ElMessage} from "element-plus";
import {Back,Plus} from "@element-plus/icons-vue";

const formRef = ref()
const data = reactive({
  user: JSON.parse(localStorage.getItem('sys-user')),
  form: {},
  rules: {
    username: [
      {required: true, message: '请输入账号', trigger: 'change'}
    ],
    name: [
      {required: true, message: '请输入名称', trigger: 'change'}
    ],
    no: [
      {required: true, message: '请输入工号', trigger: 'change'}
    ]
  }
})

const handleAvatarSuccess = (res) => {
  console.log(res.data)
  data.form.avatar = res.data
}


const emit = defineEmits(['updateUser'])

const updateUser = () => {
  request.put('/admin/update', data.form).then(res => {
    if (res.code === '200') {
      ElMessage.success('更新成功')
      // 更新缓存数据
      localStorage.setItem('sys-user', JSON.stringify(data.form))
      // 触发父级更新，从缓存里面取到最新的数据
      emit('updateUser')
    } else {
      ElMessage.error(res.msg)
    }
  })
}

const back = () =>{
  location.href = '/info'
}
</script>

<style scoped>
.avatar-uploader .avatar {
  width: 100px;
  height: 100px;
  display: block;
}
</style>

<style>
.avatar-uploader .el-upload {
  border: 1px dashed var(--el-border-color);
  border-radius: 50%;
  cursor: pointer;
  position: relative;
  overflow: hidden;
  transition: var(--el-transition-duration-fast);
}

.avatar-uploader .el-upload:hover {
  border-color: var(--el-color-primary);
}

.el-icon.avatar-uploader-icon {
  font-size: 28px;
  color: #8c939d;
  width: 100px;
  height: 100px;
  text-align: center;
}
</style>