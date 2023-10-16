<template>
    <div>
        <el-menu :default-active="activeIndex" class="el-menu-demo" mode="horizontal" >
            <!--网站标题-->
            <el-menu-item class="title"><img src="@/assets/images/certivide.png"> </el-menu-item>
            <!--右边的功能栏-->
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
.right {
    float: right;
}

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
.el-menu-demo {
    /*上右下左 */
    padding: 0px 50px 0px 15px;
}

/*分隔线 */

.separator {
    height: 60px;
    margin: auto 23px;
    display: flex;
    justify-content: center;
    align-items: center;
}

.separator_line {
    width: 0.1px;
    height: 35px;
    border-right: rgb(68, 68, 68) 1.5px solid;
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
}

.el-button.is-circle {
    padding: 11px;
}

/*选择品牌的下拉菜单*/
.brand_list {
    margin-left: 40px;
    height: 60px;
    line-height: 60px;
    margin-right: 30px;
    cursor: pointer;
}

/*范围菜单*/

.price_range_slider {
    width: 150px;
    margin-left: 15px;
}

.price_range_slider_container>div {
    height: 60px;
    line-height: 60px;
    float: left;
    color: white;
    font-size: 14px;
    display: flex;
    justify-content: center;
    align-items: center;
}

/*导航栏背景颜色 */
.head-nav {
    width: 100%;
    height: 60px;
    min-width: 600px;
    padding: 5px;
    background: #324057;
    color: #fff;
    border-bottom: 1px solid #1f2d3d;
}

.logo-container {
    line-height: 60px;
    min-width: 400px;
}

.logo {
    height: 50px;
    width: 50px;
    margin-right: 5px;
    vertical-align: middle;
    display: inline-block;
}

.title {
    vertical-align: middle;
    font-size: 28px;

    letter-spacing: 3px;
}

.user {
    line-height: 60px;
    text-align: right;
    float: right;
    padding-right: 10px;
}

.avatar {
    width: 40px;
    height: 40px;
    border-radius: 50%;
    vertical-align: middle;
    display: inline-block;
}

.welcome {
    display: inline-block;
    width: auto;
    vertical-align: middle;
    padding: 0 5px;
}

.name {
    line-height: 20px;
    text-align: center;
    font-size: 14px;
}

.comename {
    font-size: 12px;
}

.avatarname {
    color: #409eff;
    font-weight: bolder;
}

.username {
    cursor: pointer;
    margin-right: 5px;
}

.el-dropdown {
    color: #fff;
}

.el-menu--horizontal>.el-menu-item.is-active {
    border-bottom: none;
}
</style>
