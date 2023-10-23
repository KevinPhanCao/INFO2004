<template>
<div class="announcement">
  <!--header-->
  <div class="header">
    <!--导航栏-->
    <NavigationBar :show_full_func="show_full_func"></NavigationBar>
  </div>
  <!--body-->
  <div class="body">
    <div class="body_container">
      <div class="menu left">
        <p> {{$t('home.announcement')}}</p>
        <el-menu
            :default-active="active_page"
            class="el-menu-vertical-demo">
          <el-submenu index="1">
            <template slot="title">
              <span>{{$t('home.helpCenter')}}</span>
            </template>
              <el-menu-item index="User Guide">{{$t('home.newUserGuide')}}</el-menu-item>
              <el-menu-item index="Event Guide">{{$t('home.eventGuidelines')}}</el-menu-item>
              <el-menu-item index="Review Standards">{{$t('home.reviewStandards')}}</el-menu-item>
          </el-submenu>
          <el-submenu index="2">
            <template slot="title">
              <span>{{$t('home.aboutUs')}}</span>
            </template>
              <el-menu-item index="Company Introduction">{{$t('home.companyIntroduction')}}</el-menu-item>
              <el-menu-item index="Privacy Policy">{{$t('home.privacyPolicy')}}</el-menu-item>
          </el-submenu>
        </el-menu>

      </div>
      <div class="context left"></div>
    </div>
  </div>
</div>
</template>

<script>
import NavigationBar from '@/components/NavigationBar.vue'
export default {
  mounted() {
    window.scrollBy(0, 0 )
    //set page
    console.log(this.$route.params.active_page)
    this.active_page=this.$route.params.active_page;
  },
  data() {
    return {
      /*展示导航栏的内容*/
      show_full_func: true, //是否显示导航栏
      active_page: '',
    }
  },
  components: {
    NavigationBar
  },
  methods: {
  }
}
</script>

<style lang="scss" scoped>
.announcement{
  height: 100%;
  width: 100%;
}
.left{
  float: left;
}
/*-----------body-----------*/
.body{
  min-height: 100%;
  height: 100%;
  width: 100%;
  margin-bottom: 30px;
  //background-color: #0000d4;
  overflow:hidden
}

.body_container{
  height: 90%;
  width: 95%;
  margin-left: 2.5%;
  margin-top: 2%;
  //background-color: #e74c3c;
}

.menu{
  padding-top: 10px;
  margin-left: 20px;
  height: 100%;
  width: 20%;
  //background-color: white;
}


.context{
  height: 100%;
  width: 75%;
  margin-left: 2%;
  //background-color: yellow;
}
  /*-----------footer-----------*/
.footer{
  width: 100%;
  height: 35%;
  background-image: url('~@/assets/images/HomePage/footer.jpg');
  background-repeat:no-repeat;
  background-size:100% auto;
}

.footer_list{
  padding-top: 8%;
  display: flex;
  justify-content: center;
  align-items: center;
  flex-direction: row;
  ul{
    float: left;
    //padding-right: 10px;
    .footer_list_title{
      margin-bottom: 10px;
      padding-bottom: 10px;
      border-bottom:thin solid white;
      font-size: 1.1em;
    }
    li{
      color: white;
      font-weight: bolder;
      list-style-type:none;
      a{
        font-weight: normal;
        color: white;
        text-decoration:none;
        line-height: 1.2em;
        font-size: 0.8em;
      }
    }
  }
}

.footer_logo{
  width: 10%;
  overflow: hidden;
  img{
    width: auto;
    height: auto;
    max-width: 100%;
    max-height: 100%;
  }
  margin-right: 25px;
}

</style>
