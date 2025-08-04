<template>
  <div>
    <div style="height: 120px;"></div>
    <div class="top">
      <div style="height: 55px;background-color: #478181;display: flex">
        <div style="width: 380px;display: flex;align-items: center;padding-left: 20px">
          <img style="width: 50px;padding-right: 10px" src="@/assets/bird-logo.png" alt="">
          <span
              style="font-size: 23px;font-weight: bold;color: #ffffff;text-shadow:#7c7c7c 1px 1px">鸟类科普与交流平台</span>
        </div>
        <div style="flex: 1"></div>
        <div style="width: fit-content;display: flex;align-items: center;padding-right: 20px">
          <div style="padding-left: 20px;display: flex">
            <div>
              <el-icon size="20px" style="margin-right: 6px;color: white;padding-top: 11px">
                <SwitchButton/>
              </el-icon>
            </div>
            <div class="hover-box" :class="{'hover-active':data.hover}" @click="exit" @mouseover="data.hover = true"
                 @mouseleave="data.hover = false">
              退出登录
            </div>
          </div>
        </div>
      </div>
      <!--头部开始 -->
      <div style="height: 65px;background-color: #ffffff;display: flex;align-items: center;border-bottom-style:inset">

        <div style="display:flex;flex: 1;height: 100%">
          <div style="width: 350px;height: 100%;padding-top: 20px;padding-left: 40px">
            <el-input v-model="data.name" style="width: 200px;margin-right: 10px"
                      placeholder="请输入想要查询的鸟类信息"></el-input>
            <el-button @click="search" style="background-color: #4a8a8a; border-color: #478181; color: #fff">搜索
            </el-button>
          </div>
          <div style="height: 100%;width: 1000px">
            <el-menu
                :default-active="$route.path"
                mode="horizontal" router
                style="border: 0px;height: 100%">
              <el-menu-item index="/front/home" style="width: 110px;font-weight: bold;font-size: 16px">首 页
              </el-menu-item>
              <el-menu-item index="/front/birds" style="width: 110px;font-weight: bold;font-size: 16px">鸟类科普
              </el-menu-item>
              <el-menu-item index="/front/notebook" style="width: 110px;font-weight: bold;font-size: 16px">鸟类笔记
              </el-menu-item>
              <el-menu-item index="/front/userBirds" style="width: 110px;font-weight: bold;font-size: 16px">收藏科普
              </el-menu-item>
              <el-menu-item index="/front/collectNotebook" style="width: 110px;font-weight: bold;font-size: 16px">收藏笔记
              </el-menu-item>
              <el-menu-item index="/front/userNote" style="width: 110px;font-weight: bold;font-size: 16px">我的笔记
              </el-menu-item>
              <el-menu-item index="/front/info" style="width: 110px;font-weight: bold;font-size: 16px">个人信息
              </el-menu-item>
            </el-menu>
          </div>
        </div>
        <div style="width: fit-content;display: flex;align-items: center;padding-right: 20px">
          <img :src="data.user.avatar || 'https://cube.elemecdn.com/3/7c/3ea6beec64369c2642b92c6726f1epng.png'" alt=""
               style="width: 50px;height: 50px;border-radius: 50%">
          <span style="color: #000000;margin-left: 10px">{{ data.user.name }}</span>
        </div>
      </div>
    </div>
    <!-- 头部结束 -->
    <!--右侧主体区域开始-->
    <div style="display: flex;height: calc(100vh  - 133px);padding: 5px">
      <div style="flex:1;width: 0;background-color: #ffffff">
        <RouterView @updateUser="updateUser"/>
      </div>
    </div><!--右侧主体区域结束-->
  </div>
</template>
<script setup>
import {reactive} from "vue";
import {Back, DataAnalysis, House, SwitchButton, User} from "@element-plus/icons-vue";
import router from "@/router/index.js";
import {ElMessageBox} from "element-plus";
import request from "@/utils/request.js";
import {ref} from 'vue'


const data = reactive({
  name: router.currentRoute.value.query.name,
  user: JSON.parse(localStorage.getItem('sys-user')),
  menus: [
    {text: '首页', path: '/front/home'},
    {text: '个人信息', path: '/front/info'},
  ],
  return: {
    hover: false,
  }
})

const search = () =>{
  window.open('/front/birds?name=' + data.name)
}

const changePath = (path) => {
  location.href = path
}
const updateUser = () => {
  data.user = JSON.parse(localStorage.getItem('sys-user'))
}

const exit = () => {
  ElMessageBox.confirm('是否退出当前账号，返回登录界面？', '退出确认', {type: 'warning'}).then(() => {
    localStorage.removeItem('sys-user')  //清除当前登录用户的缓存数据
    location.href = '/login'    //退出到登录页面
  })
}
</script>
<style scoped>
.top {
  position: fixed;
  top: 0;
  left: 0;
  width: 100%;
  z-index: 1000; /* 确保导航栏在其他内容之上 */
}
.hover-box {
  color: #f1f5f3;
  transition: background-color 0.3s ease;
  font-size: 17px;
  padding-top: 9px;

}

.hover-active {
  color: #ffffff;
  font-size: 18px;
  padding-top: 9px;
}

.menu-item {
  height: 50%;
  display: flex;
  align-items: center;
  margin-right: 30px;
  font-size: 16px;
  cursor: pointer;
}

.menu-item:hover {
  color: #FFB31A;
  font-weight: bold;
}

.menu-item-active {
  color: #FFB31A;
  font-weight: bold;
  border-bottom: 3px solid #FFB31A;
}
</style>