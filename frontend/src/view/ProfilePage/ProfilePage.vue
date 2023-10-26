<template>
  <div class="screen">
    <el-header>
      <NavigationBar :show_full_func="show_full_func"></NavigationBar>
    </el-header>
    <el-container>
      <el-aside width="200px">
        <el-menu default-active="0" class="el-menu-demo" mode="vertical">
          <el-menu-item class="title" index="1" :label="$t('profile.edit')" prop="Edit">
            <a class="el-icon-edit" href="#" @click="changePage('editProfile')">{{$t('Edit')}}</a>
          </el-menu-item>

          <el-menu-item index="2" :label="$t('profile.notification')" prop="Notification" >
            <i class="el-icon-bell" @click="goNotification()">{{$t('Notification')}}</i>
          </el-menu-item>

          <el-menu-item index="3"  :label="$t('profile.activity')" prop="Activity" >
            <i class="el-icon-alarm-clock" @click="goHome()">{{$t('Activity')}}</i>
          </el-menu-item>

          <el-menu-item index="4"  :label="$t('profile.chat')" prop="Chat">
            <i class="el-icon-message" @click="goChat()">{{$t('Chat')}}</i>
          </el-menu-item>

        </el-menu>
      </el-aside>

      <el-main>
        <userProfile v-show="current_page==='userProfile'"></userProfile>
        <editProfile v-show="current_page==='editProfile'"></editProfile>
      </el-main>

    </el-container>
    <!--languages-->
    <div class="change_lang">
      <div @click="changeLang('en')"> English </div>
      <div @click="changeLang('zh')"> 简体中文 </div>
    </div>

  </div>
</template>
<script>
import i18n from '@/lang'
import NavigationBar from "../../components/NavigationBar";
import userProfile from "@/view/ProfilePage/userProfile";
import editProfile from "@/view/ProfilePage/editProfile";

export default {
  data() {
    return {
      show_extra_func: true,
      current_page: 'userProfile',
    };
  },
  components: {
    NavigationBar,
    userProfile,
    editProfile
  },
  methods: {
    changeLang(lang) {
      this.$store.commit('$_setLang', lang)
      i18n.locale = lang;
    },
    goHome() {
      this.$router.push('/home')
    },
    goNotification() {
      this.$router.push('/notification')
    },
    goChat() {
      this.$router.push('/onlineChat')
    },
    changePage(page){
      this.current_page=page
    },
  }
}
</script>

<style lang="scss" scoped>

.login_container {
  width: 100%;
  height: 100%;
  background-color: #eeeeee;
}


.change_lang {
  position: absolute;
  bottom: 60px;

  div {
    float: left;
    color: gray;
    margin-left: 20px;
    cursor: pointer;
    font-size: 0.9em;
  }
}
</style>