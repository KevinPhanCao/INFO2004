<template>
  <div class="findEvents">
    <div class="header">
      <!--导航栏-->
      <NavigationBar :show_full_func="show_full_func"></NavigationBar>
    </div>
    <div class="body">
      <div>
        <!--信息界面-->
        <div>
          <!--头像信息-->
          <div class="left">
            <div>
              <el-avatar size="large" :src="user_info.avatarUrl"></el-avatar>
            </div>
            <div>
              <span>被关注量:</span>
              <span>123</span>
              <el-button type="primary">关注</el-button>
            </div>
          </div>
          <!--个人的信息-->
          <div class="left">
            <div v-show="individual"><span> First Name</span><span> Last Name</span></div>
            <div><span> First Name</span><span> Last Name</span></div>
          </div>

        </div>
        <!--发布的活动-->
        <div >

        </div>
      </div>
    </div>
  </div>
</template>

<script>
import NavigationBar from '@/components/NavigationBar.vue'

export default {
  mounted() {
  },
  components: {
    NavigationBar
  },
  data(){
    return {
      /*展示导航栏的内容*/
      show_full_func: true,
      user_info:{
        firstName:"firstName",
        lastName:"lastName",
        avatarUrl:"https://cube.elemecdn.com/3/7c/3ea6beec64369c2642b92c6726f1epng.png",
        sexual:'', //0女1男
        org_name:'',
        org_address:'',
        org_phone:''
      },
      individual:true,
    }
  },
  methods: {

  }
}
</script>

<style lang="scss" scoped>
.body{
  width: 100%;
  display: flex;
  justify-content: center;
  align-items: center;
  flex-direction: column;
  margin-top: 50px;
}

.left{
  float: left;
}

.form_container{
  width: 70%;
}
</style>