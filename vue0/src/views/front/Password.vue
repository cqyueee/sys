<template>
  <div class="box" style="width: 100%">
    <div class="infoBackground"></div>
    <div class="card" style="width: 45%;padding: 40px 20px;position:relative;bottom: 60px">
      <div style="padding-left: 20px">
        <el-icon size="20px" @click="back">
          <Back />
        </el-icon>
      </div>
      <el-form ref="formRef" :rules="data.rules" :model="data.form" label-width="100px"
               style="padding-right: 40px;padding-top:30px">
        <el-form-item label="原密码" prop="password">
          <el-input show-password v-model="data.form.password" autocomplete="off" placeholder="请输入原密码" style="height: 35px"/>
        </el-form-item>
        <el-form-item label="新密码" prop="newPassword">
          <el-input show-password v-model="data.form.newPassword" autocomplete="off" placeholder="请输入新密码" style="height: 35px"/>
        </el-form-item>
        <el-form-item label="确认新密码" prop="confirmPassword">
          <el-input show-password v-model="data.form.confirmPassword" autocomplete="off"
                    placeholder="请再次确认新密码" style="height: 35px"/>
        </el-form-item>
        <div style="text-align: center;padding-top: 20px">
          <el-button @click="updatePassword" type="primary" style="padding: 20px 30px">确认修改</el-button>
        </div>
      </el-form>
    </div>
  </div>
</template>

<script setup>
import {reactive,ref} from "vue";
import {Back} from "@element-plus/icons-vue";
import request from "@/utils/request.js";
import {ElMessage, ElMessageBox} from "element-plus";

const validatePass = (rule,value,callback) => {
  if (!value) {
    callback(new Error('请确认新密码'))
  } else if(value !== data.form.newPassword) {
    callback(new Error("两次密码不一致"))
  } else {
    callback()
  }
}

const formRef = ref()

const data = reactive({
  user:JSON.parse(localStorage.getItem('sys-user')),
  form: {},
  rules: {
    password: [
      {required: true, message: '请输入原密码', trigger: 'blur'}
    ],
    newPassword: [
      {required: true, message: '请输入新密码', trigger: 'blur'}
    ],
    confirmPassword: [
      {validator:validatePass, trigger: 'blur'}
    ],
  }
})

const updatePassword = () => {
  data.form.id = data.user.id
  data.form.role = data.user.role
  formRef.value.validate((valid) => {
    if(valid){
      request.put('/updatePassword',data.form).then(res => {
        if(res.code === '200') {
          ElMessage.success('修改成功')
          localStorage.removeItem('sys-user')
          setTimeout(() => {
            localStorage.removeItem('sys-user')  //清除当前登录用户的缓存数据
            location.href = '/login'    //退出到登录页面
          }, 800)
        } else {
          ElMessage.error(res.msg)
        }
      })
    }
  })
}

const back = () =>{
  location.href = '/front/info'
}
</script>
<style scoped>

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