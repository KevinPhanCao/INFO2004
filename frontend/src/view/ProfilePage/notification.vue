<template>
<div class = "screen">
  <NavigationBar :show_full_func="show_full_func"></NavigationBar>

  <!--index bar-->
  <div class = "index-bar">
      <div class ="container">
        <div class="items">
          <router-link to="/home" class="link">
            <i class="el-icon-house"/>
          </router-link>

          <router-link to="/notification" class="link">
          <i class="el-icon-bell"/>
          </router-link>
        </div>
      </div>
  </div>

  <!--side bar -->
  <div class = "side-bar">
      <el-menu class="menu">
        <el-menu-item index="1" v-show="show_full_func">

          <router-link to="/profile">
            <i class="el-icon-edit"></i>
            <span> Edit Profile </span>
          </router-link>

        </el-menu-item>
        
        <el-menu-item index="2" v-show="show_full_func">
          <router-link to="/notification">
          <i class="el-icon-bell"></i>
          <span> Noticification </span>
          </router-link>
        </el-menu-item>

        <el-menu-item index="3" v-show="show_full_func" >
          <router-link to="/">
          <i class="el-icon-setting"></i>
          <span> Appearance </span>
          </router-link>
        </el-menu-item>

        <el-menu-item index="4" v-show="show_full_func">
          <router-link to="/chat">
          <i class="el-icon-question"></i>
          <span>  Help </span>
          </router-link>
        </el-menu-item>
      </el-menu>
  </div>

<!--Main -->
<div class="main">
<div class="main-container">
  <div class="content">Notification</div>
  <div class="messages">Messages</div>

</div>
</div>
</div>
</template>
<script>
import NavigationBar from '@/componenets/NavigationBar.vue'

export default {
  props: {
  show_full_func: Boolean,
  },

  data() {
    return {
    show_extra_func: null,

    }
  },
</script>


<style lang="scss" scoped>  

.screen{
  display: flex;
  width: 100%;
  height: 100%;
}

.index-bar{
  display: flex;
  width: 10%;
  height: 100%;
  background-color: #ffc297;
  border: 2px solid #fe7107;
  overflow: hidden;
}

.container{
    width: 100%;
    height: 100%;
}

.container .items{
  font-size: 30px;
  display: grid;
  gap: 10px;
  padding-top: 100px;
  allign-items: center;
  justify-content: center;

}
.container .items .link{
  color: #fe8025;
}

//sidebar

.side-bar{
  display: flex;
  width: 15%;
  background-color: white;
  border: 1px solid #7f7f7f;
  overflow: hidden;
}

.side-bar .menu{
  width: 100%;
  height: 100%;
  padding-top: 100px;
  color: white;
}

//Main

.main{
  display: flex;
  width: 100%;
  height: 100%;
  padding: 0;
}

.main-container{
  width: 95%;
  height: 95%;
  margin: auto;
  background-color: white;
  border: 1px solid white;
  border-radius: 10px;
  box-shadow: 3px 4px 5px 6px #d1eafb;
}

.content{
  width: 50px;
  height: 50px;
  margin-top: 30px;
  margin-left: 40px;
  font-size: 35px;
}

.messages{

  width: 30px;
  height: 40px;
  margin-top: 40px;
  margin-left: 50px;
  font-size: 20px;  

}

</style>