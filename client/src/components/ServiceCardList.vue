<template>
    <ul>
      <li class="list-items" v-for="(component) in serviceComponents[index]" :key="component">{{ component }}</li>
    </ul>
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
    serviceComponents() {
      return this.$store.getters.getServiceComponents;
    },
  },
}

</script>

<style scoped>
.list-items {
  list-style-image: url("/icons/check_mark_list_item_bullets.svg");
  text-align: start;
  align-content: center;
  justify-content: center;
  font-size: small;
  padding: 0;
  margin: 0.6rem;
}

@media only screen and (max-width: 425px) {
  .list-items {
    font-size: small;
    margin: 0.2rem;
  }
  
}

</style>