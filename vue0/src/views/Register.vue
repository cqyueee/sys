<template>
  <div class="login-container">
    <div class="login-box">
      <div style="padding: 20px;background-color: white;margin-left: 80px;margin-bottom: 100px;border-radius: 10px;box-shadow: 0 0 10px rgba(0,0,0,0.1)">
        <el-form ref="formRef" :rules="data.rules" :model="data.form" style="width: 350px">
          <div style="margin-bottom: 30px;font-size: 25px;text-align:center;color: #3781e3;font-weight: bold">欢 迎 注 册</div>
          <el-form-item prop="username">
            <el-input size="large" v-model="data.form.username" prefix-icon="User" placeholder="请输入账号"></el-input>
          </el-form-item>
          <el-form-item prop="post">
            <el-input size="large" v-model="data.form.post" prefix-icon="Postcard" placeholder="请输入邮箱"></el-input>
          </el-form-item>
          <el-form-item prop="password">
            <el-input show-password size="large" v-model="data.form.password" prefix-icon="Lock" placeholder="请输入密码"></el-input>
          </el-form-item>
          <el-form-item prop="confirmPassword">
            <el-input show-password size="large" v-model="data.form.confirmPassword" prefix-icon="Lock" placeholder="请确认密码"></el-input>
          </el-form-item>
          <div style="margin-bottom: 25px">
            <el-button @click="register" size="large" style="width: 100%;font-size:18px;margin-top: 15px" type="primary">注 &nbsp;&nbsp;&nbsp; 册</el-button>
          </div>
          <div style="text-align: right">已有账号？请<a style="color: #0742b1;text-decoration: none" href="/login">登录</a></div>
        </el-form>
      </div>
    </div>
  </div>
</template>

<script setup>
import {reactive,ref} from "vue";
import {User,Lock,Postcard} from "@element-plus/icons-vue";
import {ElMessage} from "element-plus";
import request from "@/utils/request.js";

const validatePass = (rule,value,callback) => {
  if (!value) {
    callback(new Error('请确认密码'))
  } else if(value !== data.form.password) {
    callback(new Error("两次密码不一致"))
  } else {
    callback()
  }
}

const data = reactive({
  form:{},
  rules:{
    username:[
      { required:true,message:'请输入账号',trigger:'change' }
    ],
    password:[
      { required:true,message:'请输入密码',trigger:'change' }
    ],
    post:[
      { required:true,message:'请输入邮箱',trigger:'change' }
    ],
    confirmPassword:[
      { validator:validatePass, trigger:'change'}
    ]
  }
})
const formRef = ref()

const register =() => {
  formRef.value.validate((valid) => {
    if(valid){
      request.post('/register',data.form).then(res => {
        if(res.code === '200'){ //注册成功
          ElMessage.success('注册成功')
          setTimeout(() => {
            location.href = '/login'
          },500)

        } else {
          ElMessage.error(res.msg)
        }
      })
    }
  })
}
</script>
<style scoped>
.login-container{
  height: 100vh;
  overflow: hidden;
  background-image: url("@/assets/login1.jpg");
  background-size: cover;

}

.login-box{
  width: 50%;
  height: 100%;
  display: flex;
  align-items: center;
  right: 0;
  position: absolute;
}

</style>