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

        <div class="edit" :label="$t('profile.text')" prop="text">
        </div>
        <!--form info-->
        <div class="profile-field">
          <el-form ref="form" >
            <el-form-item :label="$t('profile.firstName')" prop="firstName">
              <el-input :placeholder="$t('profile.firstNameInfo')" type="text" v-model="profileForm.firstName"
                        autocomplete="off"></el-input>
            </el-form-item>

            <el-form-item :label="$t('profile.lastName')" prop="lastName">
              <el-input :placeholder="$t('profile.lastNameInfo')" type="text" v-model="profileForm.lastName" autocomplete="off"></el-input>
            </el-form-item>

            <el-form-item :label="$t('profile.email')" prop="email">
              <el-input :placeholder="$t('profile.email')" type="text" v-model="profileForm.email"
                        autocomplete="off"></el-input>
            </el-form-item>

            <el-form-item :label="$t('profile.address')" prop="address">
              <el-input :placeholder="$t('profile.addressInfo')" type="text" v-model="profileForm.address"
                        autocomplete="off"></el-input>
            </el-form-item>


            <el-form-item :label="$t('profile.contactNumber')" prop="contactNumber">
              <el-input :placeholder="$t('profile.contactNumber')" type="text" v-model="profileForm.contactNumber"
                        autocomplete="off"></el-input>
            </el-form-item>
          </el-form>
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
          },
      show_extra_func: true,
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

.main{
  width: 100%;
  height: 100%;
}

.avatar{
  display: inline-block;
  margin-top: 2%;
  z-index: 2;
  margin-left: 77%;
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
  margin: auto;
  padding: 10px;
  font-size: 30px;
  width: 60%;
  height: 100%;
  font-weight: bold;

}

.form{
  margin-left: 10%;
}

</style>
