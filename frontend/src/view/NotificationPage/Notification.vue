<template>
  <div class = "screen">
    <el-header>
      <NavigationBar :show_full_func="show_full_func"></NavigationBar>
    </el-header>

    <el-container>
      <el-aside width = "200px">
        <el-menu default-active="0" class="el-menu-demo" mode="vertical">

          <el-menu-item index="1" :label="$t('notification.Profile')" prop="profile" >
            <i class="el-icon-avatar" @click="goProfile()">{{$t('notification.Profile')}}</i>
          </el-menu-item>

          <el-menu-item index="2" :label="$t('notification.Activity')" prop="activity">
            <i class="el-icon-setting" @click="goActivity()">{{$t('notification.Activity')}}</i>
          </el-menu-item>

          <el-menu-item index="3" :label="$t('notification.Message')" prop="message">
            <i class="el-icon-message" @click="goMessage()">{{$t('notification.Message')}}</i>
          </el-menu-item>
        </el-menu>
      </el-aside>
      <!--Main -->
      <el-main>text
      </el-main>
    </el-container>
  </div>
</template>

<script>

import i18n from '@/lang'
import NavigationBar from "../../components/NavigationBar";

export default {
  data() {
    return {
      show_extra_func: true,
    }
  },
  components: {
    NavigationBar
  },

  methods: {
    changeLang(lang) {
      this.$store.commit('$_setLang', lang)
      i18n.locale = lang;
    },
    goActivity() {
      this.$router.push('/activity')
    },
    goMessage() {
      this.$router.push('/onlineChat')
    },
    goProfile() {
      this.$router.push('/profile')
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