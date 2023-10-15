<template>
<div class="home">
  <!--header-->
  <div class="header">
    <!--导航栏-->
    <NavigationBarLight></NavigationBarLight>
    <!--背景图-->
    <div class="header_img"></div>
    <!--标题区域-->
    <div class="title">
      <!--主标题-->
      <div class="main_title">
       <img src="@/assets/images/certivide-white.png" alt="web logo">
      </div >
      <!--副标题-->
      <div class="sub_title">Navigate the Campus, Explore Endless Event Delights, All in Your Hands!</div>
    </div>
    <!--搜索框区域-->
    <div class="search_bar">
      <el-form ref="form" :model="searchForm" label-width="0px">
        <el-form-item>
          <el-input v-model="searchForm.event" placeholder="Enter your interests, activity category, location... and press Enter to search."></el-input>
        </el-form-item>
        <!--搜索按钮-->
        <!--el-button icon="el-icon-search" circle class="search_button" @click="searchByTitle('form')">
        </el-button-->
      </el-form>
    </div>
  </div>

  <!--header-->
  <div class="footer">

    <!--信息-->
    <div class="footer_list">
      <ul class="footer_logo">
          <!--logo-->
        <li>
          <img src="@/assets/images/certivide-white.png" alt="web logo">
        </li>
      </ul>
        <ul>
          <li class="footer_list_title">Help Center</li>
          <li><a href="#">Event Guidelines</a></li>
          <li><a href="#">Review Standards</a></li>
        </ul>
        <ul>
          <li class="footer_list_title">About Us</li>
          <li><a href="#">Company Introduction</a></li>
          <li><a href="#">Privacy Policy</a></li>

        </ul>
        <ul>
          <li class="footer_list_title">Contact Us</li>
          <li><a href="#">Feedback Page</a></li>
          <li><a href="#">Business Cooperation</a></li>
        </ul>
      </div>
  </div>
</div>
</template>

<script>
import NavigationBarLight from '@/components/NavigationBarLight.vue'
export default {
  data() {
    return {
      searchForm: {
        event: '',
      },
    }
  },
  components: {
    NavigationBarLight
  },
  methods: {
  }
}
</script>

<style lang="scss" scoped>
.home{
  background-color: white;
    height: 100%;
}
.header{
  height: 100%;
  width: 100%;
  background-image: url('~@/assets/images/HomePage/banner.jpg');
  background-repeat:no-repeat;
  background-size:100% auto;
  background-position: 100% 50%;
}

.footer{
  width: 100%;
  height: 40%;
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
.title{
  display: flex;
  justify-content: center;
  align-items: center;
  flex-direction: column;

  .main_title{
    margin-top: 8%;
    width: 30%;
    overflow: hidden;
    img{
      width: auto;
      height: auto;
      max-width: 100%;
      max-height: 100%;
    }
  }
  .sub_title{
    color: white;
    font-size: 1.2em;
    margin-top: 1em;
    //font-weight: bold;
    // -webkit-text-stroke:0.5px #000000;
  }
}


/*搜索框 */
.search_bar{
  margin-top: 9%;
  display: flex;
  justify-content: center;
  align-items: center;
  flex-direction: column;
}
.el-form {
  margin: 0;
  width: 40%;
  float: left;
}
.el-form-item {
  width: 100%;
  display: inline-block;
  margin-right: 10px;
}


</style>
