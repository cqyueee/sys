<template>
  <div style="display: flex;justify-content: center">
    <div style="width: 67%;margin-top: 10px">
      <div class="card" style="width: 100%">
        <div v-for="type in data.typeList" :key="type" style="margin:15px 0px 15px 20px ">
          <strong style="margin-right: 20px ">{{ type }}:</strong>
          <span @click="loadBirds(1,item.name)" :class="{'category-active' : data.category === item.name}"
                style="margin-right: 20px;cursor: pointer"
                v-for="item in data.categoryList.filter(v=>v.type === type)">{{ item.name }}</span>
        </div>
      </div>
      <div class="card" style="width: 100%;margin-top: 12px">
        <div style="height: 90%;padding: 5px 10px 0 8px">
          <el-row :gutter="20" style="min-height: 490px">
            <el-col :span="6" v-for="item in data.tableData" :key="item.id" style="">
              <div style="cursor: pointer;margin-bottom: 15px" @click="goBirds('/front/birdDetail?id=' + item.id)">
                <img :src="item.picture" alt="" style="width: 100%;height: 200px;border-radius: 5px">
                <div class="line1" style="margin: 5px 0;font-size: 16px;text-align: center;font-weight: bold">{{ item.name }}</div>
              </div>
            </el-col>
          </el-row>
        </div>
        <div style="margin:0px 0 10px 10px">
          <el-pagination
              background
              @current-change="handleCurrentChange"
              v-model:current-page="data.pageNum"
              v-model:page-size="data.pageSize"
              layout="total,prev,pager,next"
              :total=data.total
          />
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
import router from "@/router/index.js";

const data = reactive({
  name: router.currentRoute.value.query.name,
  categoryList: [],
  typeList: [],
  category: null,
  tableDate: [],
  pageNum: 1,
  pageSize: 8,
  total: 0,
  loadBirds: []
})

const load = () => {
  request.get('/category/selectAll').then(res => {
    data.categoryList = res.data
    data.typeList = new Set(data.categoryList.map(v => v.type))
    console.log(data.typeList)
  })
}
load()

const handleCurrentChange = (pageNum) => {
  loadBirds(pageNum, null)
}

const goBirds = (url) => {
  location.href = url
}

const loadBirds = (pageNum, category) => {
  if (pageNum) data.pageNum = pageNum
  if (category) data.category = category
  request.get('/birds/selectPage', {
    params: {
      pageNum: data.pageNum,
      pageSize: 8,
      category: data.category,
      name:data.name
    }
  }).then(res => {
    data.tableData = res.data.list
    data.total = res.data.total
  })
}
loadBirds(1, null)
</script>

<style scoped>
.category-active {
  color: #478181;
  font-weight: bold;
}

</style>