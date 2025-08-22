<template>
    <h1 id="rev-hook">{{ reviewHook }}</h1>
    <div class="reviews-cont">
        <ReviewSection v-for="(eReview, index) in getExtRevs" :key="index" :review = "eReview" />
        <ReviewSection v-for="(iReview, index) in getIntRevs" :key="index" :review = "iReview"/>
        <ReviewSection v-for="(fReview, index) in getFullRevs" :key="index" :review = "fReview"/>
    </div>
</template>

<script>
import ReviewSection from '../components/ReviewSection.vue';

export default {
    components: {
       ReviewSection,
    },
    data() {
        return {
            reviewHook: "See What Our Customers Are Saying",
        };
    },
    computed: {
        getIntRevs() {
            return this.$store.getters.getReviewsByService("Interior Refresh");
        },
        getExtRevs() {
            return this.$store.getters.getReviewsByService("Exterior Reset");
        },
        getFullRevs() {
            return this.$store.getters.getReviewsByService("Complete Detail");
        },
    },
}
</script>

<style scoped>
#rev-hook {
    text-align: center;
    font-size: 2.5rem;
    font-weight: bold;
    color: #333;
    padding: 1%;
    margin: 0;
    background-image: radial-gradient(circle, #a8d0e6, #a5def2);
    border-top: 3px solid black;
    border-bottom: 3px solid black;
}


/*Mobile Styles*/
@media only screen and (max-width: 425px){
    #rev-hook {
    font-size: 1rem;
    height: fit-content;
}
    .reviews-cont {
        display: block;
        align-items: center;
        justify-content: center;
    }
}
</style>