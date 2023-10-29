<template>
  <div class = "screen">
    <!--Main -->
    <div class="main">
      <div class="content">
        <div class="avatar">
          <router-link to="/avatar/:userId">
            <el-avatar>
              <img src="@/assets/logo.png">
            </el-avatar>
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

            <!--address-->
            <el-form-item :label="$t('profile.address')" prop="address" :error="errorMsg.addressErrMsg">
              <el-input :placeholder="$t('profile.address')" v-model="profileForm.address"></el-input>
            </el-form-item>

            <!--contact number-->
            <el-form-item :label="$t('profile.contactNumber')" prop="contactNumber" :error="errorMsg.contactNumberErrMsg">
              <el-input :placeholder="$t('profile.contactNumber')" v-model="profileForm.contactNumber"></el-input>
            </el-form-item>
          </el-form>

          <div class=buttons>
            <el-button class="cancel-button" :label="$t('profile.cancel')" prop="cancel" @click="resetForm('profileForm')">{{$t('profile.cancel')}}</el-button>
            <el-button class="save-button" :label="$t('profile.save')" prop="save" type="submit" @click="profile('profileForm')" round>{{$t('profile.save')}}</el-button>
          </div>
        </div>
      </div>
    </div>
  </div>
</template>
<script>

import i18n from '@/lang'
import {isEmail} from "@/utils/validator";
import {submitProfile} from '@/api/account';


export default {
  props: {
    show_full_func: true,
  },
  data() {
    let validateEmail = (rule, value, callback) => {
      if (!isEmail(value)) {
        callback(new Error(i18n.t('profile.invalidEmail')))
      } else {
        callback()
      }
    }
    return {
      getUserInfo_URL: "http://localhost:8080/profile",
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
          }, {
            validator: validateEmail, trigger: 'blur'
          }
        ],

        address: [
          {
            required: true, message: i18n.t('profile.requireAddress'), trigger: 'blur'
          }
        ],
        contactNumber: [
          {
            required: true, message: i18n.t('profile.requireContactNumber'), trigger: 'blur'
          }
        ],
      },
      /*Error message interface*/
      errorMsg: {
        firstNameErrMsg: '',
        lastNameErrMsg: '',
        emailErrMsg: '',
        sendEmailMsg: '',
        addressErrMsg: '',
        contactNumberErrMsg: '',
      },
      profileForm:
          {
            firstName: '',
            lastName: '',
            email: '',
            address: '',
            contactNumber: '',
          },
      show_extra_func: true,
    }
  },
  methods: {
    changeLang(lang) {
      this.$store.commit('$_setLang', lang)
      i18n.locale = lang;
    },
    resetForm(formName){
      this.$refs[formName].restfields()
    },

    profile(formName) {
      this.$refs.profileFormRef.validate((valid) => {
        this.errorMsg.firstNameErrMsg = ''
        this.errorMsg.lastNameErrMsg = ''
        this.errorMsg.emailErrMsg = ''
        this.errorMsg.addressErrMsg = ''
        this.errorMsg.contactNumberErrMsg = ''
            if (valid) {
              submitProfile({
                firstName: this.profileForm.firstName,
                lastName: this.profileForm.lastName,
                email: this.profileForm.email,
                address: this.profileForm.address,
                contactNumber: this.profileForm.contactNumber,
              })
            } else {
              console.log('error submit!!');
              return false;
            }
          }
      );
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
