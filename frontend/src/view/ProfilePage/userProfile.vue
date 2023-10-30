<template>
  <div class = "screen">
    <!--Main -->
    <div class="main">
      <div class="content">
        <div class="avatar">
          <router-link to="/avatar/:userId">
            <el-avatar size="small" :src="avatarUrl"></el-avatar>
          </router-link>
        </div>


        <div class="edit">
          <i>{{$t('profile.text')}}</i>
        </div>

        <!--form info-->
        <div class="profile-field">
          <el-form  :model="profileForm" ref="profileFormRef" :rules="profileForm_rules" >
            <!--First Name-->
            <el-form-item :label="$t('profile.firstName')" prop="firstName" :error="errorMsg.firstNameErrMsg">
              <el-input :placeholder="$t('profile.firstName')" type="text" v-model="profileForm.firstName"></el-input>
            </el-form-item>

            <!--last Name-->
            <el-form-item :label="$t('profile.lastName')" prop="lastName" :error="errorMsg.lastNameErrMsg">
              <el-input :placeholder="$t('profile.lastName')" v-model="profileForm.lastName"></el-input>
            </el-form-item>

            <!--email-->
            <el-form-item :label="$t('profile.email')" prop="email" :error="errorMsg.emailErrMsg">
              <el-input :placeholder="$t('profile.email')" v-model="profileForm.email"></el-input>
            </el-form-item>

            <div class=buttons>
              <el-button class="cancel-button" :label="$t('profile.cancel')" prop="cancel" @click="resetForm('profileForm')">{{$t('profile.cancel')}}</el-button>
              <el-button class="save-button" :label="$t('profile.save')" prop="save" type="submit" @click="profile('profileForm')" round>{{$t('profile.save')}}</el-button>
            </div>
          </el-form>
        </div>
      </div>
    </div>
  </div>
</template>
<script>

import i18n from '@/lang'
import {getUserInfo} from "@/api/account";


export default {
  mounted() {
    getUserInfo().then(res => {
      if (res.code == 0) {
        this.getUserInfo = res.data;
        console.log(this.getUserInfo)
      } else {
        console.log('fail')
        console.log(res)
      }
    })
  },
  props: {
    show_full_func: true,
  },
  data() {
    return {
      avatarUrl:"https://cube.elemecdn.com/3/7c/3ea6beec64369c2642b92c6726f1epng.png",
      timerToken: 30,
      hasSend: false,
      profileForm_rules: {
        firstName: [
          {
            required: true, message: i18n.t('profile.requireFirstName'), trigger: 'blur'
          }
        ],
        lastName: [
          {
            required: true, message: i18n.t('profile.requireLastName'), trigger: 'blur'
          }
        ],

        email: [
          {
            required: true, message: i18n.t('profile.requireEmail'), trigger: 'blur'
          },
        ],
      },
      /*Error message interface*/
      errorMsg: {
        firstNameErrMsg: '',
        lastNameErrMsg: '',
        emailErrMsg: '',
      },
      profileForm:
          {
            firstName: '',
            lastName: '',
            email: '',
          },
      show_extra_func: true,
    }
  },
  methods: {
    changeLang(lang) {
      this.$store.commit('$_setLang', lang)
      i18n.locale = lang;
    },
    resetForm(formName) {
      this.$refs[formName].restfields()
    },

    profile(formName) {
      this.$refs.profileFormRef.validate((valid) => {
            this.errorMsg.firstNameErrMsg = ''
            this.errorMsg.lastNameErrMsg = ''
            this.errorMsg.emailErrMsg = ''
            if (valid) {
              getUserInfo({
                firstName: this.profileForm.firstName,
                lastName: this.profileForm.lastName,
                email: this.profileForm.email,
              }).then(res => {
                if (res.code == 0) {
                  let redirectRoute = this.$store.getters.getRedirectRoute;
                  if (redirectRoute != '') {
                    this.$router.push(redirectRoute);
                  } else {
                    this.$router.push('/home')
                  }

                } else {
                  /*error*/
                  console.log(res.message)
                  if (res.message.indexOf("firstName") != '-1') {
                    this.errorMsg.mailErrorMsg = i18n.t('profile.requireFirstName')
                  }
                  if (res.message.indexOf("lastName") != '-1') {
                    this.errorMsg.passErrorMsg = i18n.t('profile.requireLastName')
                  }
                  if (res.message.indexOf("email") != '-1') {
                    this.errorMsg.mailErrorMsg = i18n.t('profile.invalidEmail')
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
  },
  watch: {
    hasSend(newValue, oldValue) {
      if (newValue) {
        this.timerToken = 30;
        // Start the transform data timer
        const timer = setInterval(() => {
          // Update the content of the data display element
          this.timerToken -= 1
        }, 1000);
        // Set a 30-second stop timer
        setTimeout(() => {
          clearInterval(timer); // Stop the timer
          this.hasSend = false
        }, 30000); // 30s
      }
    },
  }
}

</script>

<style lang="scss" scoped>

//Main

.main{
  display:flex;
  width: 100%;
  height: 100%;
}

.avatar{
  position: relative;
  z-index: 2;
  overflow: hidden;
  margin-top: 70px;
  margin-left: 69%;
}

.content{
  width: 100%;
  height: 100%;
  z-index: 1;
}

.content .edit{
  font-size: 25px;
  justify-content: center;
  font-weight: bold;
  margin-left: 12%;
  width: 20%;
}
.content .profile-field{
  margin-left: 150px;
  font-size: 30px;
  width: 60%;
  height: 100%;
  font-weight: bold;
}


.content .profile-field .buttons{
  width: 100px;
  display: flex;
  gap: 590px;

}

.content .profile-field .buttons .save-button{
  background-color: #fe7107;
  width: 100%;
}

.content .profile-field .buttons .cancel-button{
  background-color: #fff;
  color:#fe7107;
  border-color:#fe7107;
}
</style>
