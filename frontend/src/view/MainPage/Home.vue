<template>
<div class="home">
  <!--header-->
  <div class="header">
    <!--导航栏-->
    <NavigationBarLight></NavigationBarLight>
    <!--背景图-->
    <div class="header_img"></div>
    <!--标题区域-->
    <div class="title">
      <!--主标题-->
      <div class="main_title">
       <img src="@/assets/images/certivide-white.png" alt="web logo">
      </div >
      <!--副标题-->
      <div class="sub_title">Navigate the Campus, Explore Endless Event Delights, All in Your Hands!</div>
    </div>
    <!--搜索框区域-->
    <div class="search_bar">
      <el-form ref="form" :model="searchForm" label-width="0px">
        <el-form-item>
          <el-input v-model="searchForm.event" placeholder="Enter your interests, activity category, location... and press Enter to search."></el-input>
        </el-form-item>
        <!--搜索按钮-->
        <!--el-button icon="el-icon-search" circle class="search_button" @click="searchByTitle('form')">
        </el-button-->
      </el-form>
    </div>
  </div>
  <!--body-->
  <div class="body">
    <!--热门活动-->
    <div class="body_block">
      <h2 class="body_block_title">Featured and Trending Events</h2>
      <el-carousel indicator-position="outside" >
        <el-carousel-item v-for="item in 4" :key="item" class="TrendingEvents_container">
          <!--艺术类-->
          <div v-for="index in 4" class="TrendingEvents_item card">
            <!--图片-->
            <div class="TrendingEvents_item_img">
              <img src="@/assets/images/event1.png">
            </div>
            <!--标题-->
            <div class="TrendingEvents_item_txt TrendingEvents_item_txt_title">The Opera Gala Concert</div>

            <!--说明-->
            <div class="TrendingEvents_item_txt TrendingEvents_item_txt_text" >
              Leave the crowds behind as you enter the Sydney Opera House, then settle back for an evening of opera’s most beautiful music, at the Opera Gala Concert. Make this your most glamorous New Year ever.
            </div>
            <!--日期-->
            <div class="TrendingEvents_item_txt TrendingEvents_item_txt_date">
              31 DECEMBER 2023
            </div>
            <!--地点-->
            <div class="TrendingEvents_item_txt TrendingEvents_item_txt_info">
              <b>SYDNEY OPERA HOUSE</b>
            </div>
          </div>
          <!--音乐类-->
          <!--学术类-->
        </el-carousel-item>
      </el-carousel>
    </div>
    <!--分割线-->
    <!--div class="body_block img_hr">
      <img src="@/assets/images/HomePage/hr.png">
    </div-->
    <!--最新活动-->
    <div class="body_block">
        <h2 class="body_block_title">Latest Events
        <img class="latest_events_title_img" src="@/assets/images/icons/refresh.png">
        </h2>

      <!--贴图页-->
      <div class="latest_events">
        <div class="latest_events_img left">
          <img src="@/assets/images/HomePage/latest_events.png">
        </div>
        <!--内容页-->
        <div class="latest_events_context left">
          <el-collapse v-model="activeName" accordion>
            <el-collapse-item title="音乐" name="1">
              <div v-for="index in 3" class="latest_events_contexts_item">
                <!--标题-->
                <div class="TrendingEvents_item_txt TrendingEvents_item_txt_title">The Opera Gala Concert</div>
                <!--说明-->
                <div class="TrendingEvents_item_txt TrendingEvents_item_txt_text" >
                  Leave the crowds behind as you enter the Sydney Opera House, then settle back for an evening of opera’s most beautiful music, at the Opera Gala Concert. Make this your most glamorous New Year ever.
                </div>
                <!--日期-->
                <div class="TrendingEvents_item_txt TrendingEvents_item_txt_date">
                  31 DECEMBER 2023
                </div>
                <!--地点-->
                <div class="TrendingEvents_item_txt TrendingEvents_item_txt_info">
                  <b>SYDNEY OPERA HOUSE</b>
                </div>
              </div>
            </el-collapse-item>
            <el-collapse-item title="美术" name="2">
              <div v-for="index in 3" class="latest_events_contexts_item">
                <!--标题-->
                <div class="TrendingEvents_item_txt TrendingEvents_item_txt_title">The Opera Gala Concert</div>
                <!--说明-->
                <div class="TrendingEvents_item_txt TrendingEvents_item_txt_text" >
                  Leave the crowds behind as you enter the Sydney Opera House, then settle back for an evening of opera’s most beautiful music, at the Opera Gala Concert. Make this your most glamorous New Year ever.
                </div>
                <!--日期-->
                <div class="TrendingEvents_item_txt TrendingEvents_item_txt_date">
                  31 DECEMBER 2023
                </div>
                <!--地点-->
                <div class="TrendingEvents_item_txt TrendingEvents_item_txt_info">
                  <b>SYDNEY OPERA HOUSE</b>
                </div>
              </div>
            </el-collapse-item>
            <el-collapse-item title="体育" name="3">
              <div v-for="index in 3" class="latest_events_contexts_item">
                <!--标题-->
                <div class="TrendingEvents_item_txt TrendingEvents_item_txt_title">The Opera Gala Concert</div>
                <!--说明-->
                <div class="TrendingEvents_item_txt TrendingEvents_item_txt_text" >
                  Leave the crowds behind as you enter the Sydney Opera House, then settle back for an evening of opera’s most beautiful music, at the Opera Gala Concert. Make this your most glamorous New Year ever.
                </div>
                <!--日期-->
                <div class="TrendingEvents_item_txt TrendingEvents_item_txt_date">
                  31 DECEMBER 2023
                </div>
                <!--地点-->
                <div class="TrendingEvents_item_txt TrendingEvents_item_txt_info">
                  <b>SYDNEY OPERA HOUSE</b>
                </div>
              </div>
            </el-collapse-item>
            <el-collapse-item title="教育" name="4">
              <div v-for="index in 3" class="latest_events_contexts_item">
                <!--标题-->
                <div class="TrendingEvents_item_txt TrendingEvents_item_txt_title">The Opera Gala Concert</div>
                <!--说明-->
                <div class="TrendingEvents_item_txt TrendingEvents_item_txt_text" >
                  Leave the crowds behind as you enter the Sydney Opera House, then settle back for an evening of opera’s most beautiful music, at the Opera Gala Concert. Make this your most glamorous New Year ever.
                </div>
                <!--日期-->
                <div class="TrendingEvents_item_txt TrendingEvents_item_txt_date">
                  31 DECEMBER 2023
                </div>
                <!--地点-->
                <div class="TrendingEvents_item_txt TrendingEvents_item_txt_info">
                  <b>SYDNEY OPERA HOUSE</b>
                </div>
              </div>
            </el-collapse-item>
          </el-collapse>
        </div>
      </div>


    </div>
    <!--发布活动-->
    <div class="body_block">
      <h2 class="body_block_title">Publish Events</h2>
      <div  class="publish_events">
        <div class="publish_events_guide left">
          <!--新人向导-->
          <div class="publish_events_guide_article card left">
            <!--图片-->
            <div class="publish_events_guide_article_img">
              <img src="@/assets/images/HomePage/new_user_guide.jpg">
            </div>
            <!--标题-->
            <div class="TrendingEvents_item_txt TrendingEvents_item_txt_title">New User Guide</div>

            <!--说明-->
            <div class="TrendingEvents_item_txt TrendingEvents_item_txt_text" >
              New to the Website? First-time event posting?
              If you're unfamiliar with the process or requirements, please click here to access our guide for assistance.
            </div>

          </div>
          <!--机构认证-->
          <div class="publish_events_guide_article card left">
            <!--图片-->
            <div class="publish_events_guide_article_img">
              <img src="@/assets/images/HomePage/organization_identity.jpg">
            </div>
            <!--标题-->
            <div class="TrendingEvents_item_txt TrendingEvents_item_txt_title">Organization Identity</div>

            <!--说明-->
            <div class="TrendingEvents_item_txt TrendingEvents_item_txt_text" >
              If you are representing an organization and need to authenticate your institutional identity while publishing an event, please select this option.
            </div>

          </div>
        </div>
        <!--发布活动-->
        <div class="publish_events_button left">
          <div>Publish Your Event</div>
        </div>
      </div>

    </div>
  </div>
  <!--header-->
  <div class="footer">
    <!--信息-->
    <div class="footer_list">
      <ul class="footer_logo">
          <!--logo-->
        <li>
          <img src="@/assets/images/certivide-white.png" alt="web logo">
        </li>
      </ul>
        <ul>
          <li class="footer_list_title">Help Center</li>
          <li><a href="#">Event Guidelines</a></li>
          <li><a href="#">Review Standards</a></li>
        </ul>
        <ul>
          <li class="footer_list_title">About Us</li>
          <li><a href="#">Company Introduction</a></li>
          <li><a href="#">Privacy Policy</a></li>

        </ul>
        <ul>
          <li class="footer_list_title">Contact Us</li>
          <li><a href="#">Feedback Page</a></li>
          <li><a href="#">Business Cooperation</a></li>
        </ul>
      </div>
  </div>
</div>
</template>

<script>
import NavigationBarLight from '@/components/NavigationBarLight.vue'
export default {
  data() {
    return {
      searchForm: {
        event: '',
      },
      /*控制最新活动的*/
      activeName: '1'
    }
  },
  components: {
    NavigationBarLight
  },
  methods: {
  }
}
</script>

<style lang="scss" scoped>
.home{
  background-color: white;
  height: 100%;
  background-image: url('~@/assets/images/HomePage/banner.jpg');
  background-repeat:no-repeat;
  background-size:100% auto;
  background-position: 100% 30%;
  cursor: default;
}
/*-----------header-----------*/
.header{
  height: 100%;
  width: 100%;
}

.title{
  display: flex;
  justify-content: center;
  align-items: center;
  flex-direction: column;

  .main_title{
    margin-top: 8%;
    width: 30%;
    overflow: hidden;
    img{
      width: auto;
      height: auto;
      max-width: 100%;
      max-height: 100%;
    }
  }
  .sub_title{
    color: white;
    font-size: 1.2em;
    margin-top: 1em;
    //font-weight: bold;
    // -webkit-text-stroke:0.5px #000000;
  }
}

/*搜索框 */
.search_bar{
  margin-top: 9%;
  display: flex;
  justify-content: center;
  align-items: center;
  flex-direction: column;
}
.el-form {
  margin: 0;
  width: 40%;
  float: left;
}
.el-form-item {
  width: 100%;
  display: inline-block;
  margin-right: 10px;
}

/*-----------body-----------*/

.body{
  width: 90%;
  margin: 0 auto;
  margin-top: 50px;
}

.body_block{
  margin-bottom: 50px;
}

.left{
  float: left;
}
.card{
  box-shadow: 3px 3px 10px rgba(0, 0, 0, 0.2);
  border-radius: 8px;
  border: 1px solid rgba(255, 255, 255, 0.5);
  cursor: pointer;
}
/*热门活动*/
/deep/.el-carousel__container{
  height: 420px;
}
.body_block_title{
  margin-left: 8%;
}
.TrendingEvents_container{
  display: flex;
  justify-content: center;
  align-items: center;
  flex-direction: row;
}
.TrendingEvents_item{
  float: left;
  width: 20%;
  height: 400px;
  margin-left: 30px;
  margin-top: 10px;
  overflow: hidden;
}
.TrendingEvents_item_img{
  width: 100%;
  height:50%;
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
  cursor: pointer;
}
.TrendingEvents_item_txt_title{
  color: #ec467a;
  font-weight: bold;
  margin-top: 20px;
  font-size: 1em;
  cursor: pointer;
}
.latest_events_title_img{
  width: 20px;
  height: 20px;
  margin-left: 10px;
  cursor: pointer;
}
.TrendingEvents_item_txt_text{
  max-height:100px;
  overflow: hidden;
  cursor: pointer;
}
.TrendingEvents_item_txt_date{
  margin-top: 10px;
  cursor: pointer;
}
.TrendingEvents_item_txt_info{
  font-weight: bold;
  margin-top: 2px;
  cursor: pointer;
}
/*分割线*/
.img_hr{
  height: 130px;
  overflow: hidden;
  margin-left: 8%;
  margin-right: 5%;
  display: flex;
  justify-content: center;
  align-items: center;
  flex-direction: column;
  img{
    width: 100%;
  }
}
/*最新活动*/
.latest_events{
  height: 600px;
  margin-left: 8%;
  margin-top: 30px;
  margin-bottom: 8%;
}

.latest_events_img{
  width: 30%;
  height: 100%;
  overflow: hidden;
  img{
    width: auto;
    height: 100%;
  }
}

.latest_events_context{
  margin-left: 5%;
  width: 60%;
  height: 100%;
}

/*发布活动*/
.publish_events{
  height: 300px;
  margin-left: 8%;
  margin-top: 30px;
  margin-bottom: 6.5%;
}
/*文章导航*/
.publish_events_guide{
  width: 55%;
  height: 100%;
}
.publish_events_guide_article{
  height: 100%;
  width:43%;
  background-color: white;
  margin-right: 4.5%;
}
.publish_events_guide_article_img{
  width: 100%;
  height:55%;
  overflow: hidden;
  border-radius: 5px;
  img{
    width: 100%;
  }
}
.publish_events_button{
  margin-left: 1%;
  width: 39%;
  height: 100%;
  background-image: url("~@/assets/images/HomePage/publish_events.jpg");
  background-repeat:no-repeat;
  background-size:100% auto;
  background-position: 100% 80%;
  border-radius: 8px;
  display: flex;
  justify-content: center;
  align-items: center;
  flex-direction: row;
  cursor: pointer;
  font-size: 2.2em;
  color: white;
  font-weight: bolder;
}
.publish_events_button:hover{
  font-size: 2.4em;
}


/*-----------footer-----------*/
.footer{
  width: 100%;
  height: 35%;
  background-image: url('~@/assets/images/HomePage/footer.jpg');
  background-repeat:no-repeat;
  background-size:100% auto;
}

.footer_list{
  padding-top: 8%;
  display: flex;
  justify-content: center;
  align-items: center;
  flex-direction: row;
  ul{
    float: left;
    //padding-right: 10px;
    .footer_list_title{
      margin-bottom: 10px;
      padding-bottom: 10px;
      border-bottom:thin solid white;
      font-size: 1.1em;
    }
    li{
      color: white;
      font-weight: bolder;
      list-style-type:none;
      a{
        font-weight: normal;
        color: white;
        text-decoration:none;
        line-height: 1.2em;
        font-size: 0.8em;
      }
    }
  }
}

.footer_logo{
  width: 10%;
  overflow: hidden;
  img{
    width: auto;
    height: auto;
    max-width: 100%;
    max-height: 100%;
  }
  margin-right: 25px;
}

</style>
