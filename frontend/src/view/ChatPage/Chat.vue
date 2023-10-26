<template>
  <div class="chat">
    <!--header-->
    <div class="header">
      <!--导航栏-->
      <NavigationBar :show_full_func="show_full_func"></NavigationBar>
    </div>
    <div class="body">
      <!--可能要有个后退按钮-->
      <div>
        <vue-advanced-chat
            height="calc(94vh - 20px)"
            :current-user-id="currentUserId"
            :rooms="JSON.stringify(rooms)"
            :rooms-loaded="true"
            show-audio="false"
            show-reaction-emojis="false"
            :messages="JSON.stringify(messages)"
            :messages-loaded="messagesLoaded"
            message-actions="[]"
            @send-message="sendMessage($event.detail[0])"
            @fetch-messages="fetchMessages($event.detail[0])"

        />
      </div>
    </div>
  </div>
</template>

<script>
import NavigationBar from '@/components/NavigationBar.vue'

import { register } from 'vue-advanced-chat'
// import { register } from '../../vue-advanced-chat/dist/vue-advanced-chat.es.js'
register()

export default {
  mounted() {
  //页面加载时读取聊天室的内容
    },
  components: {
    NavigationBar
  },
  data() {
    return {
      /*展示导航栏的内容*/
      show_full_func: true, //是否显示导航栏
      divide:false,
      /*聊天室*/
      currentUserId: '1234', //当前用户的ID
      rooms: [
        {
          roomId: '1',
          roomName: 'Room 1',
          avatar: 'https://66.media.tumblr.com/avatar_c6a8eae4303e_512.pnj',
          users: [
            { _id: '1234', username: 'John Doe' },
            { _id: '4321', username: 'John Snow' }
          ]
        }
      ], //聊天室
      messages: [],
      messagesLoaded: false
    }
  },
  methods: {
    //负责发送信息的API
    fetchMessages({ options = {} }) {
      setTimeout(() => {
        if (options.reset) {
          this.messages = this.addMessages(true)
        } else {
          this.messages = [...this.addMessages(), ...this.messages]
          this.messagesLoaded = true
        }
        // this.addNewMessage()
      })
    },

    /*接收到消息后添加消息*/
    addMessages(reset) {
      const messages = []
      for (let i = 0; i < 30; i++) {
        messages.push({
          _id: reset ? i : this.messages.length + i,
          content: `${reset ? '' : 'paginated'} message ${i + 1}`,
          senderId: '4321',
          username: 'John Doe',
          date: '13 November',
          timestamp: '10:20'
        })
      }

      return messages
    },

    /*我方发送消息*/
    sendMessage(message) {
      this.messages = [
        ...this.messages,
        {
          _id: this.messages.length,
          content: message.content,
          senderId: this.currentUserId,
          timestamp: new Date().toString().substring(16, 21),
          date: new Date().toDateString()
        }
      ]
    },

    addNewMessage() {
      setTimeout(() => {
        this.messages = [
          ...this.messages,
          {
            _id: this.messages.length,
            content: 'NEW MESSAGE',
            senderId: '1234',
            timestamp: new Date().toString().substring(16, 21),
            date: new Date().toDateString()
          }
        ]
      }, 2000)
    }
  }

}
</script>

<style scoped>
/*css*/
</style>

