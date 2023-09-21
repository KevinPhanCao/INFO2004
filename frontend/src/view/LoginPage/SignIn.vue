<template>
    <div class="login_container">
                  <!--左侧-->
                  <div class="left_container">
                    <img src="@/assets/images/LoginPage/banner.png">
                  </div>
                  <!--右侧-->
                  <div class="right_container">
                    <!--标题-->
                    <div class="title" @click="goHome()">
                      <img src="@/assets/images/certivide.png">
                    </div>
                    <!--登陆界面-->
                    <div class="main_form" v-show="!reset_password">
                      <!---->
                      <h3>Sign In</h3>
                      <el-form :model="loginForm" ref="loginFormRef" :rules="loginForm_rules">
                        <!-- 邮箱 -->
                        <el-form-item label="Email address" prop="email" :error="errorMsg.mailErrorMsg">
                          <el-input placeholder="Pleas enter your email address" type="text" v-model="loginForm.email"
                                    autocomplete="off"></el-input>
                        </el-form-item>

                        <!-- 密码 -->
                        <el-form-item label="Password" prop="password" :error="errorMsg.passErrorMsg">
                          <el-input placeholder="Please enter your password" v-model="loginForm.password"
                                    show-password></el-input>
                        </el-form-item>

                        <div class="forget_password">
                          <a @click="goResetPass()">Forget Password? </a>
                        </div>

                        <!-- 按钮 -->
                        <el-form-item class="login_submit">
                          <el-button type="primary" @click="login('loginForm')" round="true">Sign In</el-button>

                        </el-form-item>

                      </el-form>
                      <!--跳转到注册界面-->
                      <div class="to_signUp">
                        <a href="#" @click="goSignUp()">Don't have an account? Join now!</a>
                      </div>
                    </div>
                    <!--重置密码界面-->
                    <div class="main_form" v-show="reset_password">
                      <h3>Forget Password</h3>
                      <!-- 重置密码表单 -->
                      <el-form :model="sendEmailForm" ref="sendEmailFormRef" :rules="loginForm_rules">
                        <!-- 邮箱 -->
                        <el-form-item label="Email address" prop="email" :error="errorMsg.sendEmailErrMsg">
                          <el-input placeholder="Pleas enter your email address" type="text"
                                    v-model="sendEmailForm.email" autocomplete="off"></el-input>
                        </el-form-item>

                        <!-- 按钮 -->
                        <el-form-item class="login_submit">
                          <el-button type="primary" @click="sendEmail('loginForm')" round="true">Send a email</el-button>
                        </el-form-item>
                        <el-form-item>
                        <el-button @click="goLogin('loginForm')" round="true">Back</el-button>
                        </el-form-item>
                      </el-form>
                      <!--跳转到注册界面-->
                      <div class="to_signUp">
                        <a href="#" @click="goSignUp()">Don't have an account? Join now!</a>
                      </div>
                    </div>
                  </div>
    </div>
</template>
  
<script>
import jwtDecode from 'jwt-decode'

import { isEmail } from '@/utils/validator'
import { encrypt } from '@/utils/hashEncryption'

/*异步操作的内容*/
import { submitLogin } from '@/api/account'
import { verifyEmail } from '@/api/account'

export default {
    data() {
        /*验证 */
        let validateEmail = (rule, value, callback) => {
            if (!isEmail(value)) {
                callback(new Error('Email is invalid'))
            } else {
                callback()
            }
        }
        return {
            // 登录表单的数据绑定
            loginForm:
            {
                email: '',
                password: '',
            },
            //更改邮箱时的数据绑定
            sendEmailForm: {
                email: ''
            },
            // 表单验证规则对象
            loginForm_rules: {
                email: [
                    {
                        required: true, message: 'Email address is required', trigger: 'blur'
                    }, {
                        validator: validateEmail, trigger: 'blur'
                    }
                ],
                password: [
                    {
                        required: true, message: 'Password is required', trigger: 'blur'
                    }
                ]
            },
            reset_password: false,
            errorMsg: {
                mailErrorMsg: '',
                passErrorMsg: '',
                sendEmailErrMsg: ''
            }
        };
    },
    methods: {
        /*登录验证
         *这里不止是对rules进行校验，后端校验的内容也会出现在这里 */
        login(formName) {
            this.$refs.loginFormRef.validate((valid) => {
                //let password = encrypt(this.loginForm.password)
                this.errorMsg.passErrorMsg = ''
                this.errorMsg.mailErrorMsg = ''
                if (valid) {
                    console.log(this.loginForm.email);
                    console.log(this.loginForm.password);
                    /*开始提交*/
                    submitLogin({
                        email: this.loginForm.email,
                        password: this.loginForm.password
                    }).then(res => {
                        if (res.code == 200) {
                            /*存储token */
                            this.$store.commit('$_setToken', res.data);
                            const code = jwtDecode(res.data)
                            this.$store.commit('$_setEmail', code.email)
                            this.$store.commit('$_setId', code._id)

                            console.log(code.email)
                            console.log(code._id)
                            //返回上一页
                            this.$router.go(-1);
                        }
                        else {
                            console.log(res.msg)
                            if (res.msg.indexOf("email") != '-1') {
                                this.errorMsg.mailErrorMsg = 'Unverified email address'
                            }
                            if (res.msg.indexOf("user") != '-1') {
                                this.errorMsg.mailErrorMsg = 'No such user'
                            }
                            if (res.msg.indexOf("password") != '-1') {
                                this.errorMsg.passErrorMsg = 'Incorrect password'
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
            this.$refs[formName].resetFields()
        },
        /*跳转事件*/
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
        /*重置密码验证邮箱 */
        sendEmail() {
            //获取这个表单上的内容
            this.$refs.sendEmailFormRef.validate((valid) => {
                if (valid) {
                    console.log(this.sendEmailForm.email);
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
                        }
                        else {
                            console.log(res)
                            if (res.code == '500') {
                                if (res.msg.indexOf("email") != '-1') {
                                    this.errorMsg.sendEmailErrMsg = 'Unverified email address'
                                }
                                if (res.msg.indexOf("user") != '-1') {
                                    this.errorMsg.sendEmailErrMsg = 'No such user'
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

.login_container>div{
  float: left;
}
.left_container{
  width: 0%;
  height: 100%;
  overflow: hidden;
}
.right_container{
  width: 100%;
  height: 100%;
  display: flex;
  justify-content: center;
  align-items: center;
  flex-direction: column;
}
.left_container>img{
  width: 100%;
}
.el-form-item {
    width: 300px;
    margin: auto;
    margin-bottom: 12px;
}

/*文字标题返回主页啦 */
.title{
    color: rgb(38, 38, 38);
    cursor: pointer;
    text-align: center;
    display: block;
    margin-bottom: 75px;
    margin-top: 60px;
}
.title>img{
  width: 300px;
}

.main_form{
  min-height: 400px;
}

.forget_password{
  color: gray;
  font-size: 10px;
  cursor: pointer;
  display: flex;
  justify-content: flex-end;
}
.login_submit {
    margin-top: 30px;
}
button{
  width: 300px;
}
.to_signUp {
  display: flex;
  justify-content: flex-end;
    font-size: 5px;
    text-decoration: none;
    margin-right: 15px;
}

.to_signUp>a {
    text-decoration: none;
    color: #0000d4;
}
</style>
  