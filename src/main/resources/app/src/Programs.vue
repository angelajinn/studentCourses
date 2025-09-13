

<template>
  <div>
    <div class = "topbar">
      <Menu />
      <div class ="search-bar">
        <button class="search-button" @click="searchProgramByName">
          <img src="http://localhost:3000/assets/search.png" alt="" class="icon" />
        </button>
        <div class ="search-input">
          <input type="text" v-model="searchCourseNameInput"
                 placeholder="Search for courses..."
                 @input="searchProgramByName"
          />
          <ul v-if="searchCourseNameInput.trim().length > 0">
            <li v-for="c in searchedCourses" :key="c.id" class="search-item" @click="showSelectedPrograms(c)">
              {{ c.name }}
            </li>
            <li v-if="searchedCourses.length === 0">
              <p>No results</p>
            </li>
          </ul>
        </div>
      </div>
    </div>

    <div class="content">
      <div class="page-name">Programs</div>
      <div class="filters">
        <h3>Filter by:</h3>
        <div class="filter-fields">
<!--
          <input class="form-control" v-model="filter.name" placeholder="name" @input="this.fetchFilteredPrograms(this.filter)"/>
-->
          <!--          <input class="form-control" v-model="filter.enrolledNumber" placeholder="last name" @input="this.fetchFilteredCourses(this.filter)"/>
                    <input class="form-control" v-model="filter.average" placeholder="gpa" @input="this.fetchFilteredCourses(this.filter)"/>
                    <button class="button" @click="clearFilters">Clear</button>-->
        </div>
        <button class="button" @click="createCourseModal = true">Add Programs</button>
      </div>

      <div class="middle-wrapper">
        <div class="table-wrapper">
          <table>
            <thead>
            <tr>
              <th>Name</th>
              <th>Number of Students</th>
              <th>Actions</th>
            </tr>
            </thead>
            <tbody>
            <tr v-for="p in this.getAllPrograms.slice().reverse()" :key="p.id">
              <td>{{ p.name }}</td>
              <td>number</td>
              <td>
                <div class="action-button-wrapper">
                  <button class="action-button" @click="editProgram(p)">Edit Program</button>
                  <button class="action-button"  @click="deleteProgram(p)">Delete Program</button>
                </div>
              </td>
            </tr>
            </tbody>
          </table>
        </div>
      </div>
    </div>
  </div>

</template>

<script>
import Menu from "./Menu.vue";
import {mapActions, mapGetters} from "vuex";

export default {
  name: "App",
  components: {Menu},
  data() {
    return {
      filter: {
        name: ''
      },
      newCourse: {
        name: ''
      },
      studentCount: [],
      searchCourseNameInput: '',
      searchedCourses: [],
      createCourseModal: false,
      editingCourse: null,
      showCourseProfile: null,
    }
  },
  created() {
    this.fetchPrograms();
  },
  computed: {
    ...mapGetters("programs", [
        "getAllPrograms",
    ])
  },
  methods: {
    ...mapActions("programs", [
        "fetchPrograms",
    ]),

  }
}
</script>

<style>

</style>