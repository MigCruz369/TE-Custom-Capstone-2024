<template>
  <div class="login-container">
  <div id="login">
    <form id="form" v-on:submit.prevent="login">
      <h1>Please Sign In</h1>
      <div id="fields">
        <label for="username">Username</label>
        <input
          type="text"
          id="username"
          placeholder="Username"
          v-model="user.username"
          required
          autofocus
        />
        <label for="password">Password</label>
        <input
          type="password"
          id="password"
          placeholder="Password"
          v-model="user.password"
          required
        />
        <div><button id="sign-in-btn" type="submit">Sign in</button></div>
      </div>
      <hr/>
      Need an account? <router-link id="register-link" v-bind:to="{ name: 'register' }">Register!</router-link>
    </form>
  </div>
</div>
</template>

<script>
import authService from "../services/AuthService";

export default {
  data() {
    return {
      user: {
        username: "",
        password: "",
      },
    };
  },
  methods: {
    login() {
      authService
        .login(this.user)
        .then((response) => {
          if (response.status == 200) {
            this.$store.commit("SET_AUTH_TOKEN", response.data.token);
            this.$store.commit("SET_USER", response.data.user);
            this.$router.push("/");
          }
        })
        .catch((error) => {
          const response = error.response;
          if (!response) {
            alert(error);
          } else if (response.status === 401) {
            alert("Invalid username and password!");
          } else {
            alert(response.message);
          }
        });
    },
  },
};
</script>

<style scoped>
.login-container {
  display: flex;
  align-items: center;
  justify-content: center;
  height: 100vh;
  width: 100%;
  margin: auto;
  background-image: linear-gradient(rgba(0,0,0,0.6), rgba(0,0,0,0.6)), url('/img/login_background.png');
  background-size: cover;
  background-position: center;
  background-repeat: no-repeat;
  color: white;
}
#login {
  width: 45%;
  max-width: 400px;
  height: 45vh;
  padding: 20px;
  border-radius: 10px;
  font-family: "Arial", sans-serif;
}
#sign-in-btn {
  width: 100%;
  background-color: #5aa1ff;
  color: white;
  padding: 5px;
  margin-top: 5%;
  border: none;
  border-radius: 5px;
}
#fields {
  display: flex;
  flex-direction: column;
  gap: 10px;
}
#register-link {
  color: #5aa1ff;
}
h1 {
  text-align: center;
  font-size: large;
}

/*Mobile Styles*/
@media only screen and (max-width: 425px){
  .login-container {
  display: flex;
  align-items: center;
  justify-content: center;
  height: 80vh;
  width: 100%;
  margin: auto;
  background-image: linear-gradient(rgba(0,0,0,0.6), rgba(0,0,0,0.6)), url('/img/login_background.png');
  background-size: cover;
  background-position: center;
  background-repeat: no-repeat;
  color: white;
}
#form {
  display: flex;
  flex-direction: column;
  align-items: center;
  justify-content: center;
}
#login {
  width: 100%;
  max-width: 400px;
  height: 45vh;
  padding: 20px;
  border-radius: 10px;
  font-family: "Arial", sans-serif;
}
#sign-in-btn {
  width: 100%;
  background-color: #5aa1ff;
  color: white;
  padding: 5px;
  margin-top: 5%;
  border: none;
  border-radius: 5px;
}
#fields {
  display: flex;
  flex-direction: column;
  width: 80%;
  gap: 10px;
}
#register-link {
  color: #5aa1ff;
}
h1 {
  text-align: center;
  font-size: large;
}
}
</style>
