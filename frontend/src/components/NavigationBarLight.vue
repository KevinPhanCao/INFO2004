<template>
    <div>
        <el-menu :default-active="activeIndex" class="el-menu-demo" mode="horizontal" >
            <!--网站标题-->
            <el-menu-item class="title"><img  src="@/assets/images/certivide.png" > </el-menu-item>
            <!--右边的功能栏-->
            <el-submenu index="6" class="right">
              <template slot="title" class="multi-language-container"><img class="multi-language" src="@/assets/images/icons/multi-language.png"></template>
              <el-menu-item index="2-1">English</el-menu-item>
              <el-menu-item index="2-2">简体中文</el-menu-item>
            </el-submenu>
            <el-menu-item index="5" class="right signOut" @click="SignOut()" v-show="this.$store.getters.getLoginState">Sign
                Out</el-menu-item>
            <el-menu-item index="3" class="right Profile" @click="goProfile()"
                v-show="this.$store.getters.getLoginState">Profile</el-menu-item>
            <el-menu-item index="2" class="right signIn" @click="goSignIn()"
                v-show="!this.$store.getters.getLoginState">Sign In</el-menu-item>
            <!--el-menu-item index="1" class="right" @click="goHome()">Home</el-menu-item-->

        </el-menu>
    </div>
</template>

<script>
export default {
    props: {
        /*是否显示额外功能栏*/
        show_extra_func: Boolean,
        /*显示所有的品牌列表 */
        brand_list: Array,
        /*显示最大价格 */
        max_price: Number
    },
    data() {
        return {
            /*主页的跳转*/
            show_page: null
        };
    },
    methods: {
        /*跳转 */
        goHome() {
            this.$router.push('/home')
        },
        goSignIn() {
            this.$router.push('/signIn')
        },
        SignOut() {
            this.$confirm('Do you want to sign out?', 'Alert', {
                confirmButtonText: 'Yes',
                cancelButtonText: 'Cancel',
                dangerouslyUseHTMLString: true,
            }).then(() => {
                this.$message({
                    type: 'success',
                    message: 'Signed out'
                });
                this.$store.commit('$_removeToken');
            }).catch(() => {
                this.$message({
                    type: 'info',
                    message: 'Cancelled'
                });
            });
            //执行注销操作

        },
        goProfile() {
            this.$router.push('/profile')
        },
    }
}
</script>

<style lang="scss" scoped>

/*导航栏每个选项的间隔*/
.el-menu-demo {
  /*上右下左 */
  padding: 0px 50px 0px 15px;
}

/*导航栏下划线的颜色，ban掉以访出bug 后续可能改成紫色*/
.el-dropdown {
  color: #fff;
}
.el-menu--horizontal>.el-menu-item.is-active {
  border-bottom: none;
}

.right {
    float: right;
}

/*设置logo*/
.title{
  overflow: hidden;
  display: flex;
  justify-content: center;
  align-items: flex-start;
  flex-direction: column;
  img{
    width: auto;
    height: auto;
    max-width: 70%;
    max-height: 70%;
  }
}
/*多语言*/
.multi-language-container{
  overflow: hidden;
  display: flex;
  justify-content: center;
  align-items: flex-start;
  flex-direction: column;
}
.multi-language{
  width: auto;
  height: auto;
  max-width: 50%;
  max-height: 50%;
  margin-top: -7%;
}

</style>
