<template>
  <div class="feedback">
    <div class="header">
      <NavigationBar :show_full_func="show_full_func"></NavigationBar>
    </div>
    <div class="main">
      <!--form-->
      <div class="form">
        <!--Organization Verification-->
        <el-tabs type="border-card">
          <el-tab-pane label="Organization Verification">

            <div class="input-wrapper">{{$t('Organization Name')}}
              <p class="link" :label="$t('feedback.organizationName')" prop="organizationName">
                <el-input :placeholder="$t('profile.organizationName')" type="text" v-model="feedbackForm.organizationName"
                          autocomplete="off"></el-input></p>
            </div>
            <div class="input-wrapper" >
              <p class="link">Email</p>
              <input type="email" name="email"  autocomplete="off" class="input-field" style="width: 800px ; height: 30px">
            </div>
            <div class="input-wrapper" >
              <p class="link">Office Address</p>
              <input name="address"  autocomplete="off" class="input-field" style="width: 800px ; height: 30px">
            </div>
            <div class="input-wrapper" >
              <p class="link">Office Number</p>
              <input type="text" name="number" autocomplete="off" class="input-field" style="width: 800px ; height: 30px">
            </div>
            <div class ="bottom-form">
              <div class="file">
                <el-upload class="el-icon-upload"></el-upload>
              </div>

              <div class = "ui-button">
                <el-button type="submit" round>Submit</el-button>
              </div>
            </div>
          </el-tab-pane>

          <!--Feedback section-->
          <el-tab-pane label="Feedback">
            <div class="input-wrapper">
              <p class="link"> What kind of problem you have?</p>
              <input type="text" name="name" autocomplete="off" class="input-field" style="width: 800px ; height: 30px">
            </div>

            <div class="input-wrapper" >
              <p class="link">Describe your feedback</p>
              <input type="text" name="email"  autocomplete="off" class="input-field" style="width: 800px ; height: 100px">
            </div>
            <div class ="bottom-form">
              <div class = "ui-button">
                <el-button type="submit" round>Submit</el-button>
              </div>
            </div>
          </el-tab-pane>
          <el-tab-pane label="Publish Activity">
            <div class="input-wrapper">
              <p class="link">Organization name</p>
              <input type="text" name="name" autocomplete="off" class="input-field" style="width: 800px ; height: 30px">
            </div>
            <div class="input-wrapper" >
              <p class="link">Office Address</p>
              <input name="address"  autocomplete="off" class="input-field" style="width: 800px ; height: 30px">
            </div>
            <div class="input-wrapper" >
              <p class="link">Office Number</p>
              <input type="text" name="number" autocomplete="off" class="input-field" style="width: 800px ; height: 30px">
            </div>

            <!--upload/submit-->
            <div class ="bottom-form">
              <div class="file">
                <el-upload class="el-icon-upload"></el-upload>
              </div>

              <div class = "ui-button">
                <el-button type="submit" round>Submit</el-button>
              </div>
            </div>
          </el-tab-pane>
        </el-tabs>
      </div>
    </div>
  </div>
</template>
<script>

import NavigationBar from '@/components/NavigationBar.vue'
import i18n from '@/lang'

export default {
  props: {
    show_full_func: true,
  },

  data() {
    return {
      feedbackForm:{
        organizationName: 'Organization Name'

      },
      labelPosition: 'right',
      formLabelAlign: {
        name: '',
        region: '',
        type: '',
        show_extra_func: null,
      },
      changeLang(lang) {
        this.$store.commit('$_setLang', lang)
        i18n.locale = lang;
      },
    }
  },
  components:{
    NavigationBar
  },
}
</script>


<style lang="scss" scoped>


.feedback{
  background-color: white;
  height: 100%;
  background-image: url('~@/assets/images/HomePage/banner.jpg');
  background-repeat:no-repeat;
  background-size:100% auto;
  background-position: 100% 30%;
}
/*-----------header-----------*/
.header{
  height: 9%;
  width: 100%;
}

.main {
  display: flex;
  justify-content: center;
  align-items: center;
  z-index: 1;

  .form {
    width: 100%;
    margin-top: 5%;
    z-index: 2;
    background-color: #d9d9d9;
    overflow: hidden;
  }

  .input-wrapper {
    margin: 0 auto;
    width: 50%;
    padding: 5px;
  }

  .input-wrapper .link {
    font-weight: bold;
  }

  .bottom-form {
    padding: 50px;
    display: flex;
    width: 50%;
    margin-left: 7%;

  }
  .file {
    font-size: large;
    margin: 0 auto;
    flex: 1;
  }

  .ui-button {
    margin-right: 2px;
  }
}

</style>

