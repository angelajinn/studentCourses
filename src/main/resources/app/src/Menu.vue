
<template>
  <div class ="menu"
       @mouseenter="hover = true"
       @mouseleave="hover = false"
  >
    <button
        class="dropbtn"
        @click="toggleDropdown"
    >
      <img
          :src="hover || isOpen ? 'http://localhost:3000/assets/hamburger_open.png' : 'http://localhost:3000/assets/hamburger_closed.png'"
          alt="menu"
          class="icon"
      />
    </button>
    <div class="dropdown" :class="{ show: hover || this.isOpen }">
      <a @click.prevent="goToStudents">Student</a>
      <a @click.prevent="goToCourses">Courses</a>
      <a @click.prevent="goToPrograms">Programs</a>
      <a @click.prevent="goToProfessors">Professors</a>
    </div>
  </div>
</template>

<script>
  export default {
    name: "Menu",
    data() {
      return {
        isOpen: false,
        hover: false
      };
    },
    methods: {
      toggleDropdown() {
        this.isOpen = !this.isOpen;
      },
      goToStudents() {
        this.$router.push("/students");
      },
      goToCourses() {
        this.$router.push("/courses");
      },
      goToPrograms() {
        this.$router.push("/programs");
      },
      goToProfessors() {
        this.$router.push("/professors");
      },
    }
  };
</script>

<style>
@import url('https://fonts.googleapis.com/css2?family=Rubik:ital,wght@0,300..900;1,300..900&display=swap');

body {
  background-color: #F5F7FF;
  font-family: 'Rubik', sans-serif;
  font-weight: 400;
  margin: 40px;
}

.menu {
  position: relative;
  display: inline-block;
}
.dropbtn {
  display: flex;
  justify-content: center;
  align-items: center;
  background-color: #b3dcfe;
  height: 55px;
  width: 55px;
  border-radius: 9px;
  border: none;
  position:absolute;
  box-shadow: 0 4px 8px rgba(0,0,0,0.1);
}

.dropdown {
  background-color: #b3dcfe;
  height: 190px;
  width: 157px;
  top: 85px;
  border-radius: 9px;
  flex-direction: column;
  position: absolute;

  /* Hidden state */
  max-height: 0;
  overflow: hidden;
  opacity: 0;
  transition: max-height 0.3s ease, opacity 0.3s ease;
  cursor: pointer;
}

.dropdown.show {
  max-height: 400px; /* big enough to fit links */
  opacity: 1;
}

.dropdown a {
  color: #275E8B;
  padding: 10px 18px;
  display: block;
  text-decoration: none;
}

.dropdown a:hover {
  font-weight: bold;
}

.dropdown a:first-child{
  margin-top: 18px;
}

</style>