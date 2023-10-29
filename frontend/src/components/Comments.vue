<template>
  <div class="comment">
    <div class="empty_notification" v-show="this.messages.length<=0">
      {{$t('event.nobodyComment')}}
    </div>
    <div v-for="msg in messages">
      <!--头像-->
      <div class="left">
        <el-avatar size="medium" :src="msg.avatarUrl"></el-avatar>
      </div>
      <!--回复内容-->
      <div class="left content">
        <div>
          <span class="user_name">{{msg.firstName+" "+msg.lastName}}</span>
          <span class="time">{{ msg.timestamp | formatDateShowTime }}</span>
        </div>
        <div class="context">
          {{msg.content}}
        </div>
        <!--<div>
          <i class="el-icon-chat-line-round"></i>
          <span class="reply" @click="hideReply=false">Reply</span>
        </div>-->
      </div>
      <div style="clear: both;margin-bottom: 30px"></div>
    </div>
    <!--回复框-->
    <div>
      <div class="left reply_input">
        <div class="left">
          <el-avatar size="medium" :src="avatarUrl1"></el-avatar>
        </div>
        <div class="left" style="width: 70vw">
          <el-input
              type="textarea" class="left reply_input_text"
              :autosize="{ minRows: 2, maxRows: 20}"
              :placeholder="$t('event.enterCommentInfo')"
          v-model="textarea"
              >
          </el-input>
          <el-button type="primary" style="float: right;margin-top: 20px;margin-right: -20px" @click="sendMsg">{{$t('event.reply')}}</el-button>
          <!--el-button type="info" style="float: right;margin-top: 20px;margin-right: 10px" @click="hideReply=true">Hide</el-button-->
        </div>
      </div>
    </div>
  </div>
</template>

<script>
import {formatDateShowTime} from "@/utils/formantDate";
import {submitComments} from "@/api/comments";

export default {
  props:{
    messages:Array,
    eventID:String
  },
  mounted() {
    console.log(this.messages)
    this.messages_real=this.messages
  },
  data() {
    return {
      avatarUrl: "https://cube.elemecdn.com/3/7c/3ea6beec64369c2642b92c6726f1epng.png",
      avatarUrl1: "https://cube.elemecdn.com/3/7c/3ea6beec64369c2642b92c6726f1epng.png",
      textarea: '',
      hideReply:true,
      messages_real:[]
    }
  },methods:{
    sendMsg(){
      submitComments({
        eventId:parseInt(this.eventID),
        rating:1,
        content:this.textarea
      }).then(res => {
        if (res.code == 0) {
          this.messages.push({
            "content": this.textarea,
            "timestamp": (new Date()).toString(),
            "email": this.$store.getters.getEmail,
            "firstName": this.$store.getters.getFirstName,
            "lastName": this.$store.getters.getLastName
          })
          this.textarea=''
        } else {
          console.log('fail')
          console.log(res)
        }
      })
    }
  },
  filters: {
    formatDateShowTime,
  },
}
</script>

<style lang="scss" scoped>
.left{
  float: left;
}

.empty_notification{
  height: 100px;
  color: #525252;
  display: flex;
  justify-content: flex-start;
  align-items: center;
  flex-direction: column;
}

.comment{
  padding-left: 20px;
  width: 100%;
  overflow: hidden;
  display: flex;
  justify-content: center;
  align-items: center;
  flex-direction: column;

}
.content{
  margin-left: 20px;
}

.user_name{
  margin-right: 8px;
  color: rgb( 78,89,105 );
  font-size: 14px;
}
.time{
  color: rgb( 134,144,156 );
  font-size: 12px;
}
.context{
  color: rgb( 29,33,41 );
  font-size: 14px;
  line-height: 1.5715;
  padding-bottom: 8px;
}
.reply{
  display: inline-block;
  padding: 0 4px;
  color: rgb( 29,33,41 );
  background: transparent;
  border-radius: 2px;
  cursor: pointer;
  font-size: 13px;
  margin-left: 1px;
}

.reply_input{
  margin-top: 20px;
  width: 100%;
}
.reply_input_text{
  margin-left: 20px;
}

</style>
