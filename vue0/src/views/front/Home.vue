<template>
  <div style="display: flex;justify-content: center">
    <div style="width: 67%;margin-top: 10px">
      <div class="card" style="width: 100%">
        <el-carousel height="520px" style="border-radius: 8px">
          <el-carousel-item v-for="item in data.sideshowDate" :key="item.id">
            <img :src="item.img" alt="" style="height:520px;width: 100%;border-radius: 8px">
          </el-carousel-item>
        </el-carousel>
      </div>
      <div class="card" style="margin: 15px 0;width: 100%">
        <div style="margin-bottom: 20px;display: flex;align-items: center">
          <div style="font-weight: bold;font-size: 22px;flex:1;">每日一科普</div>
          <a style="color: #5498f1;text-decoration: none" href="/front/birds">更多>></a>
        </div>
        <div style="padding: 0 10px 0 10px">
          <el-row :gutter="15">
            <el-col :span="6" v-for="item in data.recommendBirds" :key="item.id">
              <div style="cursor: pointer" @click="goBirds('/front/birdDetail?id=' + item.id)">
                <img :src="item.picture" alt="" style="width: 100%;height: 200px;border-radius: 5px">
                <div class="line1" style="margin: 5px 0;font-size: 16px;text-align: center;font-weight: bold">{{ item.name }}</div>
              </div>
            </el-col>
          </el-row>
        </div>
      </div>
      <div class="card" style="margin: 15px 0;width: 100%">
        <div style="margin-bottom: 20px;display: flex;align-items: center">
          <div style="font-weight: bold;font-size: 22px;flex:1;">笔记分享</div>
          <a style="color: #5498f1;text-decoration: none" href="/front/notebook">更多>></a>
        </div>
        <div style="padding: 0 10px 0 10px">
          <el-row :gutter="20" style="min-height: 630px">
            <el-col :span="6" v-for="item in data.notebookList" :key="item.id">
              <div style="cursor: pointer; margin-bottom: 10px" @click="goDetail('/front/notebookDetail?id=' + item.id)">
                <img :src="item.cover" alt="" style="width: 100%; height: 200px; border-radius: 5px 5px 0 0">
                <div
                    style="margin-bottom: 20px;box-shadow: -3px 3px 3px -2px rgba(0,0,0,0.1), 3px 3px 3px -2px rgba(0,0,0,0.1); padding: 8px 5px 10px 5px">
                  <div style="margin-bottom: 10px; font-size: 18px;margin-left: 3px" class="line1">{{ item.title }}</div>
                  <div style="display: flex; align-items: center">
                    <img style="width: 35px; height: 35px; border-radius: 50%" :src="item.avatar || 'https://cube.elemecdn.com/3/7c/3ea6beec64369c2642b92c6726f1epng.png'" alt="">
                    <span style="color: #666; margin-left: 10px">{{ item.userName }}</span>
                  </div>
                </div>
              </div>
            </el-col>
          </el-row>
        </div>
      </div>
    </div>

  </div>
</template>

<script setup>
import {reactive} from "vue";
import request from "@/utils/request.js";
import router from "@/router/index.js";
import {ElMessage} from "element-plus";

const data = reactive({
  sideshowDate: [],
  recommendBirds: [],
  notebookList: []
})

const goBirds = (url) => {
  location.href = url
}

const goDetail = (url) => {
  location.href = url
}

const loadSideshow = () => {
  request.get('sideshow/selectAll').then(res => {  //新增的对象里面没有ID
    if (res.code === '200') {
      data.sideshowDate = res.data || []
    } else {
      ElMessage.error(res.msg)
    }
  })
}
loadSideshow()

const loadRecommendBirds = () => {
  request.get('birds/selectAllBirds').then(res => {
    if (res.code === '200') {
      data.recommendBirds = res.data.list
    } else {
      ElMessage.error(res.msg)
    }
  })
}
loadRecommendBirds()

const loadNotebookList = () => {
  request.get('notebook/selectAllNotebook',{ params: { status: '审核通过', pageSize: 8} }).then(res => {  //新增的对象里面没有ID
    if (res.code === '200') {
      data.notebookList = res.data.list
    } else {
      ElMessage.error(res.msg)
    }
  })
}
loadNotebookList()
</script>

<style scoped>
</style>