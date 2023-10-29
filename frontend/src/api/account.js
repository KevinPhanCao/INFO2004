/*存储所有和登录注册相关的接口*/
import request from '@/utils/request'

export function submitProfile(data){
    return request({
        url: '/profile/edit',
        method: 'post',
        data
    }, function (error) {
        console.log(error)
    });
}




//login
export function submitLogin(data) {
    return request({
        url: '/login',
        method: 'post',
        data
    }, function (error) {
        // 对请求错误做些什么
        console.log(error)
    });
}

//signUp
export function submitSignUp(data) {
    return request({
        url: '/user/signup/individual',
        method: 'post',
        data
    }, function (error) {
        // 对请求错误做些什么
        console.log(error)
    });
}

//verify_email
export function verifyEmail(data) {
    return request({
        url: '/password/forget',
        method: 'post',
        data
    }, function (error) {
        // 对请求错误做些什么
        console.log(error)
    });
}



//返回token供后台注册
export function returnToken4SignUp(params) {
    return request({
        url: '/account/signUp',
        params
    }, function (error) {
        // 对请求错误做些什么
        console.log(error)
    });
}

//忘记密码
export function forgetPass(data) {
    return request({
        url: '/password/forget',
        method: 'post',
        data
    }, function (error) {
        // 对请求错误做些什么
        console.log(error)
    });
}

//查询是否已经关注了
export function isFollowed(params) {
    return request({
        url: '/follow/is',
        params
    }, function (error) {
        // 对请求错误做些什么
        console.log(error)
    });
}

//被关注量
export function followedNum(params) {
    return request({
        url: '/follow/num',
        params
    }, function (error) {
        // 对请求错误做些什么
        console.log(error)
    });
}
//关注
export function follow(params) {
    return request({
        url: '/user/follow',
        params
    }, function (error) {
        // 对请求错误做些什么
        console.log(error)
    });
}

//取消关注
export function removeFollow(params) {
    return request({
        url: '/user/follow',
        method: 'delete',
        params
    }, function (error) {
        // 对请求错误做些什么
        console.log(error)
    });
}

//获取用户信息
export function getUserInfo(params) {
    return request({
        url: '/user',
        params
    }, function (error) {
        // 对请求错误做些什么
        console.log(error)
    });
}


//发送表单信息
export function resetPass(data){
    return request({
        url: '/password/reset',
        method: 'post',
        data
    }, function (error) {
        // 对请求错误做些什么
        console.log(error)
    });
}