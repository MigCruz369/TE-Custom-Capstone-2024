<template>
    <h1 id="hook">{{ titleHook }}</h1>
    <div class="services-container">
        <ServiceCard v-for="(service, index) in getAllServices" :key="index" :index="index"/>
    </div>
</template>

<script>
import ServiceCard from "../components/ServiceCard.vue";

export default {
    components: {
        ServiceCard,
    },
    data() {
        return {
            titleHook: "Experience Elegance In Every Detail",
            localIndex: this.index
        };
    },
    watch: {
        index(newIndex) {
            this.localIndex = newIndex;
        },
    },
    computed: {
        getAllServices(){
            return this.$store.getters.getServices;
        },
    },
    
}
</script>
<style scoped>
.services-container {
    display:grid;
    grid-template-areas: 
    "sc1 sc2 sc3"
    ". sc4 .";
    height: 200%;
    width: 100%;
}
ServiceCard:nth-child(1) {
    grid-area: sc1;
}
ServiceCard:nth-child(2) {
    grid-area: sc2;
}
ServiceCard:nth-child(3) {
    grid-area: sc3;
}
ServiceCard:nth-child(4) {
    grid-area: sc4;
}
#hook {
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
  .services-container {
    display: flex;
    flex-direction: column;
    align-items: center;
  }

  #hook {
    font-size: 1rem;
  }
}
</style>