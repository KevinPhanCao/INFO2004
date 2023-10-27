<template>
  <div class="login_component">
    <!--登陆界面-->
    <div class="main_form" v-show="!reset_password">
      <h3>{{$t('login.signIn')}}</h3>
      <el-form :model="loginForm" ref="loginFormRef" :rules="loginForm_rules">
        <!-- 邮箱 -->
        <!-- mail -->
        <el-form-item :label="$t('login.email')" prop="email" :error="errorMsg.mailErrorMsg">
          <el-input :placeholder="$t('login.emailInfo')" type="text" v-model="loginForm.email"
                    autocomplete="off"></el-input>
        </el-form-item>

        <!-- 密码 -->
        <!-- password -->
        <el-form-item :label="$t('login.password')" prop="password" :error="errorMsg.passErrorMsg">
          <el-input :placeholder="$t('login.passwordInfo')" v-model="loginForm.password"
                    show-password></el-input>
        </el-form-item>

        <!-- 验证码 -->
        <!-- captcha -->
          <el-form-item :label="$t('login.captcha')" prop="captcha" :error="errorMsg.captchaErrorMsg" class="captcha_input left">
            <el-input v-model="loginForm.captcha"></el-input>
          </el-form-item>
          <div label=" " class="captcha_img left">
            <img :src="captcha_URL" @click="refresh_captcha()">
          </div>
        <div class="clear"></div>

        <!-- 按钮 -->
        <!-- button -->
        <el-form-item class="login_submit">
          <el-button type="primary" @click="login('loginForm')" round>{{$t('login.signIn')}}</el-button>
        </el-form-item>

        <div class="forget_password">
          <a @click="goResetPass()">{{$t('login.forgetPassword')}}</a>
        </div>
      </el-form>

    </div>
    <!--重置密码界面-->
    <div class="main_form" v-show="reset_password">
      <h3>{{$t('login.ForgetPassword')}}</h3>
      <!-- 重置密码表单 -->
      <!-- form -->
      <el-form :model="sendEmailForm" ref="sendEmailFormRef" :rules="loginForm_rules">
        <!-- 邮箱 -->
        <!-- mail -->
        <el-form-item :label="$t('login.email')" prop="email" :error="errorMsg.sendEmailErrMsg">
          <el-input :placeholder="$t('login.emailInfo')" type="text"
                    v-model="sendEmailForm.email" autocomplete="off"></el-input>
        </el-form-item>

        <!-- 按钮 -->
        <el-form-item class="login_submit">
          <el-button type="primary" @click="sendEmail('loginForm')" round>{{$t('login.sendEmail')}}</el-button>
        </el-form-item>
        <el-form-item>
          <el-button @click="goLogin('loginForm')" round>{{$t('login.Back')}}</el-button>
        </el-form-item>
      </el-form>

    </div>
  </div>
</template>

<script>
import i18n from '@/lang'
import Cookies from 'js-cookie';

import jwtDecode from 'jwt-decode'

import {isEmail} from '@/utils/validator'
import {encrypt} from '@/utils/hashEncryption'
/*异步操作的内容*/
/*asynchronous operations
Interface for interacting with the backend*/
import {submitLogin} from '@/api/account'
import {verifyEmail} from '@/api/account'

/*bind data*/
export default {
  /*All data on this page*/
  props: {
    /*是否重新访问了该页面*/
    reset_password : Boolean,
  },
  data() {
    /*Implementation of verification rules and error messages */
    let validateEmail = (rule, value, callback) => {
      if (!isEmail(value)) {
        callback(new Error(i18n.t('login.invalidEmail')))
      } else {
        callback()
      }
    }
    /*data*/
    return {
      captcha_URL:'http://localhost:8080/login/captcha',
      /*Login form data*/
      loginForm:
          {
            email: '',
            password: '',
            captcha:''
          },
      /*Reset password form data*/
      sendEmailForm: {
        email: ''
      },

      // 表单验证规则对象
      /*form validation rules*/
      loginForm_rules: {
        email: [
          {
            required: true, message: i18n.t('login.requireEmail'), trigger: 'blur'
          }, {
            validator: validateEmail, trigger: 'blur'
          }
        ],
        password: [
          {
            required: true, message: i18n.t('login.requirePassword'), trigger: 'blur'
          }
        ],
        captcha: [
          {
            required: true, message: i18n.t('login.requireCaptcha'), trigger: 'blur'
          }
        ],
      },
      /*Error message interface*/
      errorMsg: {
        mailErrorMsg: '',
        passErrorMsg: '',
        sendEmailErrMsg: '',
        captchaErrorMsg:''
      },

      /*Control variable
      used to display the "Login Form" or "Reset Password Form" on this page*/
      //reset_password: false,
    };
  },
  /*methods involved*/
  methods: {
    changeLang(lang){
      this.$store.commit('$_setLang', lang)
      i18n.locale=lang;
    },
    /*重置表单事件*/
    /*Reset form*/
    resetForm(formName) {
      this.$refs[formName].resetFields()
    },
    refresh_captcha(){
      this.captcha_URL='http://localhost:8080/login/captcha?random='+Math.random() * 10;
    },
    /*跳转事件*/
    /*jump event*/
    goHome() {
      this.$router.push('/home')
    },
    goResetPass() {
      this.reset_password = true
      this.resetForm('loginFormRef')
    },
    goLogin() {
      this.reset_password = false
      this.resetForm('sendEmailFormRef')
    },

    /*登录验证
     *这里不止是对rules进行校验，后端校验的内容也会出现在这里 */
      /*Submit form event (interaction with backend)*/
      login(formName) {
        this.$refs.loginFormRef.validate((valid) => {
            //let password = encrypt(this.loginForm.password)
            this.errorMsg.passErrorMsg = ''
            this.errorMsg.mailErrorMsg = ''
            this.errorMsg.captchaErrorMsg=''
            if (valid) {
              /*console.log(this.loginForm.email);
              console.log(this.loginForm.password);*/
              /*开始提交*/
              /*submit
              * Call the submitLogin method under submitLogin.js*/
              submitLogin({
                username: this.loginForm.email,
                password: this.loginForm.password,
                captcha:this.loginForm.captcha,
              }).then(res => {
                /*response*/
                /*success*/
                if (res.code == 0) {
                  /*存储token */
                  /*save token as global variable*/
                  console.log(res.data)
                  //id

                  //this.$store.commit('$_setLoginState', true);
                  Cookies.set("userToken", 123456, { expires: 0.5 });
                  this.$store.commit('$_setId', res.data.id);
                  //email
                  this.$store.commit('$_setEmail', res.data.username)
                  //name
                  this.$store.commit('$_setFirstName', res.data.firstName)
                  this.$store.commit('$_setLastName', res.data.lastName)

                  //avatar
                  //this.$store.commit('$_setAvatarUrl', res.data.avatar)

                  //跳转
                  let redirectRoute=this.$store.getters.getRedirectRoute;
                  if (redirectRoute!='') {
                    // 存在重定向路由，导航到该路由
                    this.$router.push(redirectRoute);
                  } else {
                    // 否则导航到默认的登录后页面
                    this.$router.push('/home')
                  }

                } else {
                  /*error*/
                  console.log(res.message)
                  if (res.message.indexOf("email") != '-1') { //如果后端返回的错误信息里有email，以下类推
                    this.errorMsg.mailErrorMsg = i18n.t('login.unverifiedEmail')
                  }
                  if (res.message.indexOf("user") != '-1') {
                    this.errorMsg.mailErrorMsg = i18n.t('login.noSuchUser')
                  }
                  if (res.message.indexOf("password") != '-1') {
                    this.errorMsg.passErrorMsg = i18n.t('login.incorrectPassword')
                  }if(res.message.indexOf("captcha")!='-1'){
                    this.errorMsg.captchaErrorMsg=i18n.t('login.incorrectCaptcha')
                  }
                }
              })
            } else {
              console.log('error submit!!');
              return false;
            }
          }
      );
    },
    /*重置密码验证邮箱 */
    /*reset password*/
    sendEmail() {
      //获取这个表单上的内容
      this.$refs.sendEmailFormRef.validate((valid) => {
            if (valid) {
              /*console.log(this.sendEmailForm.email);*/
              /*开始提交*/
              verifyEmail({
                email: this.sendEmailForm.email,
              }).then(res => {
                if (res.code == 200) {
                  console.log(res)
                  this.$router.push({
                    path: '/verify',
                    query: {
                      states: 0,
                      email: this.sendEmailForm.email
                    }
                  })
                } else {
                  console.log(res)
                  if (res.code == '500') {
                    if (res.msg.indexOf("email") != '-1') {
                      this.errorMsg.sendEmailErrMsg = i18n.t('login.unverifiedEmail')
                    }
                    if (res.msg.indexOf("user") != '-1') {
                      this.errorMsg.sendEmailErrMsg = i18n.t('login.noSuchUser')
                    }
                  } else {
                    this.$router.push({
                      path: '/verify',
                      query: {
                        states: 2
                      }
                    })
                  }

                }
              })
            } else {
              console.log('error submit!!');
              return false;
            }
          }
      );
    }
  }
}
</script>

<style lang="scss" scoped>
.left{
  float: left;
}

.clear{
  clear: both;
}

.main_form {
  //min-height: 300px;
}

.el-form-item {
  width: 300px;
  margin: auto;
  margin-bottom: 10px;
}
/deep/ .el-form--label-top .el-form-item__label {
  padding-bottom: 0px;
}

.captcha_input{
  width: 160px;
}
.captcha_img{
  width: 118px;
  margin-left: 20px;
  margin-top: 45px;
  img{width: 100%}
  cursor: pointer;
}
.forget_password {
  color: gray;
  font-size: 11px;
  cursor: pointer;
  display: flex;
  justify-content: flex-end;
  margin-bottom: 5px;
}

.login_submit {
  margin-top: 15px;
}

button {
  width: 300px;
}

</style>
  