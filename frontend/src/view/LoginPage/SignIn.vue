<template>
  <div class="login_container">
    <!--左侧-->
    <!--left-->
    <div class="left_container">
    </div>
    <!--右侧-->
    <!--right-->
    <div class="right_container">
      <!--标题-->
      <!--logo-->
      <div class="title" @click="goHome()">
        <img src="@/assets/images/certivide.png">
      </div>

      <!--登陆界面-->
      <!--1.login page-->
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

          <div class="forget_password">
            <a @click="goResetPass()">{{$t('login.forgetPassword')}}</a>
          </div>

          <!-- 按钮 -->
          <!-- button -->
          <el-form-item class="login_submit">
            <el-button type="primary" @click="login('loginForm')" round="true">{{$t('login.signIn')}}</el-button>
          </el-form-item>

        </el-form>
        <!--跳转到注册界面-->
        <div class="to_signUp">
          <a href="#" @click="goSignUp()">{{$t('login.jumpSignUp')}}</a>
        </div>
      </div>

      <!--重置密码界面-->
      <!--2.reset password page-->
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
            <el-button type="primary" @click="sendEmail('loginForm')" round="true">{{$t('login.sendEmail')}}</el-button>
          </el-form-item>
          <el-form-item>
            <el-button @click="goLogin('loginForm')" round="true">{{$t('login.Back')}}</el-button>
          </el-form-item>
        </el-form>
        <!--跳转到注册界面-->
        <div class="to_signUp">
          <a href="#" @click="goSignUp()">{{$t('login.jumpSignUp')}}</a>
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
import i18n from '@/lang'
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
      /*Login form data*/
      loginForm:
          {
            email: '',
            password: '',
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
        ]
      },
      /*Error message interface*/
      errorMsg: {
        mailErrorMsg: '',
        passErrorMsg: '',
        sendEmailErrMsg: ''
      },

      /*Control variable
      used to display the "Login Form" or "Reset Password Form" on this page*/
      reset_password: false,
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
    /*跳转事件*/
    /*jump event*/
    goHome() {
      this.$router.push('/home')
    },
    goSignUp() {
      this.$router.push('/signUp')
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
            if (valid) {
              /*console.log(this.loginForm.email);
              console.log(this.loginForm.password);*/
              /*开始提交*/
              /*submit
              * Call the submitLogin method under submitLogin.js*/
              submitLogin({
                email: this.loginForm.email,
                password: this.loginForm.password
              }).then(res => {
                /*response*/
                /*success*/
                if (res.code == 200) {
                  /*存储token */
                  /*save token as global variable*/
                  this.$store.commit('$_setToken', res.data);
                  const code = jwtDecode(res.data)
                  this.$store.commit('$_setEmail', code.email)
                  this.$store.commit('$_setId', code._id)

                  /*console.log(code.email)
                  console.log(code._id)*/
                  //返回上一页
                  /*go back to the last page*/
                  this.$router.go(-1);
                } else {
                  /*error*/
                  console.log(res.msg)
                  if (res.msg.indexOf("email") != '-1') { //如果后端返回的错误信息里有email，以下类推
                    this.errorMsg.mailErrorMsg = i18n.t('login.unverifiedEmail')
                  }
                  if (res.msg.indexOf("user") != '-1') {
                    this.errorMsg.mailErrorMsg = i18n.t('login.noSuchUser')
                  }
                  if (res.msg.indexOf("password") != '-1') {
                    this.errorMsg.passErrorMsg = i18n.t('login.incorrectPassword')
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
.login_container {
  width: 100%;
  height: 100%;
  background-color: #eeeeee;
}

.login_container > div {
  float: left;
}

.left_container {
  width: 0%;
  height: 100%;
  overflow: hidden;
}

.right_container {
  width: 100%;
  height: 100%;
  display: flex;
  justify-content: center;
  align-items: center;
  flex-direction: column;
}

.left_container > img {
  width: 100%;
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
  margin-bottom: 75px;
  margin-top: 60px;
}

.title > img {
  width: 300px;
}

.main_form {
  min-height: 400px;
}

.forget_password {
  color: gray;
  font-size: 13px;
  cursor: pointer;
  display: flex;
  justify-content: flex-end;
}

.login_submit {
  margin-top: 20px;
}

button {
  width: 300px;
}

.to_signUp {
  display: flex;
  justify-content: flex-end;
  font-size: 10px;
  text-decoration: none;
  margin-right: 15px;
}

.to_signUp > a {
  text-decoration: none;
  color: #0000d4;
}

.change_lang{
  position: absolute;
  bottom: 30px;
  div{
    float: left;
    color: gray;
    margin-left: 20px;
    cursor: pointer;
    font-size: 0.5em;
  }
}
</style>
  