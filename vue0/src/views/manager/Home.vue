<template>
  <div class="box" >
    <div class="card"
         style="border-radius: 80px;display:flex;justify-content:center;align-items: center;width: 45%;height: 280px;padding: 40px 20px;position:relative;bottom: 15px;margin-bottom: 100px">
      <div>
        <div style="font-size: 42px;font-weight: bold;margin-bottom: 25px">欢迎登录后台管理系统！</div>
        <div style="display: flex;justify-content: center;align-items: center">
          <img style="width: 120px;padding-right: 10px" src="@/assets/bird-logo.png" alt="">
        </div>

      </div>
    </div>
  </div>
</template>
<script setup>
import {reactive} from "vue";
import router from "@/router/index.js";
import request from "@/utils/request.js";

const data = reactive({
  userList: []
})

request.get('/user/selectAll').then(res => {
  console.log(res)
  data.userList = res.data
  console.log(data.userList)
})
</script>
<style scoped>
.Background {
  position: absolute;
  width: 85%;
  height:calc(100vh  - 100px);
  filter: blur(15px); /* 直接模糊整个元素，但内容也会被模糊 */
  z-index: 0;
  /* 可选，用于在模糊背景上添加一点颜色覆盖 */
  background: rgb(0, 128, 117) url("@/assets/login1.jpg") no-repeat center center/cover;
}
</style>