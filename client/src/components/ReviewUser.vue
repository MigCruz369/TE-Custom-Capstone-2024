<template>
    <h1 class="rev-username">@{{ review.username }}</h1>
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
.rev-username {
    font-size: large;
    font-weight: bold;
    color: #333;
    text-decoration: underline;
}

@media only screen and (max-width: 425px) {
    .rev-username {
        font-size: medium;
        text-align: center;
    }
    
}

</style>