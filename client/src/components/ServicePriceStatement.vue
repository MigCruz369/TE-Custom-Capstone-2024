<template>
    <h2 class="service-price-statement">
        {{ servicePriceStatements[index] }}
        <br>
        <p class="price" v-show="index == 2">${{ getStartingPriceFull }}</p>
        <p class="price" v-show="index == 1">${{ getStartingPriceInt }}</p>
        <p class="price" v-show="index == 0">${{ getStartingPriceExt }}</p>
    </h2>
</template>

<script>

export default {
    props: {
        index: {
            type: Number,
            required: true
        },
    },
    computed: {
        servicePriceStatements() {
            return this.$store.getters.getServicePriceStatements;
        },
        getStartingPriceInt() {
            return this.$store.getters.getServiceRates[1] * 4;
        },
        getStartingPriceExt() {
            return this.$store.getters.getServiceRates[0] * 3;
        },
        getStartingPriceFull() {
            return this.$store.getters.getServiceRates[2] * 5;
        },
    },
}
</script>

<style scoped>
.service-price-statement {
    font-size: 1.5rem;
    font-weight: bold;
    color: #333;
    margin-top: 2%;
    text-align: center;
}
.price {
    font-size: 3rem;
    margin-top: 3%;
    margin-bottom: 3%;
}

@media screen and (max-width: 425px) {
    .service-price-statement {
        font-size: 1.2rem;
    }
    .price {
        font-size: 2.5rem;
    }
    
}
</style>