<template>
    <div id="background-decor">
        <h1 id="under-construction">Sorry! Site is temporarily under construction!</h1>
        <h2 id="come-back">Try again later.</h2>
    </div>
</template>

<script>
export default {

}
</script>
<style scoped>
#background-decor {
    height: 100vh;
    width: 100%;
    background-image: radial-gradient(circle, rgba(0, 0, 0, 0.5), rgba(0, 0, 0, 0.9)), url('/img/page_under_construction.jpg');
    background-size: cover;
    background-position: center;
    background-repeat: no-repeat;
    color: white;
    display: flex;
    flex-direction: column;
    align-items: center;
    justify-content: center;
}

#under-construction {
    font-size: 3rem;
    font-weight: bold;
    text-align: center;
    padding: 1%;
}

#come-back {
    font-size: 2rem;
    text-align: center;
    padding: 1%;
}


/*Mobile Styles*/
@media only screen and (max-width: 425px){
    #background-decor {
    height: 100vh;
    width: 100%;
    background-image: radial-gradient(circle, rgba(0, 0, 0, 0.5), rgba(0, 0, 0, 0.9)), url('/img/page_under_construction.jpg');
    background-size: cover;
    background-position: center;
    background-repeat: no-repeat;
    color: white;
    display: flex;
    flex-direction: column;
    align-items: center;
    justify-content: center;
}

#under-construction {
    font-size: 2rem;
    font-weight: bold;
    text-align: center;
    padding: 1%;
}

#come-back {
    font-size: 1rem;
    text-align: center;
    padding: 1%;
}
}
</style>