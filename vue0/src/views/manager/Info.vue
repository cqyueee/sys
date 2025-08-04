<template>

  <div class="box" ><router-view>
    <div class="card" style="width: 500px;padding: 40px 20px;position:relative;bottom: 55px;margin-bottom: 40px">
      <div style="margin-bottom: 30px;font-size: 25px;text-align:center;color: #3781e3;font-weight: bold">请选择您要进行的操作</div>
        <div class="selection">
          <el-button style="width: 80%;font-size: 18px;height: 50px" type="primary" @click="edit">查看/修改个人信息</el-button>
        </div>
        <div class="selection">
          <el-button style="width: 80%;font-size: 18px;height: 50px" type="primary" @click="password">修改密码</el-button>
        </div>
      </div></router-view>
  </div>
</template>

<script setup>
import {reactive} from "vue";
import router from "@/router/index.js";

const data = reactive({})
const edit =() => {
  location.href = '/info/edit'
}
const password =() => {
  location.href = '/info/password'
}
</script>
<style scoped>
.selection {
  display: flex;
  align-items: center;
  justify-content: center;
  padding: 20px 20px;
}
</style>