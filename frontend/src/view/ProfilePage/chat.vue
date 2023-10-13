<template>
<div class = "screen">
  <!--index bar-->
  <div class = "index-bar">
      <div class ="container">
        </div>
      </div>
  </div>

  <!--side bar -->
  <div class = "wrap">
  <div class = "side-bar">
    <div class = "content">People</div>
    <!--items-->
    <div class = "item">
        <el-button class = "avatar">
            <div class = "picture">
            <el-avatar size="small">
            <img src="@/assets/logo.png" />
            </el-avatar>
            </div>

            <div class="notification">
            <el-badge :value="100" :max="99">
            <el-button size="small">messages</el-button>
            </el-badge>
            </div>
        </el-button>

        <el-button class = "avatar">
            <div class = "picture">
            <el-avatar size="small">
            <img src="@/assets/logo.png" />
            </el-avatar>
            </div>

            <div class="notification">
            <el-badge :value="100" :max="99">
            <el-button size="small">comments</el-button>
            </el-badge>
            </div>
        </el-button>

        <el-button class = "avatar">
            <div class = "picture">
            <el-avatar size="small">
            <img src="@/assets/logo.png" />
            </el-avatar>
            </div>

            <div class="notification">
            <el-badge :value="100" :max="99">
            <el-button size="small">messages</el-button>
            </el-badge>
            </div>
        </el-button>
    </div>
  </div>
  </div>

<!--Main -->
   <div class="main">
    <div class ="main-container">

    <!--items -->
        <div class="chat-box">

            <el-form class="bar">

            <el-form-item>
            <el-input v-model="message" placeholder="Type your message here.."></el-input>
            </el-form-item>


            </el-form>
        </div>
   </div>
   </div>

</div>
</template>
<script>

export default {
  data() {
    return {
    }
  },
  components: {
  },
  methods: {
  }
}
</script>


<style lang="scss" scoped>  

.screen{
  display: flex;
  padding: 0;
  width: 100%;
  height: 100%;
}

.index-bar{
  display: flex;
  width: 10%;
  height: 100%;
  background-color: #ffc297;
  border: 2px solid #fe7107;
  overflow: hidden;
}

.container{
    width: 100%;
    height: 100%;
}

.container .items{
  font-size: 30px;
  display: grid;
  gap: 10px;
  padding-top: 100px;
  allign-items: center;
  justify-content: center;

}
.container .items .link{
  color: #fe8025;
}

//sidebar
.wrap{
    display: flex;
    width: 20%;
    height: 100%;
    
}
.side-bar{
  position: relative;
  width: 85%;
  height: 85%;
  margin: auto;
  margin-bottom: 90px;
  background-color: white;
  border: 1px solid white;
  border-radius: 10px;
  box-shadow: 3px 4px 5px 6px #d1eafb;
}

.content{
    position: relative;
    padding-top: 40px;
    padding-left: 15px;
    font-size: 16px;
    font-family: Arial, Helvetica, sans-serif;
    font-weight: bold;
}
.item{
    position: relative;
    margin-left: 3px;
    margin-top: 15px;
    width: 100%;
}

.avatar{
    position: relative;
    border: 1px solid white;
    margin:  auto;
    width: 90%;
    height: 60%;
}

.picture{
    display: inline-block;
    margin-top: 5px;
}

.notification{
    display: inline-block;
    margin-left: 10px;
    margin-top: 5px;
}


//Main

.main{
  display: flex;
  width: 100%;
  height: 100%;
  padding: 0;
}

.main-container{
  width: 95%;
  height: 95%;
  margin: auto;
  background-color: white;
  border: 1px solid white;
  border-radius: 10px;
  box-shadow: 3px 4px 5px 6px #d1eafb;
}

 .chat-box{
    width: 95%;
    height: 20%;
    padding: 0;
    margin-top: 650px;
    margin-left: 15px;
    overflow: hidden;
} 




</style>