<template>
  <div class="login_container">
    <div class="login_box">
      <!--标题-->
      <div class="title" @click="goHome()">
        <img src="@/assets/images/certivide.png">
      </div>
      <div>
        <h3>{{$t('login.signUp')}}</h3>
        <!-- 登录表单 -->
        <el-form :model="loginForm" ref="loginFormRef" :rules="loginForm_rules" label-position="top">
          <!-- 邮箱 -->
          <el-form-item :label="$t('login.email')" prop="email">
            <el-input :placeholder="$t('login.emailInfo')" type="text" v-model="loginForm.email"
                      autocomplete="off"></el-input>
          </el-form-item>
          <!--姓名-->
          <!-- 名 -->
          <el-form-item :label="$t('login.name')" prop="firstName" class="name_form">
            <el-input  :placeholder="$t('login.firstName')" type="text"
                      v-model="loginForm.firstName" autocomplete="off"></el-input>
          </el-form-item>
          <!-- 姓 -->
          <el-form-item label=" " prop="lastName" class="name_form last_name">
            <el-input :placeholder="$t('login.lastName')" type="text" v-model="loginForm.lastName"
                      autocomplete="off"></el-input>
          </el-form-item>

          <!-- 密码 -->
          <el-form-item :label="$t('login.password')" prop="password">
            <el-input :placeholder="$t('login.passwordInfo')"  v-model="loginForm.password"
                      show-password></el-input>
          </el-form-item>
          <!-- 重复一遍密码-->
          <el-form-item :label="$t('login.confirmPassword')" prop="checkPass">
            <el-input :placeholder="$t('login.confirmPasswordInfo')" v-model="loginForm.checkPass"
                      show-password></el-input>
          </el-form-item>

          <!-- 按钮 -->
          <el-form-item class="login_submit">
            <el-button type="primary" @click="login('loginForm')" round="true">{{$t('login.signUp')}}</el-button>
          </el-form-item>
          <!--跳转到注册界面-->
          <div class="to_signIn">
            <a href="#" @click="goSignIn()">{{$t('login.jumpSignIn')}}</a>
          </div>
        </el-form>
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

import {checkLength} from '@/utils/validator'
import {isEmail} from '@/utils/validator'
import {checkPass1} from '@/utils/validator'
import {checkPass2} from '@/utils/validator'
import {encrypt} from '@/utils/hashEncryption'

/*异步操作的内容*/
import {submitSignUp} from '@/api/account'

export default {
  data() {
    /*验证 */
    let validateEmail = (rule, value, callback) => {
      if (!isEmail(value)) {
        callback(new Error(i18n.t('login.invalidEmail')))
      } else {
        callback()
      }
    };
    let validatePass1 = (rule, value, callback) => {
      if (!checkLength(8, value)) {
        callback(new Error(i18n.t('login.invalidPasswordLength')))
      }
      ;
      let check_result = checkPass1(value)
      if (check_result == 'miss_number') {
        callback(new Error(i18n.t('login.passwordLackNumber')))
      } else if (check_result == 'miss_alphabet') {
        callback(new Error(i18n.t('login.passwordLackLetter')))
      } else {
        callback()
      }
    };
    let validatePass2 = (rule, value, callback) => {
      if (!checkPass2(this.loginForm.password, value)) {
        callback(new Error(i18n.t('login.passwordNotMatch')))
      } else {
        callback()
      }
    };
    return {
      // 登录表单的数据绑定
      loginForm:
          {
            email: '',
            firstName: '',
            lastName: '',
            password: '',
            checkPass: ''
          },
      // 表单验证规则对象
      loginForm_rules: {
        email: [
          {
            required: true, message: i18n.t('login.requireEmail'), trigger: 'blur'
          }, {
            validator: validateEmail, trigger: 'blur'
          }
        ],
        firstName: [
          {
            required: true, message:i18n.t('login.requireFirstName'), trigger: 'blur'
          }
        ],
        password: [
          {
            required: true, message: i18n.t('login.requirePassword'), trigger: 'blur'
          }, {
            validator: validatePass1, trigger: 'blur'
          }
        ], checkPass: [
          {
            required: true, message: i18n.t('login.requireRePassword'), trigger: 'blur'
          }, {
            validator: validatePass2, trigger: 'blur'
          }
        ]
      },
    };
  },

  methods: {
    changeLang(lang){
      this.$store.commit('$_setLang', lang)
      i18n.locale=lang;
    },
    /*登录验证
     *这里不止是对rules进行校验，后端校验的内容也会出现在这里 */
    login(formName) {
      this.$refs.loginFormRef.validate((valid) => {
            let password = encrypt(this.loginForm.password)
            if (valid) {
              console.log(this.loginForm.email);
              console.log(this.loginForm.password);
              //验证通过了，然后这里开始去发注册请求
              /*开始提交*/
              submitSignUp({
                firstname: this.loginForm.firstName,
                lastname: this.loginForm.lastName,
                email: this.loginForm.email,
                password: this.loginForm.password
              }).then(res => {
                if (res.code == 200) {
                  console.log(res)
                  this.$router.push({
                    path: '/verify',
                    query: {
                      states: 0,
                      email: this.loginForm.email
                    }
                  })
                } else {
                  //这里改成不跳转
                  console.log(res.msg)
                  this.$router.push({
                    path: '/verify',
                    query: {
                      states: 2
                    }
                  })
                }
              })
            } else {
              console.log('error submit!!');
              return false;
            }
          }
      );
    },
    /*重置表单事件 */
    resetForm(formName) {
      this.$refs.loginFormRef.resetFields()
    },
    /* 跳转事件 */
    goHome() {
      this.$router.push('/home')
    },
    goSignIn() {
      this.$router.push('/login')
    }
  }
}
</script>

<style lang="scss" scoped>
.login_container {
  width: 100%;
  min-height: 100%;
  background-color: #eeeeee;
}
.login_box{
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

/deep/ .el-form--label-top .el-form-item__label {
  padding-bottom: 0px;
}

/*文字标题返回主页啦 */
.title {
  color: rgb(38, 38, 38);
  cursor: pointer;
  text-align: center;
  display: block;
  margin-bottom: 45px;
  margin-top: 60px;
}

.title > img {
  width: 300px;
}

.name_form {
  float: left;
  width: 143px;
}

.last_name {
  margin-left: 15px;
  margin-top: 19.2px;
}

.login_submit {
  margin-top: 20px;
}

button {
  width: 300px;
}

.to_signIn {
  float: right;
  font-size: 10px;
  text-decoration: none;
  margin-right: 15px;
}

.to_signIn a {
  text-decoration: none;
  color: #0000d4;
}

.identity_radio {
  margin-bottom: 0px;
}

.change_lang {
  position: absolute;
  bottom: 30px;

  div {
    float: left;
    color: gray;
    margin-left: 15px;
    cursor: pointer;
    font-size: 0.5em;
  }
}
</style>
  