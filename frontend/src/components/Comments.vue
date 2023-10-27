<template>
  <div class="comment">
    <div v-for="msg in messages">
      <!--头像-->
      <div class="left">
        <el-avatar size="medium" :src="msg.avatarUrl"></el-avatar>
      </div>
      <!--回复内容-->
      <div class="left content">
        <div>
          <span class="user_name">{{msg.UserName}}</span>
          <span class="time">{{ msg.time }}</span>
        </div>
        <div class="context">
          {{msg.Context}}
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
        <div class="left" style="width: 80%">
          <el-input
              type="textarea" class="left reply_input_text"
              :autosize="{ minRows: 2, maxRows: 20}"
              placeholder="请输入内容"
              v-model="textarea"
              >
          </el-input>
          <el-button type="primary" style="float: right;margin-top: 20px;margin-right: -20px">Reply</el-button>
          <el-button type="info" style="float: right;margin-top: 20px;margin-right: 10px" @click="hideReply=true">Hide</el-button>
        </div>
      </div>
    </div>
  </div>
</template>

<script>
export default {
  props:{
    messages:Array
  },
  data() {
    return {
      avatarUrl: "https://cube.elemecdn.com/3/7c/3ea6beec64369c2642b92c6726f1epng.png",
      avatarUrl1: "https://cube.elemecdn.com/3/7c/3ea6beec64369c2642b92c6726f1epng.png",
      textarea: '',
      hideReply:true,
    }
  },methods:{
  }
}
</script>

<style lang="scss" scoped>
.left{
  float: left;
}
.comment{
  padding-left: 20px;
  width: 100%;
  overflow: hidden;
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
