<template>
    <div class="resetPassword">
        <!--引用重置密码的框-->
      <!--标题-->
      <div class="title" @click="goHome()">
        <img src="@/assets/images/certivide.png">
      </div>
      <div>
        <h3>Reset Password</h3>
       <el-form ref="formRef" :model="form" :rules="form_rules" label-position="left">
                        <!-- 邮箱 -->
                        <el-form-item label="Email address" prop="email" ref="emailRef">
                            <el-input type="text" v-model="form.email" :disabled="true"></el-input>
                        </el-form-item>
                        <!-- 密码 -->
                        <el-form-item label="Password" prop="password">
                            <el-input placeholder="Please enter your password" v-model="form.password"
                                show-password></el-input>
                        </el-form-item>
                        <!-- 重复一遍密码-->
                        <el-form-item label="Confirm password" prop="checkPass">
                            <el-input placeholder="Please confirm your password" v-model="form.checkPass"
                                show-password></el-input>
                        </el-form-item>

                        <el-form-item class="login_submit">
                            <el-button type="primary" @click="changePass" round="true">Change Password</el-button>
                        </el-form-item>
                    </el-form>
      </div>
    </div>
</template>

<script>
import { checkLength } from '@/utils/validator'
import { checkPass1 } from '@/utils/validator'
import { checkPass2 } from '@/utils/validator'
import { encrypt } from '@/utils/hashEncryption'

import jwtDecode from 'jwt-decode'

import { resetPass } from '@/api/account';
export default {
    mounted() {
        //解析token
        const code = jwtDecode(this.$route.query.token)
        this.form.email = code.email
        //返回token
    },
    data() {/*验证 */
        let validatePass1 = (rule, value, callback) => {
            if (!checkLength(8, value)) {
                callback(new Error('Password must have a minimum of 8 characters.'))
            };
            let check_result = checkPass1(value)
            if (check_result == 'miss_number') {
                callback(new Error('Password must include a number.'))
            } else if (check_result == 'miss_alphabet') {
                callback(new Error('Password must contain at least one letter.'))
            } else {
                callback()
            }
        };
        let validatePass2 = (rule, value, callback) => {
            if (!checkPass2(this.form.password, value)) {
                callback(new Error('Does not match password field.'))
            } else {
                callback()
            }
        };
        return {
            // 登录表单的数据绑定
            form:
            {
                email: '',
                password: '',
                checkPass: ''
            }, form_rules: {
                password: [
                    {
                        required: true, message: 'Password is required.', trigger: 'blur'
                    },
                    {
                    }, {
                        validator: validatePass1, trigger: 'blur'
                    }
                ], checkPass: [
                    {
                        required: true, message: 'Pleas confirm your password.', trigger: 'blur'
                    }, {
                        validator: validatePass2, trigger: 'blur'
                    }
                ]
            },
        }
    },
    methods: {
        changePass() {
            this.$refs.formRef.validate((valid) => {
                let password = encrypt(this.form.password)
                if (valid) {
                    console.log(this.form.email);
                    console.log(this.form.password);

                    //发送请求
                    resetPass({
                        token: this.$route.query.token,
                        password: this.form.password
                    }).then(res => {
                        if (res.code == 200) {
                            console.log(res)

                            this.$router.push({
                                path: '/verify',
                                query: {
                                    states: 1,
                                    func_type: 1,
                                    token: this.$route.query.token
                                }
                            })
                        }
                        else {
                            console.log(res)
                            this.$router.push({
                                path: '/verify',
                                query: {
                                    states: 2
                                }
                            })
                        }
                    })
                    //这边是提示吧
                } else {
                    console.log('error submit!!');
                    return false;
                }
            }
            );
        },
        /*重置表单事件 */
        resetForm() {
            this.$refs.formRef.resetFields()
        },
    },
    /*监听切换页面 */
    watch: {
        'form.email'(newValue, oldValue) {
            if (oldValue != '') {
                //恢复默认值
                this.$refs.emailRef.resetField();
                let default_pass = this.form.email;
                if (newValue != default_pass) {
                    alert('What are you doing?')
                }
            }
        },
    },
}
</script>

<style lang="scss" scoped>
.resetPassword {
    width: 100%;
    height: 100%;
    background-color: #eeeeee;
  display: flex;
  justify-content: center;
  align-items: center;
  flex-direction: column;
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

.el-form-item {
    width: 300px;
    margin: auto;
    margin-bottom: 12px;
}

.login_submit {
    margin-top: 30px;
    display: flex;
    justify-content: flex-end;
}
button{
  width: 300px;
}
</style>
