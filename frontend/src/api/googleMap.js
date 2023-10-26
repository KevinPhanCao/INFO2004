// 在你的API文件中
import request from '@/utils/request'

export function showMap(eventId){
    return request({
        url: `/events/${eventId}/map`,
        method: 'get',
    }).catch(error => {
        console.error("Error fetching map:", error);
    });
}

export function uploadMap(eventId, data){
    return request({
        url: `/events/${eventId}/map`,
        method: 'put',
        data
    }).catch(error => {
        console.error("Error uploading map:", error);
    });
}
