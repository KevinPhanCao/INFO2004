import request from '@/utils/request'

//性别分布
export function sexualDistribution(params) {
    return request({
        url: '/analyze/sexRatio',
        params,
    }, function (error) {
        // 对请求错误做些什么
        console.log(error)
    });
}

export function ageDistribution(params) {
    return request({
        url: '/analyze/ageRatio',
        params,
    }, function (error) {
        // 对请求错误做些什么
        console.log(error)
    });
}