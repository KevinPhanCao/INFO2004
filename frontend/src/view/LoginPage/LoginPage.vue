<template>
  <div class="login_container">
    <!--左侧-->
    <div class="left_container">
    </div>
    <!--右侧-->
    <div class="right_container">
      <!--标题-->
      <!--logo-->
      <div class="title" @click="goHome()">
        <img src="@/assets/images/certivide.png">
      </div>

      <div class="login_components">
        <!--登陆界面-->
        <SignIn v-show="current_page==='login'" :reset_password ="reset_password"></SignIn>
        <!--重置密码界面-->
        <!--注册界面-->
        <SignUp v-show="current_page==='signUp'"></SignUp>

        <!--跳转界面-->
        <!--跳转到注册界面-->
        <div class="jump_page to_signUp" v-show="current_page!='signUp'">
          <a href="#" @click="changePage('signUp')">{{$t('login.jumpSignUp')}}</a>
        </div>

        <div class="jump_page to_signIn" v-show="current_page==='signUp'">
          <a href="#" @click="changePage('login')">{{$t('login.jumpSignIn')}}</a>
        </div>
      </div>


      <!--切换语言-->
      <div class="change_lang">
        <div @click="changeLang('en')"> English </div>
        <div @click="changeLang('zh')"> 简体中文 </div>
      </div>
    </div>
  </div>
</template>

<script>
import i18n from "@/lang";

import SignIn from "@/view/LoginPage/SignIn";
import SignUp from "@/view/LoginPage/SignUp";

export default {
  data() {
    return {
      /*用于切换页面
      * login,forgetPassword,signUp */
      current_page: 'login',
      reset_password :false
    };
  },
  components: {
    SignIn,
    SignUp
  },
  /*methods involved*/
  methods: {
    changeLang(lang) {
      this.$store.commit('$_setLang', lang)
      i18n.locale = lang;
    },
    /*跳转事件*/
    /*jump event*/
    goHome() {
      this.$router.push('/home')
    },
    changePage(page){
      this.current_page=page
    }
  }
}
</script>

<style lang="scss" scoped>
.login_container {
  width: 100%;
  height: 100%;
  background-color: #eeeeee;
}

.left_container {
  width: 0%;
  height: 0%;
  overflow: hidden;
  img {
    width: 100%;
  }
}

.right_container {
  width: 100%;
  height: 100%;
  display: flex;
  justify-content: center;
  align-items: center;
  flex-direction: column;
}


.el-form-item {
  width: 300px;
  margin: auto;
  margin-bottom: 12px;
}

/*文字标题返回主页啦 */
.title {
  color: rgb(38, 38, 38);
  cursor: pointer;
  text-align: center;
  display: block;
  margin-bottom: 35px;
  margin-top: 60px;
  img{
    width: 300px;
  }
}

.jump_page{
  float: right;
  font-size: 11px;
  text-decoration: none;
  //margin-right: 15px;
  a {
    text-decoration: none;
    color: #0000d4;
  }
}

.change_lang{
  position: absolute;
  bottom: 15px;
  div{
    float: left;
    color: gray;
    margin-left: 20px;
    cursor: pointer;
    font-size: 0.5em;
  }
}
</style>