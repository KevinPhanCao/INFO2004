<template>
  <div class="findEvents">
    <div class="header">
      <!--导航栏-->
      <NavigationBar :show_full_func="show_full_func" @change_login_status="change_login_status"></NavigationBar>
    </div>
    <div class="body">
      <div v-show="!user_exists" class="empty_notification">
        {{$t('login.noSuchUser')}}</div>
      <div v-show="user_exists" class="body_container">
        <!--信息界面-->
        <div class="user_info">
          <!--头像信息-->
          <div class="left">
            <div class="avatar">
              <el-avatar :size="150" :src="user_info.avatar" shape="square"></el-avatar>
            </div>

          </div>
          <!--个人的信息-->
          <div class="left info_detail">
            <div>
              <!--名称-->
              <h3>
                <!--个人-->
                <div  v-show="user_info.individual" class="left">
                  <span>{{user_info.firstName}} </span>
                  <span>{{user_info.lastName}}</span>
                </div>
                <!--企业-->
                <div v-show="!user_info.individual" class="left">
                  <span><b>{{user_info.organizationName}}</b></span>
                </div>
                 <!--性别-->
                <div class="left">
                  <i class="el-icon-male sexual" v-show="user_info.sexual==2" style="color: #2865ee"></i>
                  <i class="el-icon-female sexual" v-show="user_info.sexual==1" style="color: #ec467a"></i>
                </div>

              </h3>
            </div>

            <div class="org_info" v-show="!user_info.individual">
              <div style="clear: both"></div>
              <div>
                <i class="el-icon-phone-outline"></i>
                <span>&nbsp;{{user_info.org_phone}}</span></div>
              <div>
                <i class="el-icon-location-information"></i>
                <span>&nbsp;{{user_info.org_address}}</span>
              </div>
            </div>

            <div class="follow_info">
              <div style="clear: both;"></div>
              <span>{{$t('event.followedBy')}}</span>
              <span style="margin-left: 2px">{{ follow_info.followednum }}</span>
              <span v-show="!isLogin">
                <el-button @click="goSignIn" type="info" size="mini" style="margin-left: 30px">
                  {{$t('event.FollowAfterLoggingIn')}}</el-button>
                </span>
              <span v-show="isLogin && same_user=='not_same'">
                <el-button v-show="!follow_info.followed" @click="ToFollow" type="primary" size="mini" style="margin-left: 10px" >
                  {{$t('event.Follow')}} </el-button>
                <el-button v-show="follow_info.followed" @click="CancelFollow" type="info" size="mini" style="margin-left: 10px">
                  {{$t('event.Unfollow')}}</el-button>
              </span>

            </div>
            <div>

            </div>
          </div>

        </div>
        <!--发布的活动-->
        <div v-show="isLogin" class="events_related" style="margin-top: 30px">
          <el-tabs type="border-card">
            <el-tab-pane :label="$t('event.PublishedEvents')" >

              <div style="margin-top: 30px"></div>
              <div v-show="event_info.length<=0" class="empty_notification">
                  <div>{{$t('event.noPostedEvent')}}</div>
                  <div style="margin-top: 30px">
                    <el-button type="primary" plain @click="goPublishEvents">{{$t('home.publishEvents')}}</el-button>
                  </div>
              </div>
              <div class="event_container" v-show="event_info.length>=1" v-for="event in event_info">
                <div class="event_info_header">
                  <div class="event_info_header_left left" @click="goEventDetail(event.id)" style="cursor: pointer">
                    <!--TODO-->
                    <img src="@/assets/images/event1.png">
                  </div>
                  <!--文本内容-->
                  <div class="event_info_header_right left" style="cursor: pointer">
                    <!--活动信息-->
                    <div>
                      <h2 style="color: #e74477"><span @click="goEventDetail(event.id)">{{ event.name }}</span>
                        <!--控制按钮-->
                          <el-button v-show="same_user=='same'" @click="goPublishEvent_update(event.id)" type="primary" icon="el-icon-edit" size="mini"  style="margin-left: 40px;" circle></el-button>
                          <el-button v-show="same_user=='same'" @click="deleteEvents(event.id)" type="danger" icon="el-icon-delete" size="mini" style="margin-left: 10px;" circle></el-button>
                      </h2>
                      <!--描述-->
                      <div style="margin-bottom: 20px;color: #474747;min-height: 120px" @click="goEventDetail(event.id)">
                        {{ event.description }}
                      </div>

                      <!--日期-->
                      <div >
                        <i class="el-icon-date"></i>
                        &nbsp;{{ event.startTime | formatDateShowTime}} {{$t('event.To')}} {{ event.endTime | formatDateShowTime}}
                      </div>
                      <!--地点-->
                      <div >
                        <i class="el-icon-map-location"></i> {{ event.location }}
                      </div>
                    </div>
                  </div>
                </div>
              </div>
            </el-tab-pane>
            <el-tab-pane :name="this.same_user" :label="$t('event.ParticipatingEvents')" >
              <div style="margin-top: 30px"></div>
              <div v-show="attended_event_info.length<=0" class="empty_notification">
                <div>{{$t('event.notJoinEvent')}}</div>
                <div style="margin-top: 30px">
                  <el-button type="primary" plain @click="goFindEvents">
                    {{$t('event.searchEvent')}}</el-button>
                </div>
              </div>
              <div class="event_container" v-show="attended_event_info.length>=1" v-for="event in attended_event_info">
                <div class="event_info_header">
                  <div class="event_info_header_left left"  @click="goEventDetail(event.id)" style="cursor: pointer">
                    <!--TODO-->
                    <img src="@/assets/images/event1.png">
                  </div>
                  <!--文本内容-->
                  <div class="event_info_header_right left"  @click="goEventDetail(event.id)" style="cursor: pointer">
                    <!--活动信息-->
                    <div>
                      <h2 style="color: #e74477">{{ event.name }}</h2>
                      <!--描述-->
                      <div style="margin-bottom: 20px;color: #474747;min-height: 120px">
                        {{event.description}}
                      </div>

                      <!--日期-->
                      <div >
                        <i class="el-icon-date"></i>
                        &nbsp;{{ event.startTime | formatDateShowTime}} {{$t('event.To')}}  {{ event.endTime | formatDateShowTime}}
                      </div>
                      <!--地点-->
                      <div >
                        <i class="el-icon-map-location"></i> {{ event.location }}
                      </div>
                    </div>
                  </div>
                </div>
              </div>
            </el-tab-pane>
            <el-tab-pane :name="this.same_user+'2'" :label="$t('event.RecommendedEvents')">
              <div style="margin-top: 30px"></div>
              <div v-show="preferred_event_info.length<=0" class="empty_notification">>
                {{$t('event.noRecommend')}}
              </div>
              <div class="event_container" v-show="preferred_event_info.length>=1" v-for="event in preferred_event_info">
                <div class="event_info_header">
                  <div class="event_info_header_left left">
                    <!--TODO-->
                    <img src="@/assets/images/event1.png" @click="goEventDetail(event.id)" style="cursor: pointer">
                  </div>
                  <!--文本内容-->
                  <div class="event_info_header_right left" @click="goEventDetail(event.id)" style="cursor: pointer">
                    <!--活动信息-->
                    <div>
                      <h2 style="color: #e74477" >{{ event.name }}</h2>
                      <!--描述-->
                      <div style="margin-bottom: 20px;color: #474747;min-height: 120px">
                        {{ event.description }}
                      </div>

                      <!--日期-->
                      <div >
                        <i class="el-icon-date"></i>
                        &nbsp;{{ event.startTime | formatDateShowTime}} {{$t('event.To')}} {{ event.endTime | formatDateShowTime}}
                      </div>
                      <!--地点-->
                      <div >
                        <i class="el-icon-map-location"></i> {{ event.location }}
                      </div>
                    </div>
                  </div>
                </div>
              </div>
            </el-tab-pane>
          </el-tabs>
        </div>
        <!--未登录-->
        <div v-show="!isLogin" class="events_related" style="margin-top: 30px">
          <el-tabs type="border-card">
            <el-tab-pane :label="$t('event.PublishedEvents')">

              <div style="margin-top: 30px"></div>
              <div v-show="event_info.length<=1" class="empty_notification">
                <div>{{$t('event.noPostedEvent')}}</div>
                <div style="margin-top: 30px">
                  <el-button type="primary" plain @click="goPublishEvents"> {{$t('home.publishEvents')}}</el-button>
                </div>
              </div>
              <div class="event_container" v-show="event_info.length>=1" v-for="event in event_info">
                <div class="event_info_header">
                  <div class="event_info_header_left left" @click="goEventDetail(event.id)" style="cursor: pointer">
                    <!--TODO-->
                    <img src="@/assets/images/event1.png">
                  </div>
                  <!--文本内容-->
                  <div class="event_info_header_right left" @click="goEventDetail(event.id)" style="cursor: pointer">
                    <!--活动信息-->
                    <div>
                      <h2 style="color: #e74477">{{ event.name }}
                      </h2>
                      <!--描述-->
                      <div style="margin-bottom: 20px;color: #474747;min-height: 120px">
                        {{ event.description }}
                      </div>

                      <!--日期-->
                      <div >
                        <i class="el-icon-date"></i>
                        &nbsp;{{ event.startTime | formatDateShowTime}} {{$t('event.To')}} {{ event.endTime | formatDateShowTime}}
                      </div>
                      <!--地点-->
                      <div >
                        <i class="el-icon-map-location"></i> {{ event.location }}
                      </div>
                    </div>
                  </div>
                </div>
              </div>
            </el-tab-pane>
          </el-tabs>
        </div>
      </div>
    </div>
  </div>
</template>

<script>
import i18n from "@/lang";

import NavigationBar from '@/components/NavigationBar.vue'
import {follow} from "@/api/account";
import {removeFollow} from "@/api/account";
import {getUserInfo} from "@/api/account";
import {followedNum, isFollowed} from "../../api/account";
import {findEventsById, myEvents, recommendEvents} from "@/api/event";
import {formatDateShowTime} from "@/utils/formantDate";
import Cookies from "js-cookie";
import {delEvents} from "../../api/event";

export default {
  mounted() {
    /*判断用户是否已经登陆*/
    this.isLogin = Cookies.get('userToken');

    console.log(this.$store.getters.getId)
    console.log(this.$route.query.userId )

    /*查询用户的个人信息*/
    getUserInfo({
      userId:this.$route.query.userId
    }).then(res => {
      if (res.code == 0) {
        console.log(res.data)
        this.user_info=res.data

        /*用户存在*/
        this.user_exists=true
        /*查询是否是同一人*/
        if(this.$store.getters.getId == this.$route.query.userId ){
          console.log('same')
          this.same_user='same'

          /*查询我参加的活动*/
          this.refreshMyEvents()
          /*查询推荐活动*/
          this.refreshRecommendEvents()
        }
        else {
          /*标记为不是一个人*/
          this.same_user='not_same'
          /*查询是否被关注了*/
          isFollowed({
            followedId:this.$route.query.userId
          }).then(res => {
            if (res.code == 0) {
              console.log(res.data)
              this.follow_info.followed=res.data
            }
            else {
              console.log('fail')
              console.log(res)
            }
          })
        }

        /*查询被关注的数量*/
        followedNum({
          userId:this.$route.query.userId
        }).then(res => {
          if (res.code == 0) {
            this.follow_info.followednum=res.data
          }
          else {
            console.log('fail')
            console.log(res)
          }
        })

        /*查询发布的活动*/
        findEventsById({
          publisherId:this.$route.query.userId
        }).then(res => {
          if (res.code == 0) {
            console.log(res.data)
            this.event_info=res.data
          }
          else {
            console.log('fail')
            console.log(res)
          }
        })

      } else {
        console.log('fail')
        console.log(res)
      }
    })

  },
  components: {
    NavigationBar
  },
  data(){
    return {
      /*展示导航栏的内容*/
      show_full_func: true,
      isLogin:false, //用户是否登录
      user_exists:false, //用户是否存在
      same_user:'', //是否为同一用户

      follow_info:{
        followed:false, //是否已经关注该人了
        followednum:0 //被关注量
      },
      user_info:{
        /*firstName:"firstName",
        lastName:"lastName",
        avatarUrl:"https://cube.elemecdn.com/3/7c/3ea6beec64369c2642b92c6726f1epng.png",
        sexual:0, //0女1男
        org_name:'ORG Name',
        org_address:'org address',
        org_phone:'org phone',
        individual:true,*/
      },
      event_info:[],
      attended_event_info:[],
      preferred_event_info:[],
    }
  },
  methods: {
    /*监听导航栏的登陆状态*/
    change_login_status(){
      this.isLogin=false
    },
    ToFollow(){
      follow({
        followedId:this.$route.query.userId
      }).then(res => {
        if (res.code == 0) {
          this.follow_info.followed=true
          this.follow_info.followednum+=1
        } else {
          console.log('fail')
          console.log(res)
        }
      })
    },
    CancelFollow() {
      removeFollow({
        followedId: this.$route.query.userId
      }).then(res => {
        if (res.code == 0) {
          this.follow_info.followed = false
          this.follow_info.followednum-=1
        } else {
          console.log('fail')
          console.log(res)
        }
      })
    },
    /*refreshTabs(tab){
      let event_id=tab.$el.id
      if (event_id.endsWith("same")){
        console.log("same")
      }else if(event_id.endsWith("same2")) {
        console.log("same2")
        this.refreshRecommendEvents()
        }
      },*/
    refreshMyEvents(){
      myEvents().then(res => {
        if (res.code == 0) {
          console.log(res.data)
          this.attended_event_info=res.data
        }
        else {
          console.log('fail')
          console.log(res)
        }
      })
    },

    refreshRecommendEvents(){
      console.log('refreshRecommendEvents')
      recommendEvents().then(res => {
        if (res.code == 0) {
          console.log(res.data)
          this.preferred_event_info=res.data
        }
        else {
          console.log('fail')
          console.log(res)
        }
      })
    },

    deleteEvents(eventID){
      this.$confirm( i18n.t('event.deleteEvent') , i18n.t('event.hint'), {
        confirmButtonText: i18n.t('event.confirm'),
        cancelButtonText:  i18n.t('event.cancel'),
        type: 'warning'
      }).then(() => {
        //删除活动
        delEvents({
          id:eventID
        }).then(res => {
          if (res.code == 0) {
            location.reload();
          }
          else {
            console.log('fail')
            console.log(res)
          }
        })
        this.$message({
          type: 'success',
          message: i18n.t('event.Deleted')
        });
      }).catch(() => {
        this.$message({
          type: 'info',
          message: i18n.t('event.CancelDeletion')
        });
      });

    },
    goSignIn(){
      this.$router.push('/login')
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

    //去发布活动页面
    goPublishEvents(){
      this.$router.push('/publishEvent')
    },
    goPublishEvent_update(eventID){
      this.$router.push({
        path: '/publishEvent',
        query: {
          eventID: eventID.toString()
        }
      })
    },

    //去搜索活动页
    goFindEvents(){
      this.$router.push({
        path: '/findEvents',
      })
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
  cursor: pointer;
  background-color: white;
}

.body{
  width: 100%;
  display: flex;
  justify-content: center;
  align-items: center;
  flex-direction: column;
  margin-top: 50px;
}

.body_container{
  width: 80%;
  //background-color: #e74c3c;

}

.empty_notification{
  height: 100px;
  color: #525252;
  display: flex;
  justify-content: center;
  align-items: center;
  flex-direction: column;
}
.user_info{
  width: 100%;
  //background-color: #2865ee;
  margin-top: 50px;
  height: 150px;
  border-width: 0 1px;
  background: #F5F7FA;
}

.avatar{
  margin-top: -40px;
  margin-left: 30px;
}

.sexual{
  margin-left: 10px;
  font-size: 0.8em;
}
.events_related{
  width: 100%;
  min-height: 30vh;
}
.info_detail{
  margin-left: 50px;
}
.follow_info{
  color: #525252;
}
.org_info{
  margin-top: -15px;
  margin-bottom: 15px;
  font-size: 0.8em;
}

/*活动信息*/
.event_container{
  width: 80%;
  margin-bottom: 20px;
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
  background-color: #dbd9d9;
  margin-top: 20px;
}

.event_info_header_left{
  width: 35%;
  height: 230px;
  margin-top: 15px;
  margin-left: 50px;
  border-radius: 8px;
  //background-color: #ffc297;
  overflow: hidden;
  img{
    height: 100%;
  }
}
.event_info_header_right{
  width: 30vw;
  height: 230px;
  margin-top: -7px;
  margin-left: 4vw;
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

/deep/ #tab-not_same{
  display: none;
}

/deep/ #tab-not_same2{
display: none;
}
</style>