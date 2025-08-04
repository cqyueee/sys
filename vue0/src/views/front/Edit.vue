<template>
  <div class="box" style="width: 100%">
    <div class="infoBackground"></div>
    <div class="card" style="width: 50%;padding: 40px 20px;position:relative;bottom: 12px">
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
        <div v-if="data.user.role === 'USER'">
          <el-form-item label="性别">
            <el-radio-group v-model="data.form.sex">
              <el-radio value="男" label="男"></el-radio>
              <el-radio value="女" label="女"></el-radio>
            </el-radio-group>
          </el-form-item>
          <el-form-item label="邮箱" prop="post">
            <el-input v-model="data.form.post" autocomplete="off" placeholder="请输入邮箱"/>
          </el-form-item>
          <el-form-item label="年龄">
            <el-input-number style="width: 180px" :min="1" v-model="data.form.age" autocomplete="off"
                             placeholder="请输入年龄"/>
          </el-form-item>
          <el-form-item label="个人介绍">
            <el-input :rows="3" type="textarea" v-model="data.form.description" autocomplete="off"
                      placeholder="请输入个人介绍"/>
          </el-form-item>
        </div>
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
      {required: true, message: '请输入账号', trigger: 'blur'}
    ],
    name: [
      {required: true, message: '请输入名称', trigger: 'blur'}
    ],
    post: [
      {required: true, message: '请输入邮箱', trigger: 'blur'}
    ]
  }
})

const handleAvatarSuccess = (res) => {
  console.log(res.data)
  data.form.avatar = res.data
}

const emit = defineEmits(['updateUser'])

if (data.user.role === 'USER') {
  request.get('/user/selectById/' + data.user.id).then(res => {
    data.form = res.data
  })
} else {
  data.form = data.user
}

const updateUser = () => {
  if (data.user.role === 'USER') {
    request.put('/user/update', data.form).then(res => {
      if (res.code === '200') {
        ElMessage.success('更新成功')
        // 更新缓存数据
        localStorage.setItem('sys-user', JSON.stringify(data.form))
        // 触发父级更新，从缓存里面取到最新的数据
        emit('updateUser')
        setTimeout(() => {
          location.href='/front/info'
        },500)
      } else {
        ElMessage.error(res.msg)
      }
    })
  }
}

const back = () =>{
  location.href = '/front/info'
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

.infoBackground {
  position: absolute;
  width: 100%;
  height:calc(100vh  - 117px);
  filter: blur(15px); /* 直接模糊整个元素，但内容也会被模糊 */
  z-index: 0;
  /* 可选，用于在模糊背景上添加一点颜色覆盖 */
  background: rgb(0, 128, 117) url("@/assets/login1.jpg") no-repeat center center/cover;
}
</style>