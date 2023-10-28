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
      avatar: '',
      baseUrl: 'http://localhost:8080'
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
          // Add the base URL to the fetched avatar path
          this.avatar = this.baseUrl + res;
          console.log("Avatar fetched: " + this.avatar);
        } else {
          console.log("Failed to fetch avatar.");
        }
      }).catch(err => {
        console.log(err);
      });
    },
    handleAvatarChange(e) {
      if (e.target.files && e.target.files[0]) {
        // Use the selected file for immediate preview without fetching from the backend
        this.avatar = URL.createObjectURL(e.target.files[0]);
      }
    },
    uploadAvatar() {
      const avatarFile = this.$refs.avatarInput.files[0];
      if (!avatarFile) return;

      uploadUserAvatar(this.userId, avatarFile).then(res => {
        if (res.status === 0) {
          console.log("Avatar uploaded successfully.");

          // Fetch the newly uploaded avatar to get the correct path from the backend
          this.fetchAvatar();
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
