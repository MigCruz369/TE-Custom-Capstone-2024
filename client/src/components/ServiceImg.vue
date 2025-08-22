<template>
  <img class="srvc-img" :src="serviceImages[index]" alt="Service Image" />
</template>

<script>
export default {
    props: {
        index: {
            type: Number,
            required: true
        },
    },
    data() {
        return {
            serviceImages: ["/img/exterior_service_img.png","/img/interior_service_img.png","/img/full_detail_img.png","img/paint_correction_service.png"],
        };
    },
}
</script>

<style scoped>
.srvc-img {
    border-radius: 5px;
    max-height: 25vh;
    max-width: 35vh;
}
</style>