<template>
  <div class = "screen">
    <div class="header">
      <NavigationBar :show_full_func="show_full_func"></NavigationBar>
    </div>
      <!--side bar -->
    <div class = "side-bar">
      <el-menu class="menu">
        <el-menu-item index="1">

          <router-link to="/profile">
            <i class="el-icon-edit"></i>
            <span> Profile</span>
          </router-link>

        </el-menu-item>

        <el-menu-item index="2" >
          <router-link to="/notification">
            <i class="el-icon-bell"></i>
            <span> Notification </span>
          </router-link>
        </el-menu-item>

        <el-menu-item index="3" >
          <router-link to="/activity">
            <i class="el-icon-setting"></i>
            <span> Activity </span>
          </router-link>
        </el-menu-item>

        <el-menu-item index="4" >
          <router-link to="/onlineChat">
            <i class="el-icon-message"></i>
            <span>  chat-room </span>
          </router-link>
        </el-menu-item>
      </el-menu>
    </div>
    <!--Main -->
    <div class="main">
      <div class="main-container">
        <div class="content">Activity</div>
      </div>
    </div>
  </div>
</template>
<script>
import NavigationBar from '@/components/NavigationBar.vue'

export default {
  data() {
    return {
      show_extra_func: true,
    }
  },
  components: {
    NavigationBar
  },
}
</script>


<style lang="scss" scoped>

.screen{
  height: 100%;
  width: 100%;
}
.header{
  height: 9%;
  width: 100%;
}
.container{
  display: flex;
  height: 100%;
  width: 100%;

}
//sidebar
.side-bar{
  height: 100%;
  width: 13%;
  overflow: hidden;
}

.side-bar .menu{
  width: 100%;
  height: 100%;
  padding-top: 100px;
}

//Main


</style>