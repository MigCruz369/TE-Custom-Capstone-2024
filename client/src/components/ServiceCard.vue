<template>
    <div class="sc-cont">
        <ServiceTitle :index="index" />
        <ServiceImg :index="index" />
        <ServiceCardList :index="index" />
        <ServicePriceStatement :index="index" />
        <div class="button-container">
            <button class="book-btn" :index="index"><router-link :to="{ name: 'bookings' }">Book Now</router-link></button> 
            <button class="quote-btn">Get A Quote</button>
        </div>
    </div>
</template>

<script>
import ServiceCardList from './ServiceCardList.vue';
import ServiceImg from './ServiceImg.vue';
import ServicePriceStatement from './ServicePriceStatement.vue';
import ServiceTitle from './ServiceTitle.vue';

export default {
    props: {
        index: {
            type: Number,
            required: true
        },
    },
    components: {
        ServiceCardList,
        ServiceImg,
        ServicePriceStatement,
        ServiceTitle,
    },
}
</script>

<style scoped>
.sc-cont {
    display: flex;
    flex-direction: column;
    align-items: center;
    justify-content: center;
    border-radius: 10px;
    margin: 1rem auto;
    height: 100vh;
    width: 90%;
    background: white;
    box-shadow: 0 8px 20px rgba(0, 0, 0, 0.3);
}

.book-btn {
    background-color: hsl(201, 100%, 81%);
    color: #2E2E2E;
    white-space: nowrap;
    border: none;
    padding: 1% 2%;
    border-radius: 5px;
    width: 80%;
    margin-bottom: 1rem;
    
}

.quote-btn {
    background-color: lightgray;
    color: #2E2E2E;
    white-space: nowrap;
    border: none;
    padding: 1% 2%;
    border-radius: 5px;
    width: 80%;
}
.button-container {
    display: flex;
    flex-direction: column;
    align-items: center;
    justify-content: space-evenly;
    margin-top: 1rem;
    width: 80%;
}
a {
  text-decoration: none;
  color: #2E2E2E;
}

@media only screen and(max-width: 425px) {
    .sc-cont {
        width: 80%;
        height: fit-content;
        padding: 1rem;
    }
    .book-btn, .quote-btn {
        width: 100%;
        margin-bottom: 2%;
    }
    .button-container {
        width: 100%;
    }
    
}

</style>