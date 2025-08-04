<template>
  <div class="login-container">
    <div class="login-box">
      <div style="padding: 20px;background-color: white;margin-left: 80px;margin-bottom: 100px;border-radius: 10px;box-shadow: 0 0 10px rgba(0,0,0,0.1)">
        <el-form ref="formRef" :rules="data.rules" :model="data.form" style="width: 350px">
          <div style="margin-bottom: 30px;font-size: 25px;text-align:center;color: #3781e3;font-weight: bold">欢 迎 登 录</div>
          <el-form-item prop="username">
            <el-input size="large" v-model="data.form.username" prefix-icon="User" placeholder="请输入账号"></el-input>
          </el-form-item>
          <el-form-item prop="password">
            <el-input show-password size="large" v-model="data.form.password" prefix-icon="Lock" placeholder="请输入密码"></el-input>
          </el-form-item>
          <el-form-item prop="role">
            <el-select v-model="data.form.role" style="width: 100%" size="large">
              <el-option value="ADMIN" label="管理员"></el-option>
              <el-option value="USER" label="用户"></el-option>
            </el-select>
          </el-form-item>
          <div style="margin-bottom: 25px">
            <el-button @click="login" size="large" style="width: 100%;font-size:18px;margin-top: 15px" type="primary">登 &nbsp;&nbsp;&nbsp; 录</el-button>
          </div>
          <div style="text-align: right">还没有账号？请<a style="color: #0742b1;text-decoration: none" href="/register">注册</a></div>
        </el-form>
      </div>
    </div>
  </div>
</template>

<script setup>
import {reactive,ref} from "vue";
import {User,Lock} from "@element-plus/icons-vue";
import {ElMessage} from "element-plus";
import request from "@/utils/request.js";

const data = reactive({
  form:{ role:'USER' },
  rules:{
    username:[
      { required:true,message:'请输入账号',trigger:'change' }
    ],
    password:[
      { required:true,message:'请输入密码',trigger:'change' }
    ]
  }
})
const formRef = ref()

const login =() => {
  formRef.value.validate((valid) => {
    if(valid){
      request.post('/login',data.form).then(res => {
        if(res.code === '200'){ //登陆成功
          // 存储后台返回的用户数据信息
          localStorage.setItem("sys-user",JSON.stringify(res.data))  //把json对象转换成json字符串存储
          if (res.data.role === 'ADMIN') {
            ElMessage.success('登录成功')
            setTimeout(() => {
              location.href = '/home'
            },500)
          } else {
            ElMessage.success('登录成功')
            setTimeout(() => {
              location.href = '/front/home'
            },500)
          }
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