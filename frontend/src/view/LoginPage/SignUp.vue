<template>
  <div class="signUp_component">
      <div>
        <h3>{{$t('login.signUp')}}</h3>
        <!-- 登录表单 -->
        <el-form :model="loginForm" ref="loginFormRef" :rules="loginForm_rules" label-position="top">
          <!-- 邮箱 -->
          <el-form-item :label="$t('login.email')" prop="email" :error="errorMsg.mailErrorMsg">
            <el-input :placeholder="$t('login.emailInfo')" type="text" v-model="loginForm.email"
                      autocomplete="off" ></el-input>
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
            <el-button type="primary" @click="login('loginForm')" round>{{$t('login.signUp')}}</el-button>
          </el-form-item>

        </el-form>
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
import Cookies from "js-cookie";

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
      //错误提示信息
      errorMsg: {
        mailErrorMsg: '',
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
            //let password = encrypt(this.loginForm.password)
            this.errorMsg.mailErrorMsg = ''
            if (valid) {
              console.log(this.loginForm.email);
              console.log(this.loginForm.password);
              //验证通过了，然后这里开始去发注册请求
              /*开始提交*/
              submitSignUp({
                firstName: this.loginForm.firstName,
                lastName: this.loginForm.lastName,
                email: this.loginForm.email,
                password: this.loginForm.password
              }).then(res => {
                if (res.code == 0) {
                  console.log(res)
                  Cookies.set("userToken", 123456, {expires: 0.5});
                  this.$store.commit('$_setId', res.data.id);
                  //email
                  this.$store.commit('$_setEmail', this.loginForm.email)
                  //name
                  this.$store.commit('$_setFirstName', this.loginForm.firstName)
                  this.$store.commit('$_setLastName', this.loginForm.lastName)

                  //跳转
                  let redirectRoute = this.$store.getters.getRedirectRoute;
                  if (redirectRoute != '') {
                    // 存在重定向路由，导航到该路由
                    this.$router.push(redirectRoute);
                  } else {
                    // 否则导航到默认的登录后页面
                    this.$router.push('/home')
                  }
                } else {
                  console.log(res.message)
                  if (res.message.indexOf("already in use") != '-1') {
                    this.errorMsg.mailErrorMsg = i18n.t('login.mailExist')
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
  margin-bottom: 10px;
}
/deep/ .el-form--label-top .el-form-item__label {
  padding-bottom: 0px;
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
  margin-top: 19px;
}

button {
  width: 300px;
}

.identity_radio {
  margin-bottom: 0px;
}
</style>
  