<template>
  <div class = "screen">
    <div class="header">
      <!--导航栏-->
      <NavigationBar :show_full_func="show_full_func"></NavigationBar>
    </div>
    <!--index bar-->
    <div class ="container">
      <div class = "index-bar">
        <div class="items">
          <router-link to="/home" class="link">
            <i class="el-icon-house"/>
          </router-link>

          <router-link to="/notification" class="link">
            <i class="el-icon-bell"/>
          </router-link>
        </div>

      </div>

      <!--side bar -->
      <div class = "side-bar">
        <el-menu class="menu">
          <el-menu-item index="1">

            <router-link to="/profile">
              <i class="el-icon-edit"></i>
              <span> Profile </span>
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
          <div class="content">Notification</div>
          <div class="messages">Messages</div>

        </div>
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
.index-bar{
  width: 9%;
  background-color: #ffc297;
  border: 1px solid #fe7107;
  max-height: 100%;

}

.container .items{
  font-size: 30px;
  display: grid;
  gap: 10px;
  padding-top: 100px;
  justify-content: center;
}
.container .items .link{
  color: #fe8025;
}

//sidebar

.side-bar{
  height: 100%;
  width: 13%;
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
  width: 100%;
  height: 100%;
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

  justify-content: center;
  align-items: center;
  width: 90%;
  height: 70%;
  margin-top: 40px;
  margin-left: 50px;
  font-size: 20px;
  border: 1px solid #7f7f7f;


}

</style>