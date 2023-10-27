import Vue from 'vue'
import Vuex from 'vuex'

import createPersistedState from 'vuex-persistedstate'

Vue.use(Vuex)

// 存储所有数据的状态
const state = {
    isLogin: false,
    //token: '', //登陆状态

    lang:'en', //默认语言
    profile:{
        id: '',
        email: '',
        firstName:'',
        lastName:'',
        fullName:'',
        avatarUrl:'',
    },
    redirectRoute:''

}

const getters = {
    /*getToken(state) {   // 获取本地存储的登录信息
        return state.token
    },*/

    getLang(state){
        return state.lang
    },
    getRedirectRoute(state) {
        return state.redirectRoute
    },
    getLoginState(state) {
        return state.isLogin
    },
    getId(state) {
        return state.profile.id
    },
    getEmail(state) {
        return state.profile.email
    },
    getFirstName(state) {
        return state.profile.firstName
    },
    getLastName(state) {
        return state.profile.lastName
    },
    getFullName(state) {
        return state.profile.fullName
    },
    getAvatarUrl(state) {
        return state.profile. avatarUrl
    },

}

//唯一修改本地值的方法（同步阻塞）
const mutations = {
    /*$_setToken(state, value) { // 设置存储token
        state.token = value;
        //window.localStorage.setItem("token", value)
        state.isLogin = true
    },

    $_removeToken(state) {  // 删除token
        state.token = '';
        state.isLogin = false
        state.email = ''
        state.id = ''
    },
    */

    $_setLang(state, lang) { // 设置语言
        state.lang = lang;
    },
    $_setRedirectRoute(state, redirectRoute) { // 设置语言
        state.redirectRoute = redirectRoute;
    },

    /*Login要用到的*/
    $_setLoginState(state, data) {
        state.isLogin = data
    },

    $_setId(state, data) {
        state.profile.id = data
    },

    $_setEmail(state, data) {
        state.profile.email = data
    },

    $_setFirstName(state, data) {
        state.profile.firstName = data
        //自动更新全名
        state.profile.fullName = state.profile.fullName+' '+state.profile.lastName
    },
    $_setLastName(state, data) {
        state.profile.lastName = data
        state.profile.fullName = state.profile.fullName+' '+state.profile.lastName
    },
    $_setAvatarUrl(state, data) {
        state.profile.avatarUrl= data
    },

    $_signOut(state){
        state.isLogin = false
        state.profile.id = ''
        state.profile.email = ''
        state.profile.firstName = ''
        state.profile.lastName = ''
        state.profile.fullName = ''
        state.profile.avatarUrl =''
    }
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