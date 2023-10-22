<template>
<div class="home">
  <!--header-->
  <div class="header">
    <NavigationBar :show_full_func="show_full_func"></NavigationBar>
    <div class="header_img"></div>
    <div class="title">
      <!--主标题-->
      <div class="main_title">
       <img src="@/assets/images/certivide.png" alt="web logo">
      </div >
      <!--副标题-->
      <div class="sub_title">Navigate the Campus, Explore Endless Event Delights, All in Your Hands!</div>
    </div>

    <div class="main>
        <div class="form>
        <el-radio-group v-model="labelPosition" size="small">
    <el-radio-button label="left">Left</el-radio-button>
    <el-radio-button label="right">Right</el-radio-button>
    <el-radio-button label="top">Top</el-radio-button>
    </el-radio-group>
        </div>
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
  components: {
    NavigationBar
  },
  methods: {
  }
}
</script>

<style lang="scss" scoped>
.home{
  background-color: white;
  height: 100%;
  background-image: url('~@/assets/images/HomePage/banner.jpg');
  background-repeat:no-repeat;
  background-size:100% auto;
  background-position: 100% 30%;
}
/*-----------header-----------*/
.header{
  height: 100%;
  width: 100%;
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

.main{
    width: auto;
    height: 70%;
    display: fixed;
    background-color: white;
}

.form{

}

</style>
