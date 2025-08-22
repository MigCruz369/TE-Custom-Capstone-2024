<template>
  <nav id="nav-bar">
    <div class="menu-icon">
      <router-link @click="showMenu = false" :to="{ name: 'home' }">
        <img id="home-i" :src="mobileIconsArr[1]" alt="Home Icon">
      </router-link>
      <img id="nav-i" @click="toggleMenu" :src="mobileIconsArr[0]" alt="Nav Icon">
    </div>
    <div class="mobileMenu" v-if="showMenu" @click="showMenu = false">
      <button class="btnMobile" @click="showMenu = false"><router-link :to="{ name: 'services' }">Services</router-link></button>
      <button class="btnMobile" @click="showMenu = false"><router-link :to="{ name: 'bookings' }">Bookings</router-link></button>
      <button class="btnMobile" @click="showMenu = false"><router-link :to="{ name: 'reviews' }">Reviews</router-link></button>
      <button class="btnMobile" @click="showMenu = false"><router-link :to="{ name: 'contact-us' }">Contact Us</router-link></button>
      <button class="btnMobile" @click="showMenu = false" v-show="!this.$store.state.token"><router-link :to="{ name: 'login' }">Login</router-link></button>
      <button class="btnMobile" @click="showMenu = false" v-show="this.$store.state.token"><router-link :to="{ name: 'logout' }">Logout</router-link></button>
    </div>


    <div class="nav-btns">
      <button class="btn"><router-link :to="{ name: 'home' }">Home</router-link></button>
      <button class="btn"><router-link :to="{ name: 'services' }">Services</router-link></button>
      <button class="btn"><router-link :to="{ name: 'bookings' }">Bookings</router-link></button>
      <button class="btn"><router-link :to="{ name: 'reviews' }">Reviews</router-link></button>
      <button class="btn"><router-link :to="{ name: 'contact-us' }">Contact Us</router-link></button>
    </div>
  </nav>
</template>

<script>
export default {
  data() {
    return {
      isLoading: false,
      mobileIconsArr: ["/icons/nav_icon_mobile.svg", "/icons/home_icon_mobile.svg"],
      showMenu: false,
    };
  },
  methods: {
    toggleMenu() {
      this.showMenu = !this.showMenu;
    },
  },
  computed: {
    isLoggedIn() {
      return this.$store.state.token.length > 0;
    },
  },
}
</script>
<style scoped>
.mobileMenu {
  flex-direction: column;
  align-items: center;
  width: 10;
  position: absolute;
  border-radius: 10px;
  padding: 2%;
}
.nav-btns {
  display: flex;
  justify-content: space-around;
  align-items: center;
  padding-left: 2%;
}


.btnMobile {
  background-color: hsl(201, 100%, 81%);
  border: none;
  padding: 2.5%;
  width: 80%;
  margin: 3%;
  border-radius: 5px;
  text-align: center;
}
.menu-icon {
  display: none;
  width: 100%;
}

.btn {
  background-color: hsl(201, 100%, 81%);
  white-space: nowrap;
  border: none;
  padding: 1% 2%;
  margin: 0 2%;
  border-radius: 5px;
}

a {
  text-decoration: none;
  color: #2E2E2E;
}






@media only screen and (max-width: 425px) {
  .nav-btns {
    display: none;
  }

  .menu-icon {
    display: flex;
    flex-direction: row;
    justify-content: space-between;
    align-items: center;
    width: 100%;
    height: auto;
    margin: 0;
  }
  .mobileMenu {
  position: absolute;
  top: 0;
  right: 0;
  background-color: white;
  box-shadow: -2px 0 10px rgba(0,0,0,0.2);
  width: 60%;
  height: 100vh;
  display: flex;
  flex-direction: column;
  padding: 1rem;
  z-index: 100;
  }
  #home-i {
    width: 25px;
    height: 25px;
    margin-right: 5px;
    cursor: pointer;
  }
  #nav-i {
    width: 25px;
    height: 25px;
    cursor: pointer;
  }
}
</style>