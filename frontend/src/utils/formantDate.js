export function formatDate(date) {
    var date=new Date(date)
    const options = {
        year: 'numeric',
        month: 'long',
        day: 'numeric',
    }
    const formattedDate = date.toLocaleDateString('en-AU', options);
    return formattedDate;
}