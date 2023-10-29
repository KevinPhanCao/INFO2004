/*封装axios请求的一些东西 */
import axios from "axios";
import store from '@/store.js';
import Cookies from "js-cookie";

const instance = axios.create({
    baseURL: 'http://localhost:8080/',
    withCredentials: true
});

// 添加请求拦截器(前端->后端)
instance.interceptors.request.use(function (config) {
    /* 在发送请求之前做些什么(判断用户是否是登陆状态）*/
    //config.headers['Authorization'] = 'Bearer ' + Cookies.get('userLoggedIn');
    //const token = store.state.token;
    //console.log(Cookies.get('userLoggedIn'))
    /* token && (config.headers.Authorization = token);*/
    /*if(Cookies.get('userToken')){
        Cookies.set("userToken", 'What are you doing', { expires: 7 });
    }*/
    /*console.log("COOKIE")
    console.log(config.headers)
    console.log(config.headers.Cookie)*/
    /*console.log(window.sessionStorage)*/
    return config
}, function (error) {
    // 对请求错误做些什么
    return Promise.reject(error);
});

// 添加响应拦截器(后端->前端)
instance.interceptors.response.use(function (response) {
    // 2xx 范围内的状态码都会触发该函数。
    // 直接返回具体数据内容

    return response.data;

}, function (error) {
    // 超出 2xx 范围的状态码都会触发该函数。
    // 对响应错误做点什么
    console.log(error)
    return error;
});

export default instance;