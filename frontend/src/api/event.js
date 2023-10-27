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

//查找活动
export function getEvents(params) {
    return request({
        url: '/event',
        params
    }, function (error) {
        // 对请求错误做些什么
        console.log(error)
    });
}
