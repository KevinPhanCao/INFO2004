import request from '@/utils/request'

//latestEvents
export function trendingEvents() {
    return request({
        url: '/event/trendingEvents',
    }, function (error) {
        // 对请求错误做些什么
        console.log(error)
    });
}