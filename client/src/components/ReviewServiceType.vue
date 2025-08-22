<template>
  <div class="text-decor">
  <h1 class="rev-serviceType">{{ review.serviceType }}</h1>
</div>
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
.rev-serviceType {
  text-align: center;
  font-size: 2rem;
  font-weight: bold;
  color: #333;
  margin: 0;
  
}
.text-decor {
  display: inline-block;
  height: 95%;
  width: 100%;
  border-bottom: 1px solid black;
  background-image: linear-gradient(to right, lightgrey, white);
  justify-content: center;
  align-self: center;
  padding-top: fill-available;
  margin-top: 0;
  margin-bottom: 1.5%;
  border-top-right-radius: 10px;
  border-top-left-radius: 10px;
}


@media only screen and (max-width: 425px) {
  .rev-serviceType {
    font-size: 1rem;
    text-align: center;
  }
}
</style>