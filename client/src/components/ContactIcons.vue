<template>
    <div class="direct-contact">
        <div id="phone-cont">
            <a :href="'tel:' + contactSources[0]"><img :src="contactIcons[0]" alt="Phone Icon"></a>
            <a :href="'tel:' + contactSources[0]">Call Now!</a>
        </div>
        <div id="email-cont">
            <a
                :href="`mailto:${contactSources[1]}?subject=Service Inquiry&body=Hi, I’d like to know more about your services.`"><img
                    :src="contactIcons[1]" alt="Email Icon"></a>
            <a
                :href="`mailto:${contactSources[1]}?subject=Service Inquiry&body=Hi, I’d like to know more about your services.`">Email
                Us!</a>
        </div>
    </div>
</template>

<script>
export default {
    data() {
        return {
            contactIcons: [
                "/icons/phone_help_cx.svg",
                "/icons/mail_help_cx.svg",
            ],
            contactSources: [
                "+12149950541",
                "miguelacruz369@gmail.com"
            ]
        }
    }
}
</script>

<style scoped>
.direct-contact {
    display: flex;
    align-items: center;
    justify-content: center;
    margin: 0 5% 5% 5%;
}
#phone-cont{
    display: flex;
    flex-direction: column;
    justify-content: center;
    align-items: center;
    width: 30%;
    box-shadow: 0 8px 20px rgba(255, 255, 255, 0.7);
    margin-top: 5%;
    margin-right: 3%;
    padding: 2%;
    border-radius: 10px;
}
#email-cont {
    display: flex;
    flex-direction: column;
    justify-content: center;
    align-items: center;
    width: 30%;
    box-shadow: 0 8px 20px rgba(255, 255, 255, 0.7);
    margin-top: 5%;
    margin-left: 3%;
    padding: 2%;
    border-radius: 10px;
}
a {
    text-decoration: none;
    font-size: 1rem;
    color: #a5def2;;
}
img {
    width: 15vw;
    height: 15vh;
    margin: 3%;
    filter: brightness(0) invert(1);
}
</style>