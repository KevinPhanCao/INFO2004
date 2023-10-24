<template>
  <div class="share">
    <div class="share_container">
      <div>
        <div class="circle"></div>
      </div>
    </div>
  </div>
</template>

<script>
export default {
  data(){
    return{
      centerDialogVisible: false
    }
  }
}
</script>

<style scoped>
.share{
  height: 100%;
  width:100%
}
.share_container{
  width: 200px;
  height: 100px;
  position: relative;
  background-color: #3498db; /* 矩形的背景颜色 */
}

.circle {
  width: 100px;
  height: 50px;
  background-color: transparent; /* 洞的背景颜色为透明 */
  position: absolute;
  top: 25px; /* 调整洞的垂直位置，使其居中 */
  left: 50px; /* 调整洞的水平位置，使其居中 */
}

.circle::before {
  content: "";
  display: block;
  width: 40px; /* 洞的宽度 */
  height: 40px; /* 洞的高度 */
  background-color: #fff; /* 洞的颜色 */
  position: absolute;
  top: 5px; /* 调整洞的内部圆形的垂直位置，使其居中 */
  left: 5px; /* 调整洞的内部圆形的水平位置，使其居中 */
  border-radius: 50%; /* 让内部圆形成为一个圆 */
}
</style>