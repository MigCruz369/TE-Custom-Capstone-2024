<template>
    <img class="rev-img" :src="getImageURL" alt="Customer Review Image" :review="review"/>
</template>

<script>
export default {
    props: {
        review: {
            type: Object,
            required: true,
        },
    },
    data() {
        return {
            revImgArr: ["/img/exterior_service_img.png", "/img/interior_service_img.png", "/img/full_detail_img.png"]
        };
    },
    computed: {
        getImageURL() {

            if (this.review.serviceType === "Exterior Reset") {
                return this.revImgArr[0];
            } else if (this.review.serviceType === "Interior Refresh") {
                return this.revImgArr[1];
            } else {
                return this.revImgArr[2];
            }
        }
    },
}
</script>

<style scoped>
.rev-img {
    border-radius: 10px;
    max-height: 30vh;
    max-width: 35vw;
}

@media only screen and (max-width: 425px) {
    .rev-img {
        max-height: 30vh;
        max-width: 80vw;
        margin-bottom: 3%;
    }
}
</style>