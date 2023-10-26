<template>
  <div class="findEvents">
    <div class="header">
      <!--导航栏-->
      <NavigationBar :show_full_func="show_full_func"></NavigationBar>
    </div>
    <div class="body">
      <div class="form_container">
        <el-form ref="form" :model="form" label-width="240px">
          <el-form-item :label="$t('event.eventName')" prop="name" :error="errorMsg.nameErrorMsg">
            <el-input v-model="form.name"></el-input>
          </el-form-item>
          <el-form-item :label="$t('event.time')" prop="time" :error="errorMsg.timeErrorMsg">
            <el-date-picker
                v-model="form.time"
                type="datetimerange"
                :range-separator="$t('event.to')"
                :start-placeholder="$t('event.startTime')"
                :end-placeholder="$t('event.endTime')"
                align="right">
            </el-date-picker>
          </el-form-item>
          <el-form-item :label="$t('event.participateNum')" prop="maxSize" :error="errorMsg.maxSizeErrorMsg">
            <el-input-number v-model="form.maxSize" @change="handleChange" :min="1" :label="$t('event.descriptive')"></el-input-number>
          </el-form-item>
          <el-form-item :label="$t('event.descripition')" prop="description" :error="errorMsg.descriptionErrorMsg">
            <el-input
                type="textarea"
                v-model="form.description"
                :placeholder="$t('event.inputContent')"
                maxlength="256"
                show-word-limit>
            </el-input>
          </el-form-item>
          <el-form-item :label="$t('event.type')" prop="category" :error="errorMsg.categoryErrorMsg">
            <el-checkbox-group v-model="form.category">
              <el-checkbox label="美食/餐厅线上活动" name="type"></el-checkbox>
              <el-checkbox label="地推活动" name="type"></el-checkbox>
              <el-checkbox label="线下主题活动" name="type"></el-checkbox>
              <el-checkbox label="单纯品牌曝光" name="type"></el-checkbox>
            </el-checkbox-group>
          </el-form-item>
          <el-form-item :label="$t('event.coverImage')" prop="cover">
            <el-upload
                class="upload-demo"
                drag
                action="https://jsonplaceholder.typicode.com/posts/"
                multiple>
              <i class="el-icon-upload"></i>
              <div class="el-upload__text">{{$t('event.dragFiles')}}<em>{{$t('event.upload')}}</em></div>
              <div class="el-upload__tip" slot="tip">{{$t('event.onlyJpg')}}</div>
            </el-upload>
          </el-form-item>

          <el-form-item :label="$t('event.keyWords')" prop="tags">
            <el-tag
                :key="tag"
                v-for="tag in form.tags"
                closable
                :disable-transitions="false"
                @close="handleClose(tag)">
              {{tag}}
            </el-tag>
            <el-input
                class="input-new-tag"
                v-if="inputVisible"
                v-model="inputValue"
                ref="saveTagInput"
                size="small"
                @keyup.enter.native="handleInputConfirm"
                @blur="handleInputConfirm"
            >
            </el-input>
            <el-button v-else class="button-new-tag" size="small" @click="showInput">+ {{$t('event.newTag')}}</el-button>
          </el-form-item>
          <el-form-item>
            <el-button type="primary" @click="onSubmit('form')">{{$t('event.publish')}}</el-button>
            <el-button>{{$t('event.reset')}}</el-button>
          </el-form-item>
        </el-form>
      </div>
    </div>
  </div>
</template>

<script>
import NavigationBar from '@/components/NavigationBar.vue';
import i18n from '@/lang';

export default {
  mounted() {
  },
  components: {
    NavigationBar
  },
  data(){
    return {
      /*展示导航栏的内容*/
      show_full_func: true, //是否显示导航栏
      /*表单*/
      form: {
        name: '',
        time:'',
        description:'',
        category:'',
        maxSize:1,
        tags:[],
        cover:'',
      },
      // 表单验证规则对象
      /*form validation rules*/
      loginForm_rules: {
        name: [
          {
            required: true, message:i18n.t('event.nameRequire'), trigger: 'blur'
          },
        ],
        time: [
          {
            required: true, message:i18n.t('event.timeRequire'), trigger: 'blur'
          }
        ],
        description: [
          {
            required: true, message:i18n.t('event.descriptionRequire'), trigger: 'blur'
          }
        ],
        maxSize:[
          {
            required: true, message:i18n.t('event.numRequire'), trigger: 'blur'
          }
        ],
      },

      /*报错信息*/
      errorMsg:{
        nameErrorMsg: '',
        timeErrorMsg:'',
        descriptionErrorMsg:'',
        maxSizeErrorMsg:'',
        categoryErrorMsg:'',
      },
      inputVisible: false,
      inputValue: ''
    }
  },
  methods: {
    /*登录验证
     *这里不止是对rules进行校验，后端校验的内容也会出现在这里 */
    /*Submit form event (interaction with backend)*/
    onSubmit(formName) {
      this.$refs.loginFormRef.validate((valid) => {
            //let password = encrypt(this.loginForm.password)
            this.errorMsg.nameErrorMsg='',
            this.errorMsg.timeErrorMsg = ''
            this.errorMsg.descriptionErrorMsg=''
            this.errorMsg.categoryErrorMsg=''
            this.errorMsg.maxSizeErrorMsg=''
            /*if (valid) {
              submitLogin({
              }).then(res => {
                if (res.code == 0) {
                  ;
                } else {
                  ;
                }
              })
            } else {
              console.log('error submit!!');
              return false;
            }*/
          }
      );
    },
    handleClose(tag) {
      this.form.tags.splice(this.form.tags.indexOf(tag), 1);
    },

    showInput() {
      this.inputVisible = true;
      this.$nextTick(_ => {
        this.$refs.saveTagInput.$refs.input.focus();
      });
    },

    handleInputConfirm() {
      let inputValue = this.inputValue;
      if (inputValue) {
        this.form.tags.push(inputValue);
      }
      this.inputVisible = false;
      this.inputValue = '';
    }
  }
}
</script>

<style lang="scss" scoped>
.body{
  width: 100%;
  display: flex;
  justify-content: center;
  align-items: center;
  flex-direction: column;
  margin-top: 50px;
}

.form_container{
  width: 70%;
}
</style>