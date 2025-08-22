<template>
    <p class="rev-desc">{{ review.description }} </p>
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
        return {};
    },
}
</script>

<style scoped>
.rev-desc {
    font-size: medium;
    justify-content: center;
    align-items: center;
    color: #555;
    margin: 1rem;
}
@media only screen and (max-width: 425px) {
    .rev-desc {
        font-size: small;
        text-align: center;
}
}
</style>