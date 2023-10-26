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
        },{
            path: '/findEvents',
            component: () => import('@/view/EventPage/FindEvents.vue')
        },{
            path: '/event',
            component: () => import('@/view/EventPage/EventDetail.vue')
        },{
            path: '/comment',
            component: () => import('@/view/EventPage/Comments.vue')
        },{
            path: '/statistics',
            component: () => import('@/components/Statistics.vue')
        },
<<<<<<< HEAD

=======
>>>>>>> 165097780085639416e6f3c0e285992a8f76c0aa
        {
            path: '/share',
            component: () => import('@/components/Share.vue')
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
<<<<<<< HEAD
=======
        {
            path: '/announcement',
            name:'announcement',
            component: () => import('@/view/ANOPage/ANO.vue')
        },
        {
            path: '/map',
            component: () => import('@/view/Map.vue')
        },

>>>>>>> 165097780085639416e6f3c0e285992a8f76c0aa
    ]
})
