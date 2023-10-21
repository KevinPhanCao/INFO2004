import Vue from 'vue'
import Vuex from 'vuex'

import createPersistedState from 'vuex-persistedstate'

Vue.use(Vuex)

// 存储所有数据的状态
const state = {
    isLogin: false,
    token: '', //登陆状态
    email: '',
    id: '',
    lang:'en', //默认语言
}

const getters = {
    getToken(state) {   // 获取本地存储的登录信息
        return state.token
    },
    getLoginState(state) {
        return state.isLogin
    },
    getEmail(state) {
        return state.email
    },
    getId(state) {
        return state.id
    },
    getLang(state){
        return state.lang
    }
}

//唯一修改本地值的方法（同步阻塞）
const mutations = {
    $_setToken(state, value) { // 设置存储token
        state.token = value;
        //window.localStorage.setItem("token", value)
        state.isLogin = true
    },
    $_setLang(state, lang) { // 设置存储token
        state.lang = lang;
    },

    $_removeToken(state) {  // 删除token
        state.token = '';
        state.isLogin = false
        state.email = ''
        state.id = ''
    },
    $_setEmail(state, data) {
        state.email = data
    },
    $_setId(state, data) {
        state.id = data
    },

}

//异步调用
const actions = {
    asyncUpdateToken(context, value) {
        context.commit('$_setToken', value)
    }
}

export default new Vuex.Store({
    plugins: [createPersistedState()],
    state,
    getters,
    mutations,
    actions
})