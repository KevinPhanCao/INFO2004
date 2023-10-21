<template>
    <div>
        <el-menu :default-active="activeIndex" class="el-menu-demo" mode="horizontal" >
            <!--网站标题-->
            <el-menu-item class="title"><img  src="@/assets/images/certivide.png" > </el-menu-item>
            <!--右边的功能栏-->
            <!--多语言-->
            <el-submenu index="6" class="right">
              <template slot="title" class="multi-language-container"><img class="multi-language" src="@/assets/images/icons/multi-language.png"></template>
              <el-menu-item index="6-1" @click="changeLang('en')">English</el-menu-item>
              <el-menu-item index="6-2" @click="changeLang('zh')">简体中文</el-menu-item>
            </el-submenu>
            <!--登出-->
            <el-menu-item index="5" class="right signOut" @click="SignOut()" v-show="this.$store.getters.getLoginState">{{$t('navigation.signOut')}}
            </el-menu-item>
            <!--个人中心-->
            <el-menu-item index="3" class="right Profile" @click="goProfile()"
                v-show="this.$store.getters.getLoginState">{{$t('navigation.profile')}}</el-menu-item>
            <!--登录-->
            <el-menu-item index="2" class="right signIn" @click="goSignIn()"
                v-show="!this.$store.getters.getLoginState">{{$t('navigation.signIn')}}</el-menu-item>
            <!--主页-->
            <el-menu-item index="1" class="right" @click="goHome()" v-show="show_full_func">{{$t('navigation.home')}}</el-menu-item>
            <!--搜索框-->
            <div class="right search_bar" v-show="show_full_func">
              <el-form ref="form" :model="form" label-width="0px">
                <el-form-item>
                  <el-input v-model="form.eventKeyWord" :placeholder="$t('navigation.searchEvents')"></el-input>
                </el-form-item>
                <el-button icon="el-icon-search" circle class="search_button" @click="searchByTitle('form')">
                </el-button>
              </el-form>
            </div>
        </el-menu>
    </div>
</template>

<script>
import i18n from "@/lang";

export default {
    props: {
        /*是否显示额外功能栏*/
        show_full_func: Boolean,
    },
    data() {
        return {
          /*主页的跳转*/
          show_page: null,
          form: {
            eventKeyWord: '',
          },
        };
    },
    methods: {
      changeLang(lang){
        this.$store.commit('$_setLang', lang)
        i18n.locale=lang;
      },
        /*跳转 */
        goHome() {
            this.$router.push('/home')
        },
        goSignIn() {
            this.$router.push('/login')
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

/*搜索框 */
.search_bar {
  height: 60px;
  line-height: 60px;
}
.el-form-item {
  margin: 0px;
  display: inline-block;
}
/*搜索按钮*/
.search_button {
  margin-left: 9px;
  margin-right: 10px;
}
.el-button.is-circle {
  padding: 11px;
}

</style>
