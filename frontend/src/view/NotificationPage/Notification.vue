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
      <el-main>
        <el-table :data="tableData">
          <el-table-column prop="date" label="Date" width="140">
          </el-table-column>
          <el-table-column prop="name" label="Name" width="120">
          </el-table-column>
          <el-table-column prop="address" label="Address">
          </el-table-column>
        </el-table>
      </el-main>
    </el-container>
  </div>
</template>

<script>

import i18n from '@/lang';
import NavigationBar from "../../components/NavigationBar";
import axios from 'axios';

export default {
  data() {
    const item = {
      date: '2016-05-02',
      name: 'Tom',
      address: 'No. 189, Grove St, Los Angeles'
    };
    return {
      tableData: Array(20).fill(item)
    }
  },
  show_full_func: true,
  editingNotification: null,

  components: {
    NavigationBar,
  },
  methods: {
    changeLang(lang) {
      this.$store.commit('$_setLang', lang)
      i18n.locale = lang;
    },
    goActivity() {
      this.$router.push('/activity')
    },
    goProfile() {
      this.$router.push('/profile')
    },
    goMessage() {
      this.$router.push('/onlineChat')
    },
  }
};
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