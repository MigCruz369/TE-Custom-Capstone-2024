<template>
  <div class="home">
    <div class="main-content">
      <h1 id="main-text">{{ mainText }}</h1>
      <h2 id="bottom-text">{{ bottomText }}</h2>
      <h3 id="top-text">{{ topText }}</h3>
    </div>
    <div class="home-btns">
      <button id="book-btn"><router-link :to="{ name: 'bookings' }">Book Now</router-link></button>
      <button id="services-btn"><router-link :to="{ name: 'services' }">View Services</router-link></button>
    </div>
  </div>
</template>

<script>

export default {
  data() {
    return {
      isLoading: false,
      mainText: "Luxury Detailing At Your Doorstep.",
      bottomText: "Elevate your drive experience today",
      topText: "Serving Dallas-Fort Worth",
      userId: null,
      user: this.$store.state.user,
    };
  },
  computed: {
    isLoggedIn() {
      return this.$store.state.token.length > 0;
    },
  },
  
};
</script>

<style scoped>

.home {
  display: flex;
  flex-direction: column;
  align-items: start;
  justify-content: center;
  height: 80vh;
  background-image: radial-gradient(circle, rgba(0, 0, 0, 0.5), rgba(0, 0, 0, 0.9)), url('/img/home_page_background.jpg');
  background-size: cover;
  background-position: center;
  background-repeat: no-repeat;
  color: white;
}

.main-content {
  display: grid;
  grid-template-rows: repeat(3, auto);
  grid-template-areas:
    "top-text"
    "main-text"
    "bottom-text";
  text-align: start;
  width: 100%;
  padding-left: 5%;
}

.home-btns {
  display: flex;
  justify-content: space-evenly;
  align-items: start;
  width: 30%;
}

#main-text {
  grid-area: main-text;
  font-size: 3rem;
  font-weight: bolder;
  color: white;
  text-shadow: 2px 2px 4px rgba(0, 0, 0, 0.9);
}

#bottom-text {
  grid-area: bottom-text;
  font-size: 2rem;
  color: white;
  margin-top: 3%;
  margin-bottom: 5%;
  text-shadow: 2px 2px 4px rgba(0, 0, 0, 0.9);
}

#top-text {
  grid-area: top-text;
  font-size: 1.5rem;
  color: white;
  margin-bottom: 3%;
  margin-top: 5%;
  text-shadow: 2px 2px 4px rgba(0, 0, 0, 0.9);
}

#book-btn {
  background-color: hsl(201, 100%, 81%);
  color: #2E2E2E;
  white-space: nowrap;
  border: none;
  padding: 1% 2%;
  border-radius: 5px;
}

#services-btn {
  background-color: lightgray;
  color: #2E2E2E;
  white-space: nowrap;
  border: none;
  padding: 1% 2%;
  border-radius: 5px;
}

a {
  text-decoration: none;
  color: #2E2E2E;
}


/*Mobile Styles*/
@media only screen and (max-width: 425px){

.home-btns {
  display: flex;
  flex-direction: row;
  justify-content: center;
  align-items: center;
  width: 60%;

}
#book-btn, #services-btn {
  margin: 5%;
}
}
</style>