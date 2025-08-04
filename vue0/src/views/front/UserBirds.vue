<template>
  <div style="display: flex;justify-content: center">
    <div style="margin: 15px auto;width: 52%">
      <div class="card" style="min-height: 330px">
        <div style="display: flex;margin-bottom: 20px;padding: 10px 10px 20px 10px;border-bottom-style:inset">
          <div style="flex: 1;display:flex;align-items: center;line-height: 14px">
            <div @click="load('collect')"
                 style="padding-left: 10px;cursor: pointer;color: #8c939d;color: #478181;font-weight: bold;font-size: 18px"> 收藏的科普
            </div>
          </div>
        </div>

        <div style="padding: 5px 20px 0 20px">
          <el-row :gutter="20">
            <el-col :span="8" v-for="item in data.birdsList" :key="item.id">
              <div style="cursor: pointer;margin-bottom: 30px" @click="goBirds('/front/birdDetail?id=' + item.id)">
                <img :src="item.picture" alt="" style="width: 100%;height: 200px;border-radius: 5px">
                <div style="display:flex;align-items: center;margin: 5px 0 8px 0;font-weight: bold">
                  <div style="flex: 1;width: 0;font-size: 16px;text-align: center">{{ item.name }}</div>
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
import {reactive, ref} from "vue";
import request from "@/utils/request.js";
import router from "@/router/index.js";
import {ElMessage, ElMessageBox} from "element-plus";
import {Edit} from "@element-plus/icons-vue";

const data = reactive({
  current: 'birds',
  birdsList: [],
  form: {},
  user: JSON.parse(localStorage.getItem('sys-user') || '{}'),
})

const formRef = ref()
const load = (type) => {
   let url = '/birds/selectCollect?' + "userId=" + data.user.id
  request.get(url).then(res => {
    data.birdsList = res.data || []
  })
}

load('collect')
const goBirds = (url) => {
  location.href = url
}


</script>
<style scoped>

</style>