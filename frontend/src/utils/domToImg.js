import html2canvas from "html2canvas"

export function ToImage(element){
    html2canvas(element, {
        useCORS: true // 添加这个选项以解决跨域问题
    }).then((canvas) => {
        const link = document.createElement('a');
        link.href = canvas.toDataURL('image/png');
        link.download = Date.parse(new Date())+'.png';
        link.click();
    });
}