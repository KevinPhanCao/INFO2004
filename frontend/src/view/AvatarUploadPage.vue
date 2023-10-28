<template>
  <div>
    <img v-if="avatar" :src="avatar" alt="User Avatar" />
    <input type="file" ref="avatarInput" @change="handleAvatarChange" />
    <button @click="uploadAvatar">Upload Avatar</button>
  </div>
</template>

<script>
import { ref } from 'vue';
import { getUserAvatar, uploadUserAvatar } from '@/api/userAPI';

export default {
  data() {
    return {
      avatar: ''
    };
  },
  props: {
    userId: {
      type: Number,
      default: function() {
        return parseInt(this.$route.params.userId);
      }
    }
  },
  mounted() {
    this.fetchAvatar();
  },
  methods: {
    fetchAvatar() {
      getUserAvatar(this.userId).then(res => {
        if (res && typeof res === 'string') {
          this.avatar = res;
          console.log("Avatar fetched: " + res);
        } else {
          console.log("Failed to fetch avatar.");
        }
      }).catch(err => {
        console.log(err);
      });
    },
    handleAvatarChange(e) {
      if (e.target.files && e.target.files[0]) {
        this.avatar = URL.createObjectURL(e.target.files[0]);
      }
    },
    uploadAvatar() {
      const avatarFile = this.$refs.avatarInput.files[0];
      if (!avatarFile) return;

      uploadUserAvatar(this.userId, avatarFile).then(res => {
        if (res.status === 200) {
          console.log(res);
          console.log("Avatar uploaded successfully.");
        } else {
          console.log("Failed to upload avatar.");
          console.log(res);
        }
      }).catch(err => {
        console.log(err);
      });
    }
  }
}
</script>
<style lang="scss" scoped>
/* Your combined styles can go here */
</style>
