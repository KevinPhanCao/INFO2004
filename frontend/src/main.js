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

/*router.beforeEach((to, from, next) => {
  //guard
    if (to.path === '/profile') {
    let token = store.getters.getToken
    if (!token) {
      next('/signIn')
    }
  }
  next()
})
*/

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
