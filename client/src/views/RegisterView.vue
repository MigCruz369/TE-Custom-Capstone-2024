<template>
  <div id="register-container">
    <div id="register">
      <form v-on:submit.prevent="register">
        <h1 id="form-header">Create Account</h1>
        <div id="fields">
          <div class="data-card">
            <div id="user-data">
              <label for="username">Username</label>
              <input type="text" id="username" placeholder="Username" v-model="user.username" required autofocus />
              <label for="name">Full Name</label>
              <input type="text" id="name" placeholder="Name" v-model="user.fullName" required />
              <label for="number">Phone Number</label>
              <input type="tel" id="phone" placeholder="Phone Number" v-model="user.phoneNumber" required />
              <label for="email">Email</label>
              <input type="email" id="email" placeholder="Email" v-model="user.email" required />
              <label for="password">Password</label>
              <input type="password" id="password" placeholder="Password" v-model="user.password" required />
              <label for="confirmPassword">Confirm password</label>
              <input type="password" id="confirmPassword" placeholder="Confirm Password" v-model="user.confirmPassword"
                required />
            </div>
            <div id="address-data">
              <label for="address">Address</label>
              <input type="text" id="address" placeholder="Address" v-model="user.streetAddress" />

              <label for="city">City</label>
              <input type="text" id="city" placeholder="City" v-model="user.city" />

              <label for="state">State</label>
              <input type="text" id="state" placeholder="State" v-model="user.state" maxlength="2" required />

              <label for="zip">ZIP</label>
              <input type="number" id="zip" placeholder="ZIP" v-model="user.zipCode" required minlength="5" maxlength="5" />
            </div>
          </div>
          <div id="register-btns-area">
            <button id="create-btn" type="submit">Create Account</button>
            <button id="clear-btn" type="reset">Clear</button>
          </div>
        </div>
          <hr />
          <h2>Have an account?
          <router-link id="sign-in-link" v-bind:to="{ name: 'login' }">Sign in!</router-link>
        </h2>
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
        fullName: "",
        password: "",
        confirmPassword: "",
        phoneNumber: "",
        email: "",
        streetAddress: "",
        city: "",
        state: "",
        zipCode: "",
        role: "user",
      },
    };
  },
  methods: {
    error(msg) {
      alert(msg);
    },
    success(msg) {
      alert(msg);
    },
    register() {
      if (this.user.password != this.user.confirmPassword) {
        this.error("Password & Confirm Password do not match");
      } else {
        authService
          .register(this.user)
          .then((response) => {
            if (response.status == 201) {
              this.success("Thank you for registering, please sign in.");
              this.$router.push({
                path: "/login",
              });
            }
          })
          .catch((error) => {
            const response = error.response;
            if (!response) {
              this.error(error);
            } else if (response.status === 400) {
              if (response.data.errors) {
                // Show the validation errors
                let msg = "Validation error: ";
                for (let err of response.data.errors) {
                  msg += `'${err.field}':${err.defaultMessage}. `;
                }
                this.error(msg);
              } else {
                this.error(response.data.message);
              }
            } else {
              this.error(response.data.message);
            }
          });
      }
    },
  },
};
</script>

<style scoped>
* {
  font-family: "Arial", sans-serif;
}
#register-container {
  display: flex;
  align-items: center;
  justify-content: center;
  height: 100vh;
  width: 100%;
  margin: auto;
  background-image: url('/img/register_view_background_img.png');
  background-size: cover;
  background-position: center;
  background-repeat: no-repeat;
}

.data-card {
  display: grid;
  grid-template-columns: 1fr 1fr;
  align-items: center;
  justify-items: center;
  width: 100%;
}

#user-data {
  display: grid;
  grid-template-columns: 1fr 1fr;
  grid-gap: 10px;
  margin-bottom: 10%;
  width: 80%;
  text-align: center;
  color: white;
}

#address-data {
  display: grid;
  grid-template-columns: 1fr 2fr;
  grid-gap: 10px;
  margin-bottom: 10%;
  width: 80%;
  text-align: center;
  color: white;
}

#user-data, #address-data {
  background-color: rgba(255, 255, 255, 0.1);
  backdrop-filter: blur(10px);
  border-radius: 12px;
  padding: 20px;
  box-shadow: 0 4px 20px rgba(0, 0, 0, 0.3);
}

#register-btns-area {
  display: flex;
  justify-content: center;
  margin: 1rem;
  gap: 2rem;
}
#sign-in-link {
  color: #5aa1ff;
}
#create-btn {
  background-color: #5aa1ff;
  color: white;
  border: none;
  border-radius: 5px;
}
h1 {
  text-align: center;
  font-size: xx-large;
  color: white;
  margin-bottom: 1rem;
  text-shadow: 2px 2px 4px rgba(0, 0, 0, 0.9);
}
h2 {
  text-align: center;
  font-size: smaller;
  color: white;
}


/*Mobile Styles*/
@media only screen and (max-width: 425px){
.data-card {
  display: flex;
  flex-direction: column;
  align-items: center;
  justify-items: center;
  font-size: xx-small;
  width: 100%;
}

#user-data {
  margin-bottom: 2%;
  width: 90%;
}

#address-data {
  margin-bottom: 3%;
  width: 90%;
}

#user-data, #address-data {
  background-color: rgba(255, 255, 255, 0.1);
  backdrop-filter: blur(10px);
  border-radius: 12px;
  padding: 10px;
  box-shadow: 0 4px 20px rgba(0, 0, 0, 0.3);
}

#register-btns-area {
  display: flex;
  justify-content: center;
  margin: 1rem;
  gap: 2rem;
}
h1 {
  text-align: center;
  font-size: x-large;
  margin-bottom: 1rem;
}
}
</style>
