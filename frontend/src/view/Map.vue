<template>
  <div>
    <!--这里可以显示地图或者其他内容-->

    <button @click="fetchMapData">Show Map</button>
    <button @click="sendMapData">Upload Map</button>
  </div>
</template>

<script setup>
import { ref } from 'vue'
import { showMap, uploadMap } from '@/api/googleMap'
export default {
  mounted(){
    showMap({
      // latitude: this.latitude,
      // longitude: this.longitude,
      // location: this.location
    }).then(res =>{
      if (res.code == 0){
        this.latitude = res.data.latitude;
        this.longitude = res.data.latitude;
        this.location = res.data.location;
      }else{
        console.log("Map Not Found.")
      }
        }

    )
  },
  data(){
    return{latitude :'', longitude: '', location: ''}
  },
  methods: {
    fetchMapData() {
      showMap().then(res => {
        if (res.code === 0) {
          this.latitude = res.data.latitude;
          this.longitude = res.data.longitude;
          this.location = res.data.location;
        } else {
          console.log("Map Not Found.")
        }
      })
    },
    sendMapData() {
      uploadMap({
        latitude: this.latitude,
        longitude: this.longitude,
        location: this.location
      }).then(res => {
        if (res.code === 0) {
          console.log("Map Uploaded Successfully.")
        } else {
          console.log("Failed to Upload Map.")
        }
      })
    }
  }
}

</script>

<style scoped lang="scss">
/* 你的样式 */
</style>
