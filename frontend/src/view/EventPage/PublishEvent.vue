<template>
  <div class="findEvents">
    <div class="header">
      <!--导航栏-->
      <NavigationBar :show_full_func="show_full_func"></NavigationBar>
    </div>
    <div class="body">
      <div class="form_container">
        <el-form ref="form" :model="form" label-width="160px">
          <el-form-item :label="$t('event.eventName')" prop="name" :error="errorMsg.nameErrorMsg">
            <el-input v-model="form.name"></el-input>
          </el-form-item>
          <el-form-item label="活动时间" prop="time" :error="errorMsg.timeErrorMsg">
            <el-date-picker
                v-model="form.time"
                type="datetimerange"
                range-separator="至"
                start-placeholder="开始日期"
                end-placeholder="结束日期"
                align="right">
            </el-date-picker>
          </el-form-item>
          <el-form-item label="活动人数" prop="maxSize" :error="errorMsg.maxSizeErrorMsg">
            <el-input-number v-model="form.maxSize" @change="handleChange" :min="1" label="描述文字"></el-input-number>
          </el-form-item>
          <el-form-item label="活动描述" prop="description" :error="errorMsg.descriptionErrorMsg">
            <el-input
                type="textarea"
                v-model="form.description"
                placeholder="请输入内容"
                maxlength="256"
                show-word-limit>
            </el-input>
          </el-form-item>
          <el-form-item label="活动类别" prop="category" :error="errorMsg.categoryErrorMsg">
            <el-checkbox-group v-model="form.category">
              <el-checkbox label="美食/餐厅线上活动" name="type"></el-checkbox>
              <el-checkbox label="地推活动" name="type"></el-checkbox>
              <el-checkbox label="线下主题活动" name="type"></el-checkbox>
              <el-checkbox label="单纯品牌曝光" name="type"></el-checkbox>
            </el-checkbox-group>
          </el-form-item>
          <el-form-item label="封面图" prop="cover">
            <el-upload
                class="upload-demo"
                drag
                action="https://jsonplaceholder.typicode.com/posts/"
                multiple>
              <i class="el-icon-upload"></i>
              <div class="el-upload__text">将文件拖到此处，或<em>点击上传</em></div>
              <div class="el-upload__tip" slot="tip">只能上传jpg/png文件，且不超过500kb</div>
            </el-upload>
          </el-form-item>

          <el-form-item label="活动类别" prop="tags">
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
            <el-button v-else class="button-new-tag" size="small" @click="showInput">+ New Tag</el-button>
          </el-form-item>
          <el-form-item>
            <el-button type="primary" @click="onSubmit('form')">立即创建</el-button>
            <el-button>取消</el-button>
          </el-form-item>
        </el-form>
      </div>
    </div>
  </div>
</template>

<script>
import NavigationBar from '@/components/NavigationBar.vue'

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
            required: true, message: '需要设置最活动名的提示信息', trigger: 'blur'
          },
        ],
        time: [
          {
            required: true, message: '需要设置活动时间的提示信息', trigger: 'blur'
          }
        ],
        description: [
          {
            required: true, message:'需要设置活动描述的提示信息', trigger: 'blur'
          }
        ],
        maxSize:[
          {
            required: true, message: '需要设置最大人数的提示信息', trigger: 'blur'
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