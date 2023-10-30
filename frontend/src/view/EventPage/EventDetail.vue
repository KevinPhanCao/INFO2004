<template>
  <div class="eventDetail">
    <div class="header">
      <!--导航栏-->
      <NavigationBar :show_full_func="show_full_func" @change_login_status="change_login_status"></NavigationBar>
    </div>
    <div class="body">
      <Share v-show="!hideShare" @ToHideShare="ToHideShare" :eventDetail="event"></Share>
      <!--活动的粗略信息-->
      <div class="event_container">
        <el-tabs type="card" v-model="activeName">
          <el-tab-pane :label="$t('event.info')" name="event_info">
            <div class="event_info_header card">
              <div class="event_info_header_left left">
                <img :src="event.picture">
              </div>
              <!--文本内容-->
              <div class="event_info_header_right left">
                <!--活动信息-->
                <div>
                  <h2 style="color: #e74477">{{ event._name }}</h2>
                  <!--日期-->
                  <div >
                    <i class="el-icon-date"></i>
                    &nbsp;&nbsp;{{ event.startTime | formatDateShowTime}}  {{$t('event.To')}} {{ event.endTime | formatDateShowTime}}
                  </div>
                  <!--地点-->
                  <div >
                    <i class="el-icon-map-location"></i> {{ event._location }}
                  </div>
                  <!--主办方-->
                  <div class="holder">
                    <div class="left" style="cursor: pointer">
                      <el-avatar size="medium" :src="event.publisher_avatar" @click="goInformation(event.publisher_id)"></el-avatar>
                    </div>
                    <div class="left" style="margin-left: 10px;cursor: pointer" @click="goInformation(event.publisher_id)">{{event.publisher_name}}</div>

                    <!--清空浮动-->
                    <div style="clear: both"> </div>
                  </div>
                </div>

                <!--一些按钮-->
                <div class="event_buttons">
                  <div style="color:gray; font-size: 0.8em;margin-bottom: 10px;margin-left: 5px">
                    {{$t('event.participateNum')}}：({{ event.nowNum }}/{{ event.maxNum }})
                  </div>
                  <div v-show="isLogin">
                    <!--参加活动-->
                    <el-button type="primary" class="participate" @click="joinEvent" v-show="!event.participated" style="margin-left: 0">{{$t('event.participate')}}</el-button>
                    <el-button type="info" class="participate" @click="cancelJoinEvent" v-show="event.participated" style="margin-left: 0">{{$t('event.participated')}}</el-button>
                    <!--el-button type="warning" icon="el-icon-star-off" circle></el-button-->
                    <el-button type="success" icon="el-icon-share" circle @click="ToShowShare"></el-button>
                  </div>
                  <div v-show="!isLogin">
                    <!--参加活动-->
                    <span style="font-size: 0.9em;margin-left: 4px;color: gray"> {{$t('event.loginToJoin')}}</span>
                  </div>
                </div>
              </div>
            </div>
            <div class="event_info_detail">
              <div v-html="event.richText"></div>
            </div>
          </el-tab-pane>
          <el-tab-pane :label="$t('event.statistics')" name="statistics" >
            <div class="empty_notification" v-if="event.nowNum==0">{{$t('event.noBodyJoinEvent')}}</div>
            <div class="statistics_container" v-if="event.nowNum!=0">
              <!--年龄分布-->
              <div class="age left">
                <Statistics class="statistic_age" :statistics_data="this.statistics.age"></Statistics>
              </div>

              <!--性别比例-->
              <div class="sexual  left">
                <Statistics class="statistic_sexual" :statistics_data="this.statistics.sexual" ></Statistics>
              </div>
            </div>
          </el-tab-pane>
          <!--评论-->
          <el-tab-pane :label="$t('event.comments')" name="comments">
            <div style="margin-left: 20px;margin-top: 50px">
              <Comments :messages="this.messages" :eventID="this.event_id" ></Comments>
            </div>
          </el-tab-pane>
        </el-tabs>
      </div>
    </div>
  </div>
</template>

<script>
import NavigationBar from '@/components/NavigationBar.vue';
import Share from '@/components/Share.vue'
import Statistics from "@/components/Statistics";
import Comments from "@/components/Comments";
import i18n from "@/lang";

import {getEvents} from "@/api/event";
import {findComments} from "@//api/comments";
import {hasParticipated} from "@/api/event";
import {join_event} from "@/api/event";
import {not_join_event} from "@/api/event";
import Cookies from "js-cookie";
import {formatDateShowTime} from "@/utils/formantDate";
import {sexualDistribution,ageDistribution} from "@/api/statistics";

export default {
  mounted() {
    /*判断用户是否已经登陆*/
    this.isLogin = Cookies.get('userToken');
    /* watch 如果登录了，判断用户是否参加*/

    /*得到活动id*/
    this.event_id=this.$route.query.eventID

    /*得到活动信息*/
    getEvents({
      eventId:this.event_id
    }).then(res => {
      if (res.code == 0) {
        this.event._name=res.data.name
        this.event.picture=res.data.picture
        this.event.startTime=res.data.startTime
        this.event.endTime=res.data.endTime
        this.event._location=res.data.location
        this.event.publisher_avatar=res.data.publisherAvatar
        this.event.publisher_name=res.data.publisherName
        this.event.publisher_id=res.data.publisherId
        this.event.nowNum=res.data.numParticipation
        this.event.maxNum=res.data.allowedSize
        this.event.richText=res.data.detail
      } else {
        console.log('fail')
        console.log(res)
      }
    })

    /*得到统计信息*/
    this.getStatistics()
    //年龄

    //性别


    /*得到评论信息*/
    findComments({
      id:this.event_id
    }).then(res => {
      if (res.code == 0) {
        console.log(res.data)
        this.messages=res.data
      } else {
        console.log('fail')
        console.log(res)
      }
    })
    /*得到数据统计信息*/
  },
  components: {
    Statistics,
    NavigationBar,
    Share,
    Comments
  },
  data(){
    return {
      /*展示导航栏的内容*/
      show_full_func: true, //是否显示导航栏
      hideShare:true, //是否展示分享页
      isLogin:false, //是否已登陆
      activeName:'event_info',
      event_id:'',
      event:{
        _name:'',
        startTime:'',
        picture:'',
        endTime:'',
        _location:'',
        publisher_avatar:'',
        publisher_name:'',
        publisher_id:'',
        participated:false, //是否参加了
        nowNum:'', //现在的人数
        maxNum:'', //最多有多少人
        richText:''
      },
      statistics:{
        age: {
          name: i18n.t('event.ageDistribution'),
          type: 'pie',
          color: [
          '#37A2DA',
          '#32C5E9',
          '#67E0E3',
          '#9FE6B8',
          '#FFDB5C',
          '#ff9f7f',
          '#fb7293',
          '#E062AE',
          '#E690D1',
          '#e7bcf3',
          '#9d96f5',
          '#8378EA',
          '#96BFFF'
        ],
          radius: '55%',
          center: ['40%', '40%'],
          data: [],
          emphasis: {
          itemStyle: {
            shadowBlur: 10,
                shadowOffsetX: 0,
                shadowColor: 'rgba(0, 0, 0, 0.5)',
          },
        },
          },
        sexual:{
            name:i18n.t('event.sexualDistribution'),
            type:"bar",
            xAxis:[],
            data:[],
          }
        },
      messages:[],
      /*messages:[{
        commentId:'1',
        //parentCommentID:'',
        UserName:'11',
        avatarUrl:'https://cube.elemecdn.com/3/7c/3ea6beec64369c2642b92c6726f1epng.png',
        time:'1',
        Context:'1',
      },
        {
          commentId:'2',
          //parentCommentID:'',
          UserName:'11',
          avatarUrl:'https://cube.elemecdn.com/3/7c/3ea6beec64369c2642b92c6726f1epng.png',
          time:'1',
          Context:'1',
        },
      ],*/
      avatarUrl:"https://cube.elemecdn.com/3/7c/3ea6beec64369c2642b92c6726f1epng.png"
    }
  },
  methods: {
    /*重置表单事件*/
    /*Reset form*/
    ToHideShare() {
      this.hideShare = true
    },
    ToShowShare() {
      this.hideShare = false
    },

    //更新数据统计信息
    getStatistics(){
      ageDistribution({
        eventId:this.event_id
      }).then(res => {
        if (res.code == 0) {
          this.statistics.age.data= [
            {value: res.data[0], name: '10~20'},
            {value: res.data[1], name: '20~30'},
            {value: res.data[2], name: '30~50'},
            {value: res.data[3], name:  i18n.t('event.Above50') },
          ]
        } else {
          console.log('fail')
          console.log(res)
        }
      })
      sexualDistribution({
        eventId:this.event_id
      }).then(res => {
        if (res.code == 0) {
          this.statistics.sexual.xAxis=[ i18n.t('event.Male'),i18n.t('event.Female'),i18n.t('event.Unkonwn')]
          this.statistics.sexual.data=[
            {
              value: res.data[1],
              // 设置单个柱子的样式
              itemStyle: {
                color: '#ff4760',
                shadowColor: '#ff4760',
                borderType: 'dashed',
                opacity: 0.5
              }
            },{
              value: res.data[0],
              // 设置单个柱子的样式
              itemStyle: {
                color: '#1b2da7',
                shadowColor: '#1b2da7',
                borderType: 'dashed',
                opacity: 0.5
              }
            },{
              value: res.data[2],
              // 设置单个柱子的样式
              itemStyle: {
                color: '#939393',
                shadowColor: '#939393',
                borderType: 'dashed',
                opacity: 0.5
              }
            }]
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
    /*监听导航栏的登陆状态*/
    change_login_status(){
      this.isLogin=false
    },

    /*确认参加活动*/
    joinEvent() {
      this.$confirm(i18n.t('event.confirmParticipationInThisEvent'), i18n.t('event.hint'), {
        confirmButtonText: i18n.t('event.confirm'),
        cancelButtonText: i18n.t('event.cancel'),
        type: 'warning'
      }).then(() => {
        if(this.$data.event.nowNum<this.$data.event.maxNum){
          //和后端交互
          join_event({
            eventId:this.event_id
          }).then(res => {
            if (res.code == 0) {
              console.log(res)
              this.event.participated=true
              this.$data.event.nowNum+=1
              this.getStatistics()
            } else {
              console.log('fail')
              console.log(res)
            }
          })
          //提示参加成功
          this.$message({
            type: 'success',
            message: i18n.t('event.success')
          });
        }else{
          this.$message({
            type: 'info',
            message: i18n.t('event.overCapacity')
          })
        }}).catch(() => {
        this.$message({
          type: 'info',
          message: i18n.t('event.cancelAttendent')
        });
      });
    },
    cancelJoinEvent(){
      this.$confirm(i18n.t('event.cancelParticipationInThisEvent'), i18n.t('event.hint'), {
        confirmButtonText: i18n.t('event.confirm'),
        cancelButtonText: i18n.t('event.cancel'),
        type: 'warning'
      }).then(() => {
        //和后端交互
        not_join_event({
          eventId:this.event_id
        }).then(res => {
          if (res.code == 0) {
            console.log(res)
            this.event.participated=false
            this.$data.event.nowNum-=1
            this.getStatistics()
          } else {
            console.log('fail')
            console.log(res)
          }
        })
        //前端提示
        this.$message({
          type: 'success',
          message: i18n.t('event.cancelSuccessfully')
        });
      }).catch(() => {
        this.$message({
          type: 'info',
          message: i18n.t('event.cancelOperation')
        });
      });
    }


  },
  watch: {
    'isLogin'(newValue, oldValue) {
      if (newValue) {
        console.log('开始验证用户是否参加')
        /*是否已参加活动*/
        hasParticipated({
          userId:this.$store.getters.getId,
          eventId:this.event_id
        }).then(res => {
          if (res.code == 0) {
            console.log(res.data)
            this.event.participated=res.data
          } else {
            console.log('fail')
            console.log(res)
          }
        })
      }
    },
  },
  filters:{
    formatDateShowTime
  }
}
</script>

<style lang="scss" scoped>
.left{
  float: left;
}
.card{
  box-shadow: 3px 3px 10px rgba(0, 0, 0, 0.2);
  border-radius: 4px;
  border: 1px solid rgba(255, 255, 255, 0.5);
  background-color: white;
}

.empty_notification{
  height: 100px;
  display: flex;
  justify-content: center;
  align-items: center;
  flex-direction: column;
}
.eventDetail{
  width: 100%;
  padding-bottom: 100px;
}

.body{
  width: 100%;
  display: flex;
  justify-content: center;
  align-items: center;
  flex-direction: column;
  margin-top: 30px;
}

.event_container{
  width: 80%;
}

.event_info_header{
  width: 95%;
  margin-left: 2px;
  margin-top: 2px;
  height: 300px;
  position: relative;
}
.event_info_detail{
  width: 95%;
  margin-left: 2px;
  min-height: 300px;
  margin-top: 20px;
}

.event_info_header_left{
  width: 35%;
  height: 270px;
  margin-top: 15px;
  margin-left: 20px;
  border-radius: 8px;
  //background-color: #ffc297;
  overflow: hidden;
  img{
    height: 100%;
  }
}
.event_info_header_right{
  width: 59%;
  height: 270px;
  margin-top: -7px;
  margin-left: 3%;
  border-radius: 8px;
  //background-color: #ffc297;
  overflow: hidden;
}

.holder{
  margin-top: 30px;

  div{
    line-height: 36px;
  }
}

.event_buttons{
  position: absolute;
  bottom: 30px;
}
.participate{
  min-width: 120px;
  margin-right: 20px;
}

.statistics_container{
  width: 100%;
  margin-top: 20px;
  max-height: 65vh;
  overflow: hidden;
}

.age{
  width: 60%;
}
.sexual{
  width: 30%;
}
.statistic_age{
  margin-top: 30px;
  width: 100%;
  height: 600px;
}

.statistic_sexual{
  margin-top: 30px;
  width: 100%;
  height: 480px;
}

</style>