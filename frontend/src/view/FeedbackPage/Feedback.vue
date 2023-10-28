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
          <el-tab-pane :label="$t('feedback.organizationVerification')">
            <el-form class="input-wrapper">
              <el-form-item :label="$t('feedback.organizationName')" prop="organizationName">
                <el-input type="text" v-model="feedbackForm.organizationName"
                          autocomplete="off"></el-input>
              </el-form-item>
              <el-form-item :label="$t('feedback.email')" prop="email">
                <el-input type="text" v-model="feedbackForm.email"
                          autocomplete="off"></el-input>
              </el-form-item>
              <el-form-item :label="$t('feedback.officeAddress')" prop="officeAddress">
                <el-input type="text" v-model="feedbackForm.officeAddress"
                          autocomplete="off"></el-input>
              </el-form-item>
              <el-form-item :label="$t('feedback.officeNumber')" prop="officeNumber">
                <el-input type="text" v-model="feedbackForm.officeNumber"
                          autocomplete="off"></el-input>
              </el-form-item>
              <el-form-item class ="bottom-form">
                <el-form-item class="file">
                  <el-upload class="el-icon-upload"></el-upload>
                  <el-button @click="goSubmit('feedbackForm')" round>{{$t('feedback.submit')}}</el-button>
                </el-form-item>
              </el-form-item>
            </el-form>
          </el-tab-pane>

          <!--Feedback section-->
          <el-tab-pane :label="$t('feedback.feedback')">
            <el-form class="input-wrapper">
              <el-form-item :label="$t('feedback.problem')" prop="problem">
                <el-input type="text"  v-model="feedbackForm.officeFeedback"
                          autocomplete="off"></el-input>
              </el-form-item>

              <el-form-item hieght = "300px" :label="$t('feedback.review')" prop="review">
                <el-input type="text" v-model="feedbackForm.review"
                          autocomplete="off"></el-input>
              </el-form-item>

              <el-form-item>
                <el-button @click="goSubmit('feedbackForm')" round>{{$t('feedback.submit')}}</el-button>
              </el-form-item>
            </el-form>
          </el-tab-pane>

          <!--Publish Activity-->
          <el-tab-pane :label="$t('feedback.publishActivity')">
            <el-form class="input-wrapper">
              <el-form-item :label="$t('feedback.organizationName')" prop="organizationName">
                <el-input type="text" v-model="feedbackForm.organizationName"
                          autocomplete="off"></el-input>
              </el-form-item>

              <el-form-item :label="$t('feedback.officeAddress')" prop="officeAddress">
                <el-input type="text" v-model="feedbackForm.officeAddress"
                          autocomplete="off"></el-input>
              </el-form-item>

              <el-form-item :label="$t('feedback.officeNumber')" prop="officeNumber">
                <el-input type="text" v-model="feedbackForm.officeNumber"
                          autocomplete="off"></el-input>
              </el-form-item>

              <el-form-item class ="bottom-form">
                <el-form-item class="file">
                  <el-upload class="el-icon-upload"></el-upload>
                  <el-button @click="goSubmit('feedbackForm')" round>{{$t('feedback.submit')}}</el-button>
                </el-form-item>
              </el-form-item>
            </el-form>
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
        organizationName: '',
        officeNumber: '',
        officeAddress: '',
        officeReview: '',
        officeFeedback:'',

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
    gap: 100px;
  }

  .ui-button {
    margin-right: 2px;
  }
}

</style>

