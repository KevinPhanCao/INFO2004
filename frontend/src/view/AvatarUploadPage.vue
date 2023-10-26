  <template>
  <div class="resetPassword">
    <!-- You can place the contents for the reset password UI here -->

    <el-upload
        class="upload-demo"
        action="https://jsonplaceholder.typicode.com/posts/"
        :on-preview="handlePreview"
        :on-remove="handleRemove"
        :before-remove="beforeRemove"
        multiple
        :limit="3"
        :on-exceed="handleExceed"
        :file-list="fileList">
      <el-button size="small" type="primary">点击上传</el-button>
      <div slot="tip" class="el-upload__tip">只能上传jpg/png文件，且不超过2Mb</div>
    </el-upload>
  </div>
</template>

<script>
import {checkLength, checkPass1, checkPass2} from '@/utils/validator'
import {encrypt} from '@/utils/hashEncryption'
import jwtDecode from 'jwt-decode'
import {resetPass} from '@/api/account';

export default {
  mounted() {
    const code = jwtDecode(this.$route.query.token)
    this.form.email = code.email
  },
  data() {
    let validatePass2 = (rule, value, callback) => {
      if (!checkPass2(this.form.password, value)) {
        callback(new Error('Does not match password field.'))
      } else {
        callback()
      }
    };

    return {
      form: {
        password: ''
      },
      form_rules: {
        password: [
          {
            required: true, message: 'Password is required.', trigger: 'blur'
          },
        ]
      },
      fileList: [
        {name: 'food.jpeg', url: 'https://fuss10.elemecdn.com/3/63/4e7f3a15429bfda99bce42a18cdd1jpeg.jpeg?imageMogr2/thumbnail/360x360/format/webp/quality/100'},
        {name: 'food2.jpeg', url: 'https://fuss10.elemecdn.com/3/63/4e7f3a15429bfda99bce42a18cdd1jpeg.jpeg?imageMogr2/thumbnail/360x360/format/webp/quality/100'}
      ]
    }
  },
  methods: {
    handleRemove(file, fileList) {
      console.log(file, fileList);
    },
    handlePreview(file) {
      console.log(file);
    },
    handleExceed(files, fileList) {
      this.$message.warning(`当前限制选择 3 个文件，本次选择了 ${files.length} 个文件，共选择了 ${files.length + fileList.length} 个文件`);
    },
    beforeRemove(file, fileList) {
      return this.$confirm(`确定移除 ${ file.name }？`);
    }
  }
}
</script>

<style lang="scss" scoped>
/* Your combined styles can go here */
</style>
