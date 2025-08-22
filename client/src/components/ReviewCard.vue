<template>
    <div class="rev-card-cont">
        <ReviewUser class="usrs" :review="review" />
        <ReviewDescription class="desc-rev" :review="review" />
    </div>
</template>

<script>
import ReviewDescription from '../components/ReviewDescription.vue';
import ReviewUser from '../components/ReviewUser.vue';

export default {
    props: {
        review: {
            type: Object,
            required: true,
        },
    },
    components: {
        ReviewDescription,
        ReviewUser,
    },
    data() {
        return {};
    },
}
</script>

<style scoped>
.rev-card-cont {
    display: flex;
    flex-direction: column;
    align-items: center;
    justify-self: center;
    background-color: #F0F0F0;
    border-radius: 5px;
    width: 50%;
    box-shadow: 0 4px 8px rgba(0, 0, 0, 0.3);
}

@media only screen and (max-width: 425px){
        .rev-card-cont {
    display: grid;
    grid-template-areas: 
        "usr"
        "desc";
    width: 90%;
    margin: 2%;
}
    .usrs {
        grid-area: usr;
        width: 100%;
    }
    .desc-rev {
        grid-area: desc;
        width: 80%;
        height: fit-content;
    }
}
</style>