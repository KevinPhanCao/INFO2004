import Vue from 'vue'
import App from './App';

import router from './router.js';
import store from './store.js';

import axios from 'axios'
import VueAxios from 'vue-axios'
import Cookies from 'js-cookie';

import Vuex from 'vuex'

import bcrypt from 'bcryptjs';

import i18n from './lang'




import './assets/style/global.css'

import VueQuillEditor from 'vue-quill-editor'

// 引入 Quill 的 CSS 样式
import 'quill/dist/quill.core.css'
import 'quill/dist/quill.snow.css'
import 'quill/dist/quill.bubble.css'

// 使用 Vue.use() 注册为全局组件
Vue.use(VueQuillEditor)
router.beforeEach((to, from, next) => {
    /*如果访问登陆页面，则记录路由*/
    if (to.name == 'login' && from.name !== 'login') {
        // 如果访问的不是登录页面，则保存当前路由
        store.commit('$_setRedirectRoute', from.fullPath)
    }

    /*如果访问的是需要登陆的页面，则记录路由*/
    if (to.matched.some(record => record.meta.requiresAuth)) {
        if (!Cookies.get('userToken')) {
            // 用户未登录，将当前路由保存下来
            store.commit('$_setRedirectRoute', to.fullPath);
            next({ name: 'login' });
        } else {
            next();
        }
    }
    next()
})


Vue.config.productionTip = false
Vue.use(bcrypt);
Vue.use(VueAxios, axios);
Vue.use(Vuex);

new Vue
(
    {
        router,  // es6语法，相当于router:router,
        store,
        i18n,
        render: h => h(App)
    }
).$mount('#app')


/*global value */