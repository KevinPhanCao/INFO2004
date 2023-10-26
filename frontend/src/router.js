import Vue from 'vue'
import Router from 'vue-router'

import ElementUI from 'element-ui';
import 'element-ui/lib/theme-chalk/index.css';
//import { component } from 'vue/types/umd';
//import { component } from 'vue/types/umd';

Vue.use(ElementUI);
Vue.use(Router)

export default new Router({
    routes: [
        {
            path: '/navigation',
            component: () => import('@/components/NavigationBar.vue')
        },
        {
            path: '/home',
            component: () => import('@/view/MainPage/Home.vue'),
            meta: {
                keepAlive: true    //true为需要缓存，false为不需要缓存（不需要的也可以不加）
            },
        },
        {
            path: '/',
            redirect: '/home'
        },
        {
            path: '/login',
            component: () => import('@/view/LoginPage/LoginPage.vue')
        },
        {
            path: '/resetPassword',
            component: () => import('@/view/LoginPage/ResetPassword.vue')
        },{
            path: '/onlineChat',
            component: () => import('@/view/ChatPage/Chat.vue')
        },
        /*活动相关的界面*/
        {
            path: '/event',
            component: () => import('@/view/EventPage/EventDetail.vue')
        },
        {
            path: '/findEvents',
            component: () => import('@/view/EventPage/FindEvents.vue')
        },{
            path: '/publishEvent',
            component: () => import('@/view/EventPage/PublishEvent.vue')
        },
        {
            path: '/comment',
            component: () => import('@/components/Comments.vue')
        },{
            path: '/statistics',
            component: () => import('@/components/Statistics.vue')
        },
        {
            path: '/share',
            component: () => import('@/components/Share.vue')
        },
        /*展示信息页面*/
        {
            path: '/information',
            component: () => import('@/view/INFOPage/information.vue')
        },
        {
            path: '/profile',
            component: () => import('@/view/ProfilePage/ProfilePage.vue')
        },
        {
            path: '/notification',
            component: () => import('@/view/NotificationPage/Notification.vue')
        },
        {
            path: '/feedback',
            name:'feedback',
            component: () => import('@/view/FeedbackPage/Feedback.vue')
        },
        {
            path: '/announcement',
            name:'announcement',
            component: () => import('@/view/ANOPage/ANO.vue')
        },
        {
            path: '/map',
            component: () => import('@/view/Map.vue')
        },
        {
            path: '/activity',
            component: () => import('@/view/ActivityPage/Activity.vue')
        },
    ]
})
