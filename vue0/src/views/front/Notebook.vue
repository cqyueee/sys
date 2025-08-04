<template>
  <div style="display: flex;justify-content: center">
    <div style="width: 67%;margin-top: 10px">
      <div class="card" style="width: 100%;padding: 25px 20px 15px 20px">
        <el-row :gutter="20" style="min-height: 630px">
          <el-col :span="6" v-for="item in data.tableData" :key="item.id">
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

        <div style="margin-top: 15px;margin-left: 15px" v-if="data.total">
          <el-pagination
              background
              @current-change="handleCurrentChange"
              v-model:current-page="data.pageNum"
              v-model:page-size="data.pageSize"
              layout="total, prev, pager, next"
              :total="data.total">
          </el-pagination>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup>
import {reactive} from "vue";
import request from "@/utils/request.js";
import {ElMessage} from "element-plus";
import {Back, Plus} from "@element-plus/icons-vue";

const data = reactive({
  name: null,
  pageNum: 1,
  pageSize: 8,
  total: 0,
  tableData: []
})


const loadNotebookList = (pageNum) => {
  if (pageNum) data.pageNum = pageNum
  request.get('/notebook/selectPage',
      {
        params: {
          status: '审核通过',
          pageNum: data.pageNum,
          pageSize:data.pageSize
        }
      }).then(res => {
    data.tableData = res.data.list
    data.total = res.data.total
  })
}

loadNotebookList(1)

const goDetail = (url) => {
  location.href = url
}

const handleCurrentChange = (pageNum) => {
  loadNotebookList(pageNum)
}


</script>

<style scoped>

</style>