<template>
<div class = "screen">

  <!--index bar-->
  <div class = "index-bar">
      <div class ="container">
        <div class="items">
          <router-link to="/home" class="link">
            <i class="el-icon-house"/>
          </router-link>

          <router-link to="/notification" class="link">
          <i class="el-icon-bell"/>
          </router-link>
        </div>
      </div>
  </div>

  <!--side bar -->
  <div class = "wrap">
  <div class = "side-bar">
    <div class = "content">People</div>
    <!--items-->
    <div class = "item">
        
        <router-link to="/profile">
        <el-button class = "avatar">
            <div class = "picture">
            <el-avatar size="small">
            <img src="@/assets/logo.png"/>
            </el-avatar>
            </div>  
        </el-button>
        </router-link>

        <router-link to="/profile">
        <el-button class = "avatar">
            <div class = "picture">
            <el-avatar size="small">
            <img src="@/assets/logo.png"/>
            </el-avatar>
            </div>  
        </el-button>
        </router-link>
        

        <router-link to="/profile">
        <el-button class = "avatar">
            <div class = "picture">
            <el-avatar size="small">
            <img src="@/assets/logo.png"/>
            </el-avatar>
            </div>  
        </el-button>
        </router-link>

      </div>
    </div>
    </div>
  


<!--Main -->
   <div class="main">
    <div class ="main-container">

    <!--items -->
        
      <div class="chat-screen">display messages
      </div>

      <el-form class="bar">
      <el-form-item>
      <el-input v-model="message" @keydown.enter="sendMessage" placeholder="Type your message here.."></el-input>
      </el-form-item>
      </el-form>
       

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
  height: 100%;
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



//Main

.main{
  display: flex;
  width: 100%;
  height: 100%;
  padding: 0;
}

.main-container{
  width: 95%;
  height: 100%;
  margin: auto;
  background-color: white;
  border: 1px solid white;
  border-radius: 10px;
  box-shadow: 3px 4px 5px 6px #d1eafb;
}
.chat-screen{
  font-size: 20px;
  allign-items: center;
  justify-content: center;
}

 .bar{
    width: 95%;
    height: 20%;
    padding: 0;
    margin-top: 630px;
    margin-left: 15px;
    overflow: hidden;
} 




</style>