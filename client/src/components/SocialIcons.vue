<template>
  <div class="social-container">
    <div class="social-links">
    <a :href="socialLinks[0].url"><img :src="socialIcons[0]" alt="Facebook Icon"></a>
    <a :href="socialLinks[2].url"><img :src="socialIcons[2]" alt="Snapchat Icon"></a>
    <a :href="socialLinks[1].url"><img :src="socialIcons[1]" alt="Instagram Icon"></a>
</div>
  </div>
</template>

<script>
export default {
    data () {
        return {
            socialLinks: [
                { name: 'Facebook', url: 'https://www.facebook.com/share/1751X86mZU/' },
                { name: 'Instagram', url: 'https://www.instagram.com/curly_cruz97?igsh=ZTV1cWFzZWc5c3pj' },
                { name: 'Snapchat', url: 'https://www.snapchat.com/add/iammiguelcruz?share_id=8vrEr4IjUJg&locale=en-US' }
            ],
            socialIcons: [
                '/icons/facebook_icon.svg',
                '/icons/instagram_icon.svg',
                '/icons/snapchat_icon.svg'
            ],

        }
    }

}
</script>

<style scoped>
.social-links {
    display: flex;
    justify-content: space-around;
    align-items: center;
    margin: 2%;
    width: 60%;
}
.social-container {
    display: flex;
    flex-direction: column;
    align-items: center;
    justify-content: center;
    width: 100%;
    height: fit-content;
}
img {
    filter: brightness(0) invert(1);
}
</style>