<template>
  <div class="box">
    <div class="infoBackground"></div>
      <div class="card content" style="width: 500px;padding: 40px 20px;margin-bottom: 80px">
        <div style="margin-bottom: 30px;font-size: 25px;text-align:center;color: #3781e3;font-weight: bold">
          请选择您要进行的操作
        </div>
        <div class="selection">
          <el-button style="width: 80%;font-size: 18px;height: 50px" type="primary" index="/edit" @click="edit">
            查看/修改个人信息
          </el-button>
        </div>
        <div class="selection">
          <el-button style="width: 80%;font-size: 18px;height: 50px" type="primary" @click="password">修改密码
          </el-button>
        </div>
      </div>
  </div>
</template>

<script setup>
import {reactive} from "vue";
import router from "@/router/index.js";

const data = reactive({})
const edit = () => {
  location.href = '/front/edit'
}
const password = () => {
  location.href = '/front/password'
}
</script>
<style scoped>
.selection {
  display: flex;
  align-items: center;
  justify-content: center;
  padding: 20px 20px;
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

.content {
  position: relative;
  float: none;
  z-index: 5;
}
</style>