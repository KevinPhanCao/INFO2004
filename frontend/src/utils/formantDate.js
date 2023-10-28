export function formatDate(date) {
    var date=new Date(date)
    const options = {
        year: 'numeric',
        month: 'long',
        day: 'numeric',
    }
    return date.toLocaleDateString('en-AU', options);
}
export function formatDateShowTime(date){
    var date=new Date(date)
    const options = {
        year: 'numeric',
        month: 'short',
        day: 'numeric',
        hour: '2-digit',
        minute: '2-digit',
    }
    return date.toLocaleDateString('en-AU', options);
}

export function upperCase(str){
    return str.toUpperCase();
}

export function capitalizeFirstLetter(str){
    return str.charAt(0).toUpperCase() + str.slice(1);
}