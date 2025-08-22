<template>
  <h1 class="title-ser"> {{serviceNames[index]}}</h1>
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
        serviceNames() {
            return this.$store.getters.getServiceNames;
        },
    },
}
</script>

<style scoped>
h1 {
    text-align: center;
    font-size: 2rem;
    font-weight: bold;
    color: #333;
    padding: 1%;
    margin: 0;
}

@media only screen and(max-width: 425px) {
    .title-ser {
        font-size: 1rem;
    }
    
}
</style>