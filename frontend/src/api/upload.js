import request from '@/utils/request'

export function submitAvatar(data){
    return request({
        url: `/upload-avatar`,
        method: 'put',
        data
    },function (error) : void{
        console.log(error)

    });
}
