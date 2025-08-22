<template>
    <div class="org-decor">
        <div class="img-placement">
            <ReviewImages :review="review" />
        </div>
        <div class="text-placement">
            <ReviewServiceType class="st" :review="review" />
            <ReviewCard :review="review" />
            <button class="book-btn"><router-link :to="{ name: 'bookings' }">Book Now</router-link></button>
        </div>
    </div>
</template>

<script>
import ReviewCard from "../components/ReviewCard.vue";
import ReviewImages from "../components/ReviewImages.vue";
import ReviewServiceType from '../components/ReviewServiceType.vue';

export default {
    components: {
        ReviewCard,
        ReviewImages,
        ReviewServiceType,
    },
    props: {
        review: {
            type: Object,
            required: true,
        },
    },
}
</script>

<style scoped>
.book-btn {
    grid-area: btn;
    background-color: hsl(201, 100%, 81%);
    color: #2E2E2E;
    white-space: nowrap;
    justify-content: center;
    align-items: center;
    border: none;
    padding: 1% 2%;
    border-radius: 5px;
    width: 30%;
    margin-top: 1.5%;

}
.img-placement {
    grid-area: img;
    display: inline-block;
    justify-content: center;
    align-items: center;
}
.text-placement {
    grid-area: text;
    display: flex;
    flex-direction: column;
    justify-content: center;
    align-items: center;
    box-shadow: 0 4px 8px rgba(0, 0, 0, 0.3);
    border-radius: 10px;
}
a {
    text-decoration: none;
    color: #2E2E2E;
}
.org-decor {
    display: grid;
    grid-template-columns: 1fr 3fr;
    grid-template-rows: 1fr 3fr 1fr;
    grid-template-areas: 
    "st st"
    "img text"
    "img text";
    height: fit-content;
    width: 80%;
    margin: 2% auto;
    
}

@media only screen and (max-width: 425px) {
    .org-decor {
        display: block;
        display: grid;
        grid-template-columns: 1fr;
        grid-template-rows: 1fr;
        grid-template-areas: 
        "img"
        "text";
        align-items: center;
        justify-content: center;
        margin-bottom: 8%;
    }
    .img-placement {
        grid-area: img;
        max-height: 30vh;
        width: 80%;
       
    }
    .text-placement {
        grid-area: text;
        text-align: center;
        width: 100%;
        height: fit-content;
    }
    .book-btn {
        width: 50%;
        margin: 2% auto;
    }
}

</style>