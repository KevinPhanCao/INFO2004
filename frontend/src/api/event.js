import request from '@/utils/request'

//trendingEvents
export function trendingEvents() {
    return request({
        url: '/event/trendingEvents',
    }, function (error) {
        // 对请求错误做些什么
        console.log(error)
    });
}

//查找类别
export function getEventCategory() {
    return request({
        url: '/category',
    }, function (error) {
        // 对请求错误做些什么
        console.log(error)
    });
}


//latest events
export function latestEvents(data) {
    return request({
        url: '/event/latestEvents',
        data,
        method: 'post',
    }, function (error) {
        // 对请求错误做些什么
        console.log(error)
    });
}

//活动详细信息
export function getEvents(params) {
    return request({
        url: '/event',
        params
    }, function (error) {
        // 对请求错误做些什么
        console.log(error)
    });
}

//查找活动
export function toFindEvents(data) {
    return request({
        url: '/event/search',
        data,
        method: 'post',
    }, function (error) {
        // 对请求错误做些什么
        console.log(error)
    });
}

//是否已参加活动
export function hasParticipated(params) {
    return request({
        url: '/participation/is',
        params
    }, function (error) {
        // 对请求错误做些什么
        console.log(error)
    });
}

//参加活动
export function join_event(params) {
    return request({
        url: '/participation/insert',
        params
    }, function (error) {
        // 对请求错误做些什么
        console.log(error)
    });
}

//取消参加活动
export function not_join_event(params) {
    return request({
        url: '/participation/remove',
        params
    }, function (error) {
        // 对请求错误做些什么
        console.log(error)
    });
}


//查找活动分类
export function findEventsCategory(data) {
    return request({
        url: '/event/search',
        data,
        method: 'post',
    }, function (error) {
        // 对请求错误做些什么
        console.log(error)
    });
}

//按ID查找活动
export function findEventsById(params) {
    return request({
        url: '/event/byPublisher',
        params,
    }, function (error) {
        // 对请求错误做些什么
        console.log(error)
    });
}

//推荐的活动
export function recommendEvents() {
    return request({
        url: '/event/recommend',
    }, function (error) {
        // 对请求错误做些什么
        console.log(error)
    });
}

//我参加的活动
export function myEvents() {
    return request({
        url: '/event/myParticipate',
    }, function (error) {
        // 对请求错误做些什么
        console.log(error)
    });
}

//发布活动
export function publishEvent(data) {
    return request({
        url: '/event/events',
        method: 'post',
        data,
    }, function (error) {
        // 对请求错误做些什么
        console.log(error)
    });
}

//更新活动
export function updateEvent(data) {
    return request({
        url: '/event/events',
        method: 'put',
        data,
    }, function (error) {
        // 对请求错误做些什么
        console.log(error)
    });
}

//删除活动
export function delEvents(params) {
    return request({
        url: '/event/events',
        method: 'delete',
        params,
    }, function (error) {
        // 对请求错误做些什么
        console.log(error)
    });
}
