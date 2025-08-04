<template>
  <div>
    <!--头部开始 -->
    <div style="height: 80px;background-color: #478181;display: flex;align-items: center">
      <div style="width: 300px;display: flex;align-items: center;padding-left: 20px">
        <img style="width: 75px;padding-right: 10px" src="@/assets/bird-logo.png" alt="">
        <span style="font-size: 35px;color: #ffffff;font-weight:bold;text-shadow:#dddddd 1px 1px">后台管理系统</span>
      </div>
      <div style="width:500px;display: flex;align-items: center;padding-left: 20px;padding-top: 15px">
        <el-breadcrumb :separator-icon="ArrowRight">
          <el-breadcrumb-item
              v-for="(item,index) in $route.matched"
              :key="index"
              :to="{ path: item.path}">
            {{item.meta.title}}</el-breadcrumb-item>
        </el-breadcrumb>
      </div>
      <div style="flex: 1"></div>
      <div style="width: fit-content;display: flex;align-items: center;padding-right: 20px">
        <img :src="data.user.avatar || 'https://cube.elemecdn.com/3/7c/3ea6beec64369c2642b92c6726f1epng.png'" alt="" style="width: 50px;height: 50px;border-radius: 50%">
        <span style="color: white;margin-left: 10px">{{ data.user.name  || '管理员'}}</span>
      </div>
    </div>
    <!-- 头部结束 -->

    <!-- 下面部分 -->
    <div style="display: flex">
      <!--左侧导航菜单开始-->
      <div style="width: 200px;border-right: 1px solid #ddd;min-height: calc(100vh  - 80px)">
        <el-menu router :default-active="router.currentRoute.value.path" style="border: 0">
          <el-menu-item index="/home">
            <el-icon><House/></el-icon>
            系统首页</el-menu-item>
          <el-sub-menu index="1">
            <template #title>
              <el-icon><Files /></el-icon>
              <span>信息管理</span>
            </template>
            <el-menu-item index="/sideshow">轮播图管理</el-menu-item>
            <el-menu-item index="/category">标签分类</el-menu-item>
            <el-menu-item index="/birds">科普信息</el-menu-item>
            <el-menu-item index="/note">笔记管理</el-menu-item>
            <el-menu-item index="/comment">评论管理</el-menu-item>
          </el-sub-menu>
          <el-sub-menu index="1">
            <template #title>
              <el-icon><Files /></el-icon>
              <span>用户管理</span>
            </template>
            <el-menu-item index="/admin">管理员信息</el-menu-item>
            <el-menu-item index="/user">普通用户信息</el-menu-item>
          </el-sub-menu>
          <el-menu-item index="/info">
            <el-icon><User /></el-icon>
            个人信息</el-menu-item>
          <el-menu-item @click="logout">
            <el-icon><SwitchButton/></el-icon>
            退出登录</el-menu-item>
        </el-menu>
      </div>
      <!--左侧导航菜单结束-->
      <!--右侧主体区域开始-->
      <div style="flex:1;width: 0;background-color: #f7fdff;padding: 10px">
        <RouterView @updateUser="updateUser"/>
      </div>
      <!--右侧主体区域结束-->
    </div>
    <!-- 下面结束 -->
  </div>
</template>
<script setup>
import {reactive} from "vue";
import {DataAnalysis, House, SwitchButton, User} from "@element-plus/icons-vue";
import router from "@/router/index.js";
import { ArrowRight } from '@element-plus/icons-vue';
import {ElMessageBox} from "element-plus";
import request from "@/utils/request.js";

const data = reactive({
  user:JSON.parse(localStorage.getItem('sys-user'))
})

const logout =() => {
  ElMessageBox.confirm('是否退出当前账号，返回登录界面？','退出确认', { type:'warning'}).then(() =>{
    localStorage.removeItem('sys-user')  //清除当前登录用户的缓存数据
    location.href = '/login'    //退出到登录页面
     })
}

const updateUser = () => {
  data.user = JSON.parse(localStorage.getItem('sys-user'))
}
</script>

<style>
.el-menu .is-active{
  background: #e6ecf7;
}
.el-breadcrumb .el-breadcrumb__inner.is-link,.el-breadcrumb__separator{
  color: #ffffff;
  font-size: 16px;
}
</style>