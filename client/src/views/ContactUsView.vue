<template>
    <h1 class="contact-us">{{ contactHook }}</h1>
    <div class="contact-container">
        <ContactIcons class="contact" />
        <h2 class="push-socials">{{ socialGrab }}</h2>
        <SocialIcons class="social" />

    </div>
</template>

<script>
import SocialIcons from "@/components/SocialIcons.vue";
import ContactIcons from "@/components/ContactIcons.vue";

export default {
    components: {
        SocialIcons,
        ContactIcons,
    },

    data() {
        return {
            contactHook: "Still Have Questions?",
            socialGrab: "Follow Us On Social Media For More Updates!",
        };
    },
}
</script>

<style scoped>
.contact-us {
    text-align: center;
    font-size: xx-large;
    font-weight: bold;
    color: #333;
    padding: 1%;
    margin: 0;
    background-image: radial-gradient(circle, #a8d0e6, #a5def2);
    border-top: 3px solid black;
    border-bottom: 3px solid black;
}

.push-socials {
    text-align: center;
    font-size: 2rem;
    font-weight: bold;
    margin-top: 10%;
    margin-bottom: 10% ;
}

.contact-container {
    align-items: center;
    justify-content: center;
    width: 100%;
    height: 100vh;
    background-image: radial-gradient(circle, rgba(0, 0, 0, 0.5), rgba(0, 0, 0, 0.9)), url('/img/contact_us_background.png');
    filter: brightness(2);
    background-size: cover;
    background-position: center;
    background-repeat: no-repeat;
    color: white;
}


/*Mobile Styles*/
@media only screen and (max-width: 425px){
  .contact-us {
    font-size: 1rem;
  }
  .push-socials {
      font-size: 1rem;
  }
  .contact-container {
      justify-content: center;
      padding-top: 25%;
  }
}
</style>