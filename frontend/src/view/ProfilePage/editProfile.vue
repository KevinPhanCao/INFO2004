<template>
  <div class = "screen">
    <!--Main -->
    <div class="main">
      <div class="content">
        <div class="avatar">
          <router-link to="/">
            <el-avatar>
              <img src="@/assets/logo.png">
            </el-avatar>
          </router-link>
        </div>


        <div class="edit">
         Edit Profile
        </div>

        <!--form info-->
        <div class="profile-field">
          <el-row class="form">
            <el-col :span="6">
              <el-form ref="form" >
                <el-form-item :label="$t('profile.firstName')" prop="firstName">
                  <el-input :placeholder="$t('profile.firstNameInfo')" type="text" v-model="profileForm.firstName"
                            autocomplete="off"></el-input>
                </el-form-item>
              </el-form>
            </el-col>
            <el-col :span="6">
              <el-form ref="form" >
                <el-form-item :label="$t('profile.lastName')" prop="lastName">
                  <el-input :placeholder="$t('profile.lastNameInfo')" type="text" v-model="profileForm.lastName"
                            autocomplete="off"></el-input>
                </el-form-item>
              </el-form>
            </el-col>
          </el-row>
          <el-row class="form">
            <el-col :span="12">
              <el-form ref="form">
                <el-form-item :label="$t('profile.email')" prop="email">
                  <el-input :placeholder="$t('profile.email')" type="text" v-model="profileForm.email"
                            autocomplete="off"></el-input>
                </el-form-item>
              </el-form>
            </el-col>
          </el-row>
          <el-row class="form">
            <el-col :span="12">
              <el-form ref="form">
                <el-form-item :label="$t('profile.address')" prop="address">
                  <el-input :placeholder="$t('profile.addressInfo')" type="text" v-model="profileForm.address"
                            autocomplete="off"></el-input>
                </el-form-item>
              </el-form>
            </el-col>
          </el-row>
          <el-row class="form">
            <el-col :span="12">
              <el-form ref="form">
                <el-form-item :label="$t('profile.contactNumber')" prop="contactNumber">
                  <el-input :placeholder="$t('profile.contactNumber')" type="text" v-model="profileForm.contactNumber"
                            autocomplete="off"></el-input>
                </el-form-item>
              </el-form>
            </el-col>
          </el-row>
          <el-row class="form">
            <el-col :span="12">
              <el-form ref="form">
                <el-form-item :label="$t('profile.password')" prop="password">
                  <el-input :placeholder="$t('profile.passwordInfo')" type="text" v-model="profileForm.password"
                            autocomplete="off"></el-input>
                </el-form-item>
              </el-form>
            </el-col>
          </el-row>

          <div class=buttons>
            <el-button class="cancel-button" :label="$t('profile.cancel')" prop="cancel">{{$t('Cancel')}}</el-button>
            <el-button class="save-button" :label="$t('profile.save')" prop="save" type="primary" @click="onSubmit">{{$t('Save')}}</el-button>
          </div>
          </div>
        </div>
      </div>
    </div>
</template>

<script>

import i18n from '@/lang'

export default {
  props: {
    show_full_func: Boolean,
  },

  data() {
    return {
      profileForm:
          {
            firstName: '',
            lastName: '',
            email: '',
            address: '',
            contactNumber: '',
            password: '',
          },
      show_extra_func: null,
    }
  },
  components: {
  },
  methods: {
    changeLang(lang) {
      this.$store.commit('$_setLang', lang)
      i18n.locale = lang;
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
  display: flow;
  z-index: 2;
  margin-left: 40%;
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
  margin-left:20px;
  padding: 10px;
  font-size: 30px;
  width: 100%;
  height: 100%;
  font-weight: bold;
}
.form{
  margin-left: 10%;
}

.content .profile-field .buttons{
  width: 100px;
  display: flex;
  gap: 400px;
  margin-left: 15%;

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
