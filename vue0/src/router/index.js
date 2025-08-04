import {createRouter, createWebHistory} from 'vue-router'

const router = createRouter({
    history: createWebHistory(import.meta.env.BASE_URL),
    routes: [
        {
            path: '',
            redirect: '/login'
        },
        {
            path: '/',
            name: 'manger',
            meta: {title: '主页'},
            component: () => import('../views/Manager.vue'),
            redirect: '/home',
            children: [
                {
                    path: 'home',
                    name: 'home',
                    meta: {title: '系统首页'},
                    component: () => import('../views/manager/Home.vue')
                },
                {
                    path: 'category',
                    name: 'category',
                    meta: {title: '标签分类'},
                    component: () => import('../views/manager/Category.vue')
                },
                {
                    path: 'comment',
                    name: 'comment',
                    meta: {title: '评论管理'},
                    component: () => import('../views/manager/Comment.vue')
                },
                {
                    path: 'sideshow',
                    name: 'sideshow',
                    meta: {title: '轮播图管理'},
                    component: () => import('../views/manager/Sideshow.vue')
                },
                {
                    path: 'note',
                    name: 'note',
                    meta: {title: '笔记管理'},
                    component: () => import('../views/manager/Note.vue')
                },
                {
                    path: 'info',
                    name: 'info',
                    meta: {title: '个人信息'},
                    component: () => import('../views/manager/Info.vue')},
                {
                    path: 'info',
                    meta: {title: '个人信息'},
                    component: () => import('../views/SubView.vue'),
                    children:[{
                        path: '/info/edit',
                        name: 'edit',
                        meta: {title: '编辑信息'},
                        component: () => import('../views/manager/Edit.vue')
                    },
                        {
                            path: '/info/password',
                            name: 'password',
                            meta: {title: '修改密码'},
                            component: () => import('../views/manager/Password.vue')
                        },]
                },

                {
                    path: 'birds',
                    name: 'birds',
                    meta: {title: '科普信息'},
                    component: () => import('../views/manager/Birds.vue')
                },
                {
                    path: 'admin',
                    name: 'admin',
                    meta: {title: '管理员信息'},
                    component: () => import('../views/manager/Admin.vue')
                },
                {
                    path: 'user',
                    name: 'user',
                    meta: {title: '普通用户信息'},
                    component: () => import('../views/manager/User.vue')
                },
                {
                    path: 'user',
                    name: 'user',
                    meta: {title: '用户信息'},
                    component: () => import('../views/manager/User.vue')
                },
            ]
        },
        {path: '/login', name: 'login', meta: {title: '登录系统'}, component: () => import('../views/Login.vue')},
        {
            path: '/register',
            name: 'register',
            meta: {title: '注册界面'},
            component: () => import('../views/Register.vue')
        },
        {
            path: '/front',
            name: 'front',
            meta: {title: '前台'},
            component: () => import('../views/Front.vue'),
            redirect: '/front/home',
            children:[
                {
                    path: '/front/home',
                    name:'frontHome',
                    meta: {title:'前台主页'},
                    component: () => import('../views/front/Home.vue'),
                },
                {
                    path: '/front/birds',
                    name:'frontBirds',
                    meta: {title:'科普界面'},
                    component: () => import('../views/front/Birds.vue'),
                },
                {
                    path: '/front/notebook',
                    name:'frontNotebook',
                    meta: {title:'鸟类界面'},
                    component: () => import('../views/front/Notebook.vue'),
                },
                {
                    path: '/front/userBirds',
                    name:'userBirds',
                    meta: {title:'收藏科普'},
                    component: () => import('../views/front/UserBirds.vue'),
                },
                {
                    path: '/front/collectNotebook',
                    name:'collectNotebook',
                    meta: {title:'收藏笔记'},
                    component: () => import('../views/front/CollectNotebook.vue'),
                },
                {
                    path: '/front/userNote',
                    name:'userNote',
                    meta: {title:'个人笔记'},
                    component: () => import('../views/front/UserNote.vue'),
                },
                {
                    path: '/front/birdDetail',
                    name:'frontBirdDetail',
                    meta: {title:'科普详情'},
                    component: () => import('../views/front/BirdDetail.vue'),
                },
                {
                    path: '/front/notebookDetail',
                    name:'frontNotebookDetail',
                    meta: {title:'笔记详情'},
                    component: () => import('../views/front/NotebookDetail.vue'),
                },
                {
                    path: '/front/info',
                    name:'frontInfo',
                    meta: {title:'个人信息'},
                    component: () => import('../views/front/Info.vue'),
                },
                {
                    path: '/front/edit',
                    name:'frontEdit',
                    meta: {title:'个人信息'},
                    component: () => import('../views/front/Edit.vue'),
                },
                {
                    path: '/front/password',
                    name:'frontPassword',
                    meta: {title:'个人信息'},
                    component: () => import('../views/front/Password.vue'),
                },
            ]
        }


    ],
})

router.beforeEach((to, from, next) => {
    document.title = to.meta.title
    next()
})

export default router
