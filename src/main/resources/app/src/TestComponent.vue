<template>
  <div>hello my name is angelo</div>
  {{ students }}
</template>
<script>
export default {
  name: "TestComponent",
  props: {
    students: {
      type: Object
    }
  }
}
</script>