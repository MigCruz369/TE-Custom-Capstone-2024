<template>
  <div id="footer">
    <h1>Ibex Cleaning Solutions</h1>
    <p>&copy; 2024-2026 Ibex Holding Solutions</p>
    <p>All rights reserved.</p> 
  </div>
</template>

<script>
export default {

}
</script>

<style scoped>
#footer {
  display: flex;
  flex-direction: row;
  align-items: center;
  justify-content: center;
  background-color: #333;
  color: white;
  width: 100%;
}
p {
  margin: 0 0 0 .5rem;
  font-size: xx-small;
}
h1 {
  margin: 0 0 0 .5rem;
  font-size: small;
}


@media only screen and (max-width: 425px) {
  #footer {
    flex-direction: column;
    align-items: center;
  }
  h1 {
    font-size: medium;
  }
  p {
    font-size: x-small;
  }
  
}
</style>
