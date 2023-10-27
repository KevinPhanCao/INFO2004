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

//latest events
export function latestEvents() {
    return request({
        url: '/event/latestEvents',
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