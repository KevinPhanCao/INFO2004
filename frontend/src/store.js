import Vue from 'vue'
import Vuex from 'vuex'

import createPersistedState from 'vuex-persistedstate'

Vue.use(Vuex)

// 存储所有数据的状态
const state = {
    isLogin: false,
    token: '',
    email: '',
    id: '',
    trolley: new Array(),
    totalPrice: 0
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
    getTrolley(state) {
        return state.trolley
    },
    getPrice(state) {
        /*更新价格 */
        let sum = 0
        for (var key in state.trolley) {
            console.log(state.trolley[key].value.price)
            console.log(state.trolley[key].value.quantity)
            sum += state.trolley[key].value.price * state.trolley[key].value.quantity
        }
        return sum
    }
}

//唯一修改本地值的方法（同步阻塞）
const mutations = {
    $_setToken(state, value) { // 设置存储token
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
    $_setEmail(state, data) {
        state.email = data
    },
    $_setId(state, data) {
        state.id = data
    },
    /*key是id，value是{title,price,quantity} */
    $_addItem(state, data) {
        if (state.trolley[data.key]) {
            data.value.quantity += state.trolley[data.key].value.quantity
            state.trolley[data.key] = data
        } else {
            state.trolley[data.key] = data
        }
    },
    $_modifyItem(state, data) {
        if (data.value.quantity > 0) {
            state.trolley[data.key].value.quantity = data.value.quantity
        } else {
            delete state.trolley[data.key]
        }
    },
    $_resetTrolley(state) {
        state.trolley = new Array()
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