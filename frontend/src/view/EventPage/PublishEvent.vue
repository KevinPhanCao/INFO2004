<template>
  <div class="findEvents">
    <div class="header">
      <!--导航栏-->
      <NavigationBar :show_full_func="show_full_func" ></NavigationBar>
    </div>
    <div class="body">
      <div class="form_container">
        <el-form ref="formRef" :model="form" :rules="loginForm_rules" label-width="240px">
          <el-form-item :label="$t('event.eventName')" prop="name" :error="errorMsg.nameErrorMsg">
            <el-input v-model="form.name"></el-input>
          </el-form-item>
          <el-form-item :label="$t('event.time')" prop="time" :error="errorMsg.timeErrorMsg">
            <el-date-picker
                v-model="form.time"
                type="datetimerange"
                value-format="timestamp"
                :range-separator="$t('event.to')"
                :start-placeholder="$t('event.startTime')"
                :end-placeholder="$t('event.endTime')"

                align="right">
            </el-date-picker>
          </el-form-item>
          <el-form-item :label="$t('event.participateNum')" prop="maxSize" :error="errorMsg.maxSizeErrorMsg">
            <el-input-number v-model="form.maxSize" :min="1" :label="$t('event.descriptive')"></el-input-number>
          </el-form-item>
          <el-form-item :label="$t('event.eventLocation')" prop="location" :error="errorMsg.locationErrorMsg">
            <el-input v-model="form.location"></el-input>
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
          <el-form-item :label="$t('event.richDescription')" prop="richDescription">
            <quill-editor v-model="form.richDescription"></quill-editor>
          </el-form-item>
          <el-form-item :label="$t('event.type')" prop="category" :error="errorMsg.categoryErrorMsg">
            <el-radio v-for="(category,index) in categories" :key="index" v-model="form.category" :label="index+1">{{ category | capitalizeFirstLetter }}</el-radio>
          </el-form-item>
          <el-form-item :label="$t('event.coverImage')" prop="cover">
            <el-upload
                class="upload-demo"
                drag
                action="http://localhost:8080/event/upload-cover"
                multiple
                :on-success="handleUploadSuccess">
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
            <el-button @click="resetForm('formRef')">{{$t('event.reset')}}</el-button>
          </el-form-item>
        </el-form>
      </div>
    </div>
  </div>
</template>

<script>
import axios from 'axios';
import NavigationBar from '@/components/NavigationBar.vue';
import i18n from '@/lang';
import {getEventCategory} from "@/api/event";
import {publishEvent, updateEvent,getEvents} from "@/api/event";
import {capitalizeFirstLetter} from "@/utils/formantDate";

import 'quill/dist/quill.core.css'
import 'quill/dist/quill.snow.css'
import 'quill/dist/quill.bubble.css'
import { quillEditor  } from 'vue-quill-editor'

export default {
  mounted() {
    //获取类别
    getEventCategory().then(res => {
      if (res.code == 0) {
        console.log(res.data)
        this.categories=res.data;
      } else {
        console.log('fail')
        console.log(res)
      }
    })

    console.log(this.$route.query.eventID)
    /*如果是要更新活动,就动态读取*/
    if (this.$route.query.eventID){
      /*得到活动信息*/
      getEvents({
        eventId:this.$route.query.eventID
      }).then(res => {
        if (res.code == 0) {
          this.form.name=res.data.name
          this.form.time[0]=new Date(res.data.startTime).getTime()
          this.form.time[1]=new Date(res.data.endTime).getTime()
          this.defaultValue=[this.form.time[0],this.form.time[1]]
          this.form.description=res.data.description
          this.form.category=res.data.categoryId
          this.form.location=res.data.location
          this.form.maxSize=res.data.allowedSize
          this.form.tags=res.data.keyword.split(",")
          this.form.cover=res.data.picture
          console.log(this.form)
        } else {
          console.log('fail')
          console.log(res)
        }
      })
    }
  },
  components: {
    NavigationBar,
    quillEditor
  },
  data(){
    return {
      /*展示导航栏的内容*/
      show_full_func: true, //是否显示导航栏
      categories:[],
      defaultValue:[],
      /*表单*/
      form: {
        name: '',
        time:[],
        description:'',
        category:'',
        location:'',
        maxSize:1,
        tags:[],
        cover:'',
        richDescription: '',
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
        location:[
          {
            required: true, message:i18n.t('event.locationRequire'), trigger: 'blur'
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
        locationErrorMsg:''
      },
      inputVisible: false,
      inputValue: ''
    }
  },
  methods: {
    handleUploadSuccess(response, file) {
      console.log(response)
      // 这里应该获取后端返回的图片URL，并存储到你的表单数据中
      this.form.cover = response;

    },
    /*登录验证
     *这里不止是对rules进行校验，后端校验的内容也会出现在这里 */
    /*Submit form event (interaction with backend)*/
    onSubmit(formName) {
      // axios.post('http://localhost:8080/event/upload-richtxt', { richText: this.form.description }).then(response => {
      //   this.form.description = response.data; // 设置经过处理的富文本
      //   // 然后继续你的其他提交逻辑...
      // }).catch(error => {
      //   console.error("Error uploading rich text:", error);
      // });
      this.$refs.formRef.validate((valid) => {
            //let password = encrypt(this.loginForm.password)
            this.errorMsg.nameErrorMsg='';
            this.errorMsg.timeErrorMsg = '';
            this.errorMsg.descriptionErrorMsg='';
            this.errorMsg.categoryErrorMsg='';
            this.errorMsg.maxSizeErrorMsg='';
            if (valid) {
              console.log(this.form)
              if (this.$route.query.eventID){
                //如果是更新活动
                updateEvent({
                  id:this.$route.query.eventID,
                  name:this.form.name,
                  description:this.form.description,
                  location:this.form.location,
                  startTime:this.form.time[0],
                  endTime:this.form.time[1],
                  categoryId:this.form.category,
                  keyword:this.form.tags.toString(),
                  allowedSize:this.form.maxSize,
                  picture:this.form.cover,
                  detail:this.form.richDescription
                }).then(res => {
                  if (res.code == 0) {
                    console.log(res.data)
                    //提示成功
                    this.$alert(i18n.t('event.publishSuccess'), i18n.t('event.hint'), {
                      confirmButtonText: i18n.t('event.confirm'),
                      callback: action => {
                        /*去访问个人页面*/
                        this.$router.push({
                          path: '/information',
                          query: {
                            userId: this.$store.getters.getId
                          }
                        })
                      }
                    });

                  } else {
                    this.$alert(i18n.t('event.publishFail'), i18n.t('event.hint'), {
                      confirmButtonText: i18n.t('event.confirm'),
                    });
                  }
                })
              }else{
                console.log(this.form.cover)
                //如果不是更新活动，就创建活动
                publishEvent({
                  name:this.form.name,
                  description:this.form.description,
                  location:this.form.location,
                  startTime:this.form.time[0],
                  endTime:this.form.time[1],
                  categoryId:this.form.category,
                  keyword:this.form.tags.toString(),
                  allowedSize:this.form.maxSize,
                  picture:this.form.cover,
                  detail:this.form.richDescription
                }).then(res => {
                  if (res.code == 0) {
                    console.log(res.data)
                    //提示成功
                    this.$alert(i18n.t('event.publishSuccess'), i18n.t('event.hint'), {
                      confirmButtonText: i18n.t('event.confirm'),
                      callback: action => {
                        /*去访问个人页面*/
                        this.$router.push({
                          path: '/information',
                          query: {
                            userId: this.$store.getters.getId
                          }
                        })
                      }
                    });

                  } else {
                    this.$alert(i18n.t('event.publishFail'), i18n.t('event.hint'), {
                      confirmButtonText: i18n.t('event.confirm'),
                    });
                  }
                })
              }
            } else {
              console.log('error submit!!');
              return false;
            }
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
    },
    resetForm(formName) {
      this.$refs[formName].resetFields();
    }
  }, filters:{
    capitalizeFirstLetter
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

/deep/.ql-blank{
  min-height: 400px;
}

/deep/.ql-editor{
  min-height: 400px;
}
</style>