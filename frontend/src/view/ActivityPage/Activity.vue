<template>
  <div class = "screen">
    <el-header>
      <NavigationBar :show_full_func="show_full_func"></NavigationBar>
    </el-header>

    <el-container>
      <el-aside width = "200px">
        <el-menu default-active="0" class="el-menu-demo" mode="vertical">

          <el-menu-item index="1" :label="$t('activity.trend')" prop="trend" >
            <i class="el-icon-share" @click="goActivityTrend()">{{$t('activity.trend')}}</i>
          </el-menu-item>

          <el-menu-item index="2" :label="$t('activity.time')" prop="time">
            <i class="el-icon-setting" @click="goActivityTime()">{{$t('activity.time')}}</i>
          </el-menu-item>

          <el-menu-item index="3" :label="$t('activity.setting')" prop="setting">
            <i class="el-icon-message" @click="goProfile()">{{$t('activity.setting')}}</i>
          </el-menu-item>
        </el-menu>
      </el-aside>
      <!--Main -->
      <el-main>

        <el-table
          :data="tableData"
          style="width: 100%">
          <el-table-column
            type="index"
            :index="indexMethod">
          </el-table-column>
          <el-table-column
            prop="date"
            label="Date"
            width="180">
          </el-table-column>
          <el-table-column
            prop="name"
            label="Name"
            width="180">
          </el-table-column>
          <el-table-column
            prop="address"
            label="Address">
          </el-table-column>
        </el-table>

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
    goActivityTrend() {
      this.$router.push('/trends')
    },
    goActivityTime() {
      this.$router.push('/schedule')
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