<template>
  <div class="share">

    <div class="eventCard" ref="event">
      <div class="button">
        <i class="el-icon-circle-close" @click="hideShare"></i>
        <i class="el-icon-download" @click="downloadImg"></i>
      </div>
      <div >
        <div class="card_container">
          <!--TODO-->
          <img src="@/assets/images/event1.png" class="image">
        </div>
        <div class="content" >
          <div class="content_info left" >
            <!--标题-->
            <div class="TrendingEvents_item_txt TrendingEvents_item_txt_title">{{ eventDetail._name }}</div>

            <!--日期-->
            <div class="TrendingEvents_item_txt TrendingEvents_item_txt_date">
              <i class="el-icon-date"></i> &nbsp;{{ eventDetail.startTime | formatDateShowTime}}至{{ eventDetail.endTime | formatDateShowTime}}
            </div>
            <!--地点-->
            <div class="TrendingEvents_item_txt TrendingEvents_item_txt_info">
              <i class="el-icon-map-location"></i> &nbsp;<b>{{ eventDetail._location }}
            </b>
            </div>
          </div>
          <div class="content_QRcode left" ref="qrCodeUrl">
          </div>
        </div>
      </div>
    </div>
  </div>
</template>

<script>
import QRCode from 'qrcodejs2';
import {ToImage} from '@/utils/domToImg'

import {formatDateShowTime} from "@/utils/formantDate";

export default {
  mounted() {
    //console.log(this.centerDialogVisible)
    console.log(this.eventDetail)
  },
  props:{
    eventDetail:Object
  },
  data(){
    return{
      centerDialogVisible: false
    }
  },
  methods:{
    hideShare(){
      this.$emit('ToHideShare',true)
    },
    downloadImg(){
      ToImage(this.$refs.event)
    },
    createQRCode(){
      var qrcode = new QRCode(this.$refs.qrCodeUrl, {
        text: this.eventDetail._name, // 需要转换为二维码的内容
        width: 90,
        height: 90,
        colorDark: '#000000',
        colorLight: '#ffffff',
        correctLevel: QRCode.CorrectLevel.H
      })
    }
  },watch: {
    'eventDetail._name'(newValue, oldValue){
      this.createQRCode()
    }
  },
  filters:{
    formatDateShowTime
  }
}
</script>

<style scoped>
.share{
  height: 100%;
  width:100%;
  background-color: rgba(95, 95, 95, 0.2);
  display: flex;
  justify-content: center;
  align-items: center;
  flex-direction: column;
  position: fixed;
  top: 0;
  left: 0;
  z-index: 999;
}
.left{
  float: left;
}

.eventCard{
  width: 320px;
  background-color: white;
  border-radius: 4px;
  border: 1px solid #ebeef5;
  background-color: #fff;
  color: #303133;
  transition: .3s;
  position: relative;
}

.button{
  position: absolute;
  z-index: 999;
  top: -5px;
  right: -40px;
  font-size: 1.5em;
  width: 1.5em;
}
.button>i{
  cursor: pointer;
  padding-bottom: 5px;
}
.card_container{
  width: 100%;
  height: 300px;
  overflow: hidden;
}
.card_container>img{
  display: block;
  height: 100%;
}
.content{
  width: 100%;

}
.content_info{
  width: 62%;
  padding: 14px;
  padding-right: 0;
}
.content_QRcode{
  width: 31%;
  height: 20px;
  margin-top: 15px;
}
.TrendingEvents_item_txt{
  width: 90%;
  margin-top: 3px;
  font-size: 0.8em;
  color: #575757;
  cursor: pointer;
}
.TrendingEvents_item_txt_title{
  color: #ec467a;
  font-weight: bold;
  margin-top: 5px;
  font-size: 1em;
  cursor: pointer;
}

.TrendingEvents_item_txt_date{
  margin-top: 10px;
  cursor: pointer;
}
.TrendingEvents_item_txt_info{
  font-weight: bold;
  margin-top: 2px;
  cursor: pointer;
}
</style>