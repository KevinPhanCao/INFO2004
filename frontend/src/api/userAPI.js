import request from '@/utils/request'

export const getUserAvatar = (userId) => {
    return request.get(`/user/${userId}/avatar`);
}

export const uploadUserAvatar = (userId, avatarFile) => {
    const formData = new FormData();
    formData.append('file', avatarFile);

    return request.put(`/user/${userId}/upload-avatar`, formData, {
        headers: {
            'Content-Type': 'multipart/form-data'
        }
    });
}

