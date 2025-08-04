<template>
  <div style="display: flex;justify-content: center">
    <div style="width: 51%;margin-top: 10px">
      <div style="display:flex;width: 100%">
        <div class="card" style="width: 100%;padding: 15px">
          <div style="width: 100%;height: 580px;margin-bottom: 20px">
            <img v-if="data.form.cover"
                 :src="data.form.cover" alt=""
                 style=" width: 100%;height: 100%;border-radius: 5px;border: 1px solid #cbc7c7;"></div>
          <div style="display: flex; margin-bottom: 15px">
            <div style="display: flex; align-items: center;">
              <img :src="data.form.avatar" alt="" style="width: 45px; height: 45px; border-radius: 50%;margin-right: 10px">
              <span style="margin-left: 5px;font-size: 20px">{{ data.form.userName }}</span>
            </div>
            <div style="flex: 1; display: flex;height: 50px;align-items: center; justify-content: flex-end;font-size: 18px">
              <span style="font-size: 22px; color: #478181; font-weight: bold; margin-right: 2px">{{ data.form.count }}</span> 浏览
              <span style="font-size: 22px; color: #fa3636; font-weight: bold; margin-right: 2px; margin-left: 30px">{{ data.form.likesCount }}</span> 点赞
              <span style="font-size: 22px; color: #f3b849; font-weight: bold; margin-right: 2px; margin-left: 30px">{{ data.form.collectCount }}</span> 收藏
             <div style="display: flex;width: 105px;align-items: center;justify-content: center;margin-left: 30px">
               <div style="width: 50%;height: 100%;display: flex;align-items: center;justify-content: center">
                 <div
                     style=" color: #fa3636;font-weight: bold;font-size: 16px;cursor: pointer"
                     v-if="data.form.userLike" @click="like">
                   <img style="width: 30px;margin-right:2px" src="@/assets/like.svg" alt="">
                 </div>
                 <div
                     style="font-weight: bold;font-size: 16px;cursor: pointer"
                     v-else @click="like">
                   <img style="width: 36px;margin-right:2px" src="@/assets/like_fill.svg" alt="">
                 </div>
               </div>
               <div style="width: 50%;height: 100%;display: flex;align-items: center;justify-content: center">
                 <div
                     style="color: #f3b849;font-weight: bold;font-size: 16px;cursor: pointer"
                     v-if="data.form.userCollect" @click="collect">
                   <el-icon size="42px" style="margin-right:2px ">
                     <StarFilled/>
                   </el-icon>
                 </div>
                 <div
                     style="font-weight: bold;font-size: 16px;cursor: pointer"
                     v-else @click="collect">
                   <el-icon size="32px" style="margin-right:2px ">
                     <Star/>
                   </el-icon></div>
               </div>


              </div>
            </div>
          </div>
          <div style="padding: 5px;font-size: 21px;font-weight: bold">{{data.form.title}}</div>
          <div style="margin-top:5px;padding: 5px;font-size: 18px;line-height: 28px">{{data.form.content}}</div>
          <div style="margin-top: 20px;color: #8c939d;font-size: 17px">{{data.form.date}} 发布</div>
        </div>
      </div>



    <div style="display: flex;width: 100%;min-height: 260px;margin: 15px 0 20px 0">
      <div class="card" style="width: 100%;padding: 15px">
        <div style="margin-bottom: 20px;font-size: 22px;font-weight: bold;">评论 {{ data.commentCount }}</div>
        <div style="margin:10px 0px 20px 0px;padding-bottom: 18px;border-bottom-style:inset">
          <el-input v-model="data.content" type="textarea" placeholder="请输入评论">
          </el-input>
          <div style="text-align: right;margin-top: 8px">
            <el-button size="large" type="primary" @click="addComment">评论</el-button>
          </div>
        </div>
        <div>
          <div v-for="item in data.commentList" :key="item.id" style="margin-bottom: 15px">
            <div style="display: flex;margin-bottom: 15px">
              <img :src="item.avatar || 'https://cube.elemecdn.com/3/7c/3ea6beec64369c2642b92c6726f1epng.png'" alt=""
                   style="width: 45px;height: 45px;border-radius: 50%">
              <div style="padding-left: 10px;flex: 1;">
                <div style="margin-bottom: 8px;font-size: 17px;color: #8c939d">{{ item.userName }}</div>
                <div style="margin-bottom: 8px;font-size: 17px">{{ item.content }}</div>
                <div style="color: #8c939d;font-size: 16px">
                  <span>{{ item.time }}</span>
                  <span style="margin-left: 25px;cursor: pointer" @click="handleAdd(item)"><el-icon><ChatDotRound/></el-icon>评论</span>
                  <span @click="delComment(item.id)" v-if="item.userId === data.user.id"
                        style="margin-left: 10px;cursor: pointer"><el-icon><Delete/></el-icon>删除</span>
                </div>
                <div v-if="item.showReply">
                  <el-input type="textarea" placeholder="请输入回复" v-model="item.replyContent"></el-input>
                  <div style="text-align: right;margin-top: 5px">
                    <el-button type="primary" @click="addComment(item)">回复</el-button>
                  </div>
                </div>
              </div>
            </div>
            <div v-if="item.children" style="padding-left: 55px">
              <div v-for="sub in item.children" style="display: flex;margin-bottom: 15px">
                <img :src="sub.avatar || 'https://cube.elemecdn.com/3/7c/3ea6beec64369c2642b92c6726f1epng.png'" alt=""
                     style="width: 45px;height: 45px;border-radius: 50%">
                <div style="padding-left: 10px;flex: 1">
                  <div style="margin-bottom: 8px;font-size: 17px;color: #8c939d">{{ sub.userName }}
                    <span v-if="sub.parentUserName !== sub.userName"
                          style="padding-left: 5px">回复：{{ sub.parentUserName }}</span></div>
                  <div style="margin-bottom: 8px;font-size: 17px">{{ sub.content }}</div>
                  <div style="color: #8c939d;font-size: 16px">
                    <span>{{ sub.time }}</span>
                    <span @click="handleAdd(sub)" style="margin-left: 25px;cursor: pointer"><el-icon><ChatDotRound/></el-icon>评论</span>
                    <span @click="delComment(sub.id)" v-if="sub.userId === data.user.id"
                          style="margin-left: 10px;cursor: pointer"><el-icon><Delete/></el-icon>删除</span>
                  </div>
                  <div v-if="sub.showReply">
                    <el-input type="textarea" placeholder="请输入回复" v-model="sub.replyContent"></el-input>
                    <div style="text-align: right;margin-top: 5px">
                      <el-button type="primary" @click="addComment(sub)">回复</el-button>
                    </div>
                  </div>
                </div>
              </div>
            </div>
          </div>
        </div>
      </div>
    </div>
  </div>
  </div>
</template>

<script setup>
import {reactive, ref} from "vue";
import {Edit, Delete, Search, Star, StarFilled, Comment, ChatDotRound} from "@element-plus/icons-vue";
import request from "@/utils/request.js";
import {ElMessage, ElMessageBox} from "element-plus";
import router from "@/router/index.js";


const data = reactive({
  notebookId: router.currentRoute.value.query.id,
  form: {},
  user: JSON.parse(localStorage.getItem('sys-user') || '{}'),
  commentCount: 0,
  content: '',
  commentList: []
})

const handleAdd = (comment) => {
  comment.showReply = !comment.showReply
}

const loadNotebook = () => {
  data.notebookId = router.currentRoute.value.query.id
  request.get('/notebook/selectById/' + data.notebookId + "/" + data.user.id).then(res => {
    if (res.code === '200') {
      data.form = res.data
    } else {
      ElMessage.error(res.msg)
    }
  })
}
loadNotebook()

const collect = () => {
  request.post('/collect/set', {fid: data.notebookId, userId: data.user.id, module: '笔记'}).then(res => {
    if (res.code === '200') {
      loadNotebook()
    } else {
      ElMessage.error(res.msg)
    }
  })
}

const like = () => {
  request.post('/likes/set', {fid: data.notebookId, userId: data.user.id}).then(res => {
    if (res.code === '200') {
      loadNotebook()
    } else {
      ElMessage.error(res.msg)
    }
  })
}
const updateCount = () => {
  request.put('/notebook/updateCount/' + data.notebookId).then(res => {
    loadNotebook()
  })
}
updateCount()

const addComment = (comment) => {
  let dataComment = {
    fid: data.notebookId,
    userId: data.user.id,
    module: '笔记',
    content: data.content
  }

  if (comment && comment.replyContent && comment.replyContent.trim()) {
    // 处理父级评论的回复
    if (!comment.replyContent || !comment.replyContent.trim()) {
      ElMessage.warning('回复内容不能为空');
      return; // 阻止请求发送
    }
    dataComment.content = comment.replyContent.trim();
    dataComment.pid = comment.id;
  } else {
    // 处理普通评论
    if (!data.content || !data.content.trim()) {
      ElMessage.warning('评论内容不能为空');
      return; // 阻止请求发送
    }
    dataComment.content = data.content.trim();
  }
  request.post('/comment/add', dataComment).then(res => {
    if (res.code === '200') {
      ElMessage.success('评论成功')
      data.content = ''
      loadComment()
    } else {
      ElMessage.error(res.msg)
    }
  })
}
const loadComment = () => {
  request.get('/comment/selectTree/' + data.notebookId + '/笔记').then(res => {
    data.commentList = res.data || []
  })
  request.get('/comment/selectCount/' + data.notebookId + '/笔记').then(res => {
    data.commentCount = res.data || 0
  })
}
loadComment()

const delComment = (commentId) => {
  ElMessageBox.confirm('删除数据后无法恢复，您确认删除吗？', '删除确认', {type: 'warning'}).then(() => {
    request.delete('/comment/deleteById/' + commentId).then(res => {
      if (res.code === '200') {
        ElMessage.success('操作成功')
        loadComment() //删除后一定要重新加载最新的数据
      } else {
        ElMessage.error(res.msg)
      }
    })
  }).catch()
}
</script>

<style scoped>

</style>