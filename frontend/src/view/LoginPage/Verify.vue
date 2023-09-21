<template>
    <div class="emailVerify">
        <!--SVG file ref:
        https://www.cnblogs.com/love314159/p/13452540.html-->
        <!--邮件正在发送的情况-->
        <div class="failure" v-show="this.$route.query.states == 0">
            <div class="note">
                <Mail></Mail>
                <div class="note_title infrom_title">Verify your email</div>
                <div> We've sent an email to <span class="user_email">{{ this.$route.query.email }}</span> to verify your
                    email
                    address and change your password.
                    The link in the email will expire in 24 hours.</div>
                <!--div> <a href="#">Click here </a> if you did not receive an email.</div-->
                <div class="home_button">
                    <el-button type="primary" autofocus round @click="goHome()">Take me Home</el-button>
                </div>
            </div>
        </div>
        <!--验证成功的情况-->
        <div class="success" v-show="this.$route.query.states == 1">
            <div class="note">
                <VerifySucess></VerifySucess>
                <div class="note_title success_title">Verification Success</div>
                <div class="success_note">
                    <!-- 0-用户在创建账户 -->
                    <div class="0-creatAccount" v-show="type.func_type == 0">
                        <div>Thank you for your support, we have successfully verified your email address.</div>
                        <div>Your new account is <span>{{ user.email_address }}.</span> </div>
                        <div>You can now proceed yourself to home page.</div>
                    </div>
                    <!-- 1-用户已经改密码 -->
                    <div class="1-changePassword" v-show="type.func_type == 1">
                        <div>Thank you for your support, we have successfully changed your password.</div>
                        <div>You can now proceed yourself to home page.</div>
                    </div>
                </div>
                <div class="home_button">
                    <el-button type="success" autofocus round @click="goHome()">Take me Home</el-button>
                </div>

            </div>
        </div>
        <!--验证失败的情况-->
        <div class="failure" v-show="this.$route.query.states == 2">
            <div class="note">
                <VerifyFail></VerifyFail>
                <div class="note_title error_title">Link has expired</div>
                <div>Sorry! This link has already been accessed or it has expired.</div>
                <div class="home_button">
                    <el-button type="danger" autofocus round @click="goHome()">Take me Home</el-button>
                </div>
            </div>
        </div>
    </div>
</template>

<script>

import Mail from '../../components/Mail.vue';
import VerifySucess from '@/components/VerifySucess.vue';
import VerifyFail from '@/components/VerifyFail.vue';
import jwtDecode from 'jwt-decode'

import { returnToken4SignUp } from '@/api/account';

export default {
    mounted() {

        if (this.$route.query.states == 1) {
            /*存储token
            this.$store.commit('$_setToken', this.$route.query.token);*/
            //解析token
            const code = jwtDecode(this.$route.query.token)
            this.user.email_address = code.email
            /*this.$store.commit('$_setEmail', code.email)
            this.$store.commit('$_setId', code._id)*/
            //设置func_type
            this.type.func_type = this.$route.query.func_type
            //返回token
            returnToken4SignUp({
                token: this.$route.query.token
            }).then(res => {
                if (res.code == 200) {
                    console.log(res)
                }
                else {
                    console.log(res)
                }
            })
        }
    },
    data() {
        return {
            /*用户的信息类型*/
            user: {
                email_address: ''
            },
            /*验证类型的种类*/
            type: {
                states: 0, //0-正在发送邮件，1-成功，2-失败
                func_type: 0 //0-创建账户 1-修改密码
            }
        }
    },
    components: {
        Mail,
        VerifySucess,
        VerifyFail
    },
    methods: {
        goHome() {
            this.$router.push('/home')
        },
    }
}
</script>

<style lang="scss" scoped>
.emailVerify {
    height: 100%;
    background-color: #eeeeee;
}

.note {
    color: rgb(59, 59, 59);
    text-align: center;
    position: absolute;
    left: 50%;
    top: 50%;
    transform: translate(-50%, -50%);
    line-height: 2em;
}

.note_title {
    font-size: 2em;
    margin-bottom: 0.8em;
}

.infrom_title {
    color: #2196f3;
}

.success_title {
    color: green;
}

.error_title {
    color: red;
}

.home_button {
    margin-top: 25px;

}

span {
    color: rgb(63, 63, 63);
    font-family: 'Courier New', Courier, monospace
}

a {
    color: #2196f3;
    text-decoration: none
}
</style>
