<template>
  <div class="findEvents">
    <div class="header">
      <!--导航栏-->
      <NavigationBar :show_full_func="show_full_func" :show_search="show_search"></NavigationBar>
    </div>
    <div class="body">
      <!--查询页面-->
      <div class="searchArea">
          <el-form ref="eventForm" :model="eventForm" label-width="100px" class="searchForm">
            <!--搜索框-->
            <el-form-item label="Keywords" prop="keywords">
              <el-input v-model="eventForm.keywords"  ></el-input>
            </el-form-item>

            <el-collapse-transition>
              <div v-show="show3">
              <el-form-item :label="$t('event.time')">
                <el-col :span="11">
                  <el-form-item prop="startDate">
                    <el-date-picker type="date" :placeholder="$t('event.startTime')" value-format="timestamp" v-model="eventForm.startDate" style="width: 100%;"></el-date-picker>
                  </el-form-item>
                </el-col>
                <el-col class="line" :span="1">-</el-col>
                <el-col :span="11">
                  <el-form-item prop="endDate">
                    <el-date-picker type="date" :placeholder="$t('event.endTime')" value-format="timestamp" v-model="eventForm.endDate" style="width: 100%;"></el-date-picker>
                  </el-form-item>
                </el-col>
              </el-form-item>
              <el-form-item :label="$t('event.type')" prop="category">
                <el-checkbox-group v-model="eventForm.category">
                  <el-checkbox label="美食/餐厅线上活动" name="category"></el-checkbox>
                  <el-checkbox label="地推活动" name="category"></el-checkbox>
                  <el-checkbox label="线下主题活动" name="category"></el-checkbox>
                  <el-checkbox label="单纯品牌曝光" name="category"></el-checkbox>
                </el-checkbox-group>
              </el-form-item>
              <!--el-form-item :label="$t('event.location')" prop="location">
                <el-checkbox-group v-model="eventForm.location">
                  <el-checkbox label="美食/餐厅线上活动" name="location"></el-checkbox>
                  <el-checkbox label="地推活动" name="location"></el-checkbox>
                </el-checkbox-group>
              </el-form-item-->
              </div>
            </el-collapse-transition>
            <el-form-item>
              <el-button  type="primary" @click="findEvents">Advanced Search</el-button>
              <el-button  @click="resetForm('eventForm')">Reset</el-button>
            </el-form-item>
          </el-form>
        <div @click="show3 = !show3" class="moreOption">
          <span v-show="!show3">
          <i class="el-icon-caret-bottom moreOption_button"></i>
          </span>
          <span v-show="show3">
          <i class="el-icon-caret-top moreOption_button"></i>
          </span>

        </div>

      </div>
      <!--结果页面-->
      <div class="searchResult">
        <!--有多少条结果-->
        <div class="searchResult_text">
          {{$t('event.find')}} {{ events.length }} {{$t('event.results')}}
        </div>
        <!--容器-->
        <div class="searchResult_cards">
          <div v-for="(event,index) in events" :key="index" class="TrendingEvents_item card">
            <!--图片-->
            <div class="TrendingEvents_item_img" @click="goEventDetail(event.id)" style="cursor: pointer;">
              <img src="@/assets/images/event1.png">
            </div>
            <!--标题-->
            <div class="TrendingEvents_item_txt TrendingEvents_item_txt_title" @click="goEventDetail(event.id)" style="cursor: pointer;">
              {{ event.name }}
            </div>

            <!--说明-->
            <div class="TrendingEvents_item_txt TrendingEvents_item_txt_text" @click="goEventDetail(event.id)" style="cursor: pointer;min-height: 80px;max-height: 100px;overflow: hidden">
              {{event.description}}
            </div>
            <!--日期-->
            <div class="TrendingEvents_item_txt TrendingEvents_item_txt_date">
              <i class="el-icon-date"></i>
              &nbsp;{{ event.startTime }}
            </div>
            <!--地点-->
            <div class="TrendingEvents_item_txt TrendingEvents_item_txt_info">
              <i class="el-icon-map-location"></i> <b>{{event.location}}</b>
            </div>
            <!--发布者-->
            <div class="event_publisher" style="cursor: pointer;">
              <div class="left event_publisher_avatar" @click="goInformation('TODO')">
                <img src="@/assets/images/event1.png">
              </div>
              <div class="left event_publisher_name"  @click="goInformation('TODO')">
                User Name
              </div>
            </div>
          </div>
        </div>
      </div>
    </div>
  </div>
</template>

<script>
import NavigationBar from '@/components/NavigationBar.vue'
import {toFindEvents} from "@/api/event";

export default {
  mounted() {
    /*如果传来了活动，那就查询活动*/
    this.eventForm.keywords=this.$route.query.keywords
    toFindEvents({
      "searchWords":this.eventForm.keywords
    }).then(res => {
      if (res.code == 0) {
        console.log(res.data)
        this.events=res.data;
      } else {
        console.log('fail')
        console.log(res)
      }
    })
    //向后端请求参数的代码
  },
  components: {
    NavigationBar
  },
  data(){
    return {
      /*展示导航栏的内容*/
      show_full_func: true, //是否显示导航栏
      show_search:false,//是否显示额外搜索框
      show3: false,
      eventForm:{
        keywords:'',
        category:[],
        startDate:'',
        endDate:'',
        location:[]
      },
      events:[]
    }
  },
  methods: {
    /*重置表单事件*/
    /*Reset form*/
    resetForm(formName) {
      this.$refs[formName].resetFields();
    },
    findEvents(){
      toFindEvents({
        "starTime":this.eventForm.startDate,
        "endTime":this.eventForm.endDate,
        "categoryls":this.eventForm.category,
        "searchWords":this.eventForm.keywords
      }).then(res => {
        if (res.code == 0) {
          console.log(res.data)
          this.events=res.data;
        } else {
          console.log('fail')
          console.log(res)
        }
      })
    },
    /*去访问个人页面*/
    goInformation(user_id){
      this.$router.push({
        path: '/information',
        query: {
          userId: user_id
        }
      })
    },

    //跳到活动详情页面
    goEventDetail(eventID){
      this.$router.push({
        path: '/event',
        query: {
          eventID: eventID.toString()
        }
      }).then(() => {
        window.scrollTo(0, 0);
      });
    },
  }
}
</script>

<style lang="scss" scoped>
.left{
  float: left;
}
.card{
  box-shadow: 3px 3px 10px rgba(0, 0, 0, 0.2);
  border-radius: 8px;
  border: 1px solid rgba(255, 255, 255, 0.5);
  background-color: white;
  margin-bottom: 40px;
}

.findEvents{
  width: 100%;
  padding-bottom: 100px;
}

.body{
  width: 100%;
  display: flex;
  justify-content: center;
  align-items: center;
  flex-direction: column;
  //background-image: url("~@/assets/images/EventPage/eventBg.png");
  //background-size: 100%;
  //background-repeat: no-repeat;
}

.searchArea{
  width: 80%;
  padding: 0;
  margin-top: 30px;
  border: 1px solid #ebebeb;
  border-radius: 3px;
  transition: .2s;
  background-color: white;

}

.searchForm{
  width: 80%;
  padding-left: 50px;
  padding-top: 50px;
}

.line{
  display: flex;
  justify-content: center;
  align-items: center;
  flex-direction: column;
}

.moreOption{
  width: 100%;
  display: flex;
  justify-content: center;
  align-items: center;
  flex-direction: column;
  padding-bottom: 15px;
}

.moreOption_button{
  color: #2865ee;
  cursor: pointer;
}

.searchResult{
  margin-top: 40px;
  height: 500px;
  width: 85%;
}

.searchResult_text{
  color: #525252;
  font-size: 0.9em;
  margin-left: 3%;
}
.searchResult_cards{
  margin-top: 10px;
}

.TrendingEvents_container{
  display: flex;
  justify-content: center;
  align-items: center;
  flex-direction: row;
}

.TrendingEvents_item{
  float: left;
  width: 21%;
  height: 490px;
  margin-left: 3%;
  margin-top: 10px;
  overflow: hidden;
}

.TrendingEvents_item_img{
  width: 100%;
  height:40%;
  overflow: hidden;
  border-radius: 5px;
  img{
    height: 100%;
  }
}
.TrendingEvents_item_txt{
  width: 90%;
  margin: 0 auto;
  margin-top: 5px;
  font-size: 0.8em;
  color: #575757;
}
.TrendingEvents_item_txt_title{
  color: #ec467a;
  font-weight: bold;
  margin-top: 20px;
  font-size: 1em;
  max-height: 25px;
}

.event_publisher{
  width: 90%;
  margin: 0 auto;
  margin-top: 20px;
  padding-top: 15px;
  height: 50px;
  text-align: center;
  border-top: 1px dashed #666;
}

.event_publisher_avatar{
  width: 55px;
  height:55px;
  border-radius:50%;
  background-color: yellow;
  overflow: hidden;
}
.event_publisher_name{
  margin-left: 18px;
  line-height: 50px;
  text-align: center;
  font-weight: bolder;
  color: #3d3d3d;
}
</style>