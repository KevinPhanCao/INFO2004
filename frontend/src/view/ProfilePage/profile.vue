<template>
<div class = "screen">
  <!--index bar-->
  <NavigationBar :show_full_func="show_full_func"></NavigationBar>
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

        <el-menu-item index="3" v-show="show_full_func">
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
  <div class="content">
    <div class="edit">
    Edit Profile
    </div>

    <!--form info-->
    <div class="profile-field">
        <el-row class="form">
        <el-col :span="6">
        <el-form ref="form" >
        <el-form-item>First Name
        <el-input type="text"></el-input>
        </el-form-item>
        </el-form>
        </el-col>
        <el-col :span="6">
        <el-form ref="form" >
        <el-form-item>Last Name
        <el-input type="text"></el-input>
        </el-form-item>
        </el-form>
        </el-col>
        </el-row>
        <el-row class="form">
          <el-col :span="12"> 
          <el-form ref="form">
            <el-form-item >Email
            <el-input type="text"></el-input>
            </el-form-item>
            </el-form>
            </el-col>
        </el-row>
        <el-row class="form">
          <el-col :span="12"> 
          <el-form ref="form">
            <el-form-item >Address
            <el-input type="text"></el-input>
            </el-form-item>
            </el-form>
            </el-col>
        </el-row>
        <el-row class="form">
          <el-col :span="12"> 
          <el-form ref="form">
            <el-form-item >Contact Number
            <el-input type="number"></el-input>
            </el-form-item>
            </el-form>
            </el-col>
        </el-row>
        <el-row class="form">
          <el-col :span="12"> 
          <el-form ref="form">
            <el-form-item >Password
            <el-input type="password"></el-input>
            </el-form-item>
            </el-form>
            </el-col>
        </el-row>

        
      <div class=buttons>
        <el-button class="cancel-button">Cancel</el-button>
        <el-button class="save-button" type="primary" @click="onSubmit">Save</el-button>
      </div>

    </div>
  </div>

  <div class="avatar">
    <router-link to="/">
      <el-avatar><img src="@/assets/logo.png"></img></el-avatar>
    </router-link>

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
}

.avatar{
  width: 400px;
  height: 200px;
  position: absolute;
  z-index: 2;
  margin-left: 50%;
  margin-top: 65px;
}

.content{
  position: fixed;
  width: 100%;
  height: 100%;
  z-index: 1;
}

.content .edit{
  display: block;
  font-size: 25px;
  padding-top: 65px;
  justify-content: center;
  font-weight: bold;
  margin-left: 12%;
  width: 20%;
}




.content .profile-field{
  margin-left:20px;
  padding: 30px;
  font-size: 30px;
  width: 100%;
  height: 100%;
  font-weight: bold;
  
}

.form{
margin-left: 10%;
}

.content .profile-field .buttons{
  width: 100px;
  display: flex;
  gap: 400px;
  margin-left: 15%;

}

.content .profile-field .buttons .save-button{
  display: flex;
  background-color: #fe7107;
  width: 100%;
}

.content .profile-field .buttons .cancel-button{
  display: flex;
  background-color: #fff;
  color:#fe7107;
  border-color:#fe7107;
}

</style>