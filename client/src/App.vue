<template>
  <div id="custom-app">
    <div id="top-view-container">
      <div class="brand">
        <img id="logo-img" :src="logoURL" alt="Ibex Clean Logo">
      </div>

      <NavBar />
      <div id="profile-logout-container">
        <img id="profile-icon" src="/icons/profile_icon.svg" alt="Profile Icon" @click="handleProfileClick"/>
        <router-link id="logout-link" :to="{ name: 'logout' }" v-if="$store.state.token">
          Logout
        </router-link>
      </div>
    </div>
    <main>
      <router-view />
    </main>
    <footer>
      <FooterSection/>
    </footer>
  </div>
</template>

<script>
import NavBar from './components/NavBar.vue';
import ServicesView from './views/ServicesView.vue';
import FooterSection from './components/FooterSection.vue';

export default {
  components: {
    NavBar,
    ServicesView,
    FooterSection,
  },
  data() {
    return {
      isLoading: false,
      logoURL: '/ibex_clean_no_background.png',
    };
  },
  computed: {
    isLoggedIn() {
      return this.$store.state.token.length > 0;
    },
    getUserId() {
      return this.$store.state.user?.id || null;
    },
  },
  methods: {
    handleProfileClick() {
      if (this.getUserId !== null) {
        this.$router.push({ name: 'profile', params: { id: this.getUserId } });
      } else {
        this.$router.push({ name: 'login' });
      }
    },
  },
  created() {
    this.$store.dispatch('populateServices');
    this.$store.dispatch('populateReviews');
  },

};
</script>

<style scoped>
#top-view-container {
  display: grid;
  grid-template-columns: 2fr 3fr 1fr;
  grid-template-rows: 1fr 1fr 1fr;
  grid-template-areas:
    "logo . ."
    "logo nav profile"
    "logo . .";
  background-image: linear-gradient(to bottom right,lightgrey, #7d7d7d);
  height: 8rem;
  padding: 1rem 2rem;
}

.brand {
  grid-area: logo;
  display: flex;
  justify-content: center;
  align-items: center;
  padding-left: 5%;
  width: 60%;
}

#logo-img {
  width: auto;
  height: 140%;
}

#nav-bar {
  grid-area: nav;
  display: flex;
  justify-content: end;
  align-items: center;
  padding-right: 5%;
  width: 85%;
}

#profile-logout-container {
  grid-area: profile;
  display: flex;
  justify-content: start;
  align-items: center;
}

#profile-icon {
  width: 1.6rem;
  height: 1.6rem;
  margin-right: 1rem;
  cursor: pointer;
}

#logout-link {
  width: 2rem;
  height: 2rem;
  align-content: center;
}
.brand {
  justify-content: center;
  align-items: center;
}

/*Mobile Styles*/
@media only screen and (max-width: 425px){
  #top-view-container {
    display: grid;
  grid-template-columns: 1fr 2fr 6fr 3fr 1fr;
  grid-template-rows: 1fr 1fr;
  grid-template-areas:
    ". . logo nav profile"
    ". . logo nav profile";
    align-items: center;
    justify-content: center;
    height: 5rem;
  }
  #logo-img {
    width: 80%;
    height: 80%;
  }
  .brand{
    display: flex;
    width: 80%;
    justify-content: center;
    align-items: center;
    margin-top: 2%;
  }
  #logout-link {
    display: none;
  }
}

</style>