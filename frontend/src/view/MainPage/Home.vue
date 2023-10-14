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
       <img src="@/assets/images/certivide-white.png">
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
  background-image: url('~@/assets/images/banner.jpg');
  background-repeat:no-repeat;
  background-size:100% auto;
  background-position: 100% 50%;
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
  margin: 0px;
  width: 40%;
  float: left;
}
.el-form-item {
  width: 100%;
  display: inline-block;
  margin-right: 10px;
}


</style>
