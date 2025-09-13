
<template>
  <div id ="app">
    <Menu />
    <router-view />
  </div>
</template>

<script>

import Menu from "./Menu.vue"

export default {
  name: "App",
  components: {
    Menu
  },
};
</script>