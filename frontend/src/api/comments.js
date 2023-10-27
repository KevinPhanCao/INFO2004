import request from '@/utils/request'

//查找评论
export function findComments(params) {
    return request({
        url: '/event/events/comments',
        method:'get',
        params
    }, function (error) {
        // 对请求错误做些什么
        console.log(error)
    });
}

//回复评论

export function submitComments(data) {
    return request({
        url: '/event/events/comments',
        method: 'post',
        data
    }, function (error) {
        // 对请求错误做些什么
        console.log(error)
    });
}