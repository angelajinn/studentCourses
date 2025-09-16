

<template>
  <div>
    <div class = "topbar">
      <Menu />
      <div class ="search-bar">
        <button class="search-button" @click="searchCourseByName">
          <img src="http://localhost:3000/assets/search.png" alt="" class="icon" />
        </button>
        <div class ="search-input">
          <input type="text" v-model="searchCourseNameInput"
                 placeholder="Search for courses..."
                 @input="searchCourseByName"
          />
          <ul v-if="searchCourseNameInput.trim().length > 0">
            <li v-for="c in searchedCourses" :key="c.id" class="search-item" @click="showSelectedCourse(c)">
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
      <div class="page-name">Courses</div>
      <div class="filters">
        <h3>Filter by:</h3>
        <div class="filter-fields">
<!--
          <input class="form-control" v-model="filter.name" placeholder="name" @input="this.fetchFilteredCourses(this.filter)"/>
-->
          <input class="form-control" v-model="filter.minAverage" placeholder="min average (0)" @input="this.fetchFilteredCourses(this.filter)"/>
          <input class="form-control" v-model="filter.maxAverage" placeholder="max average (100)" @input="this.fetchFilteredCourses(this.filter)"/>
        </div>
        <button class="button" @click="createCourseModal = true">Add Course</button>
      </div>

      <div class="middle-wrapper">
        <div class="table-wrapper">
          <table>
            <thead>
            <tr>
              <th>Name</th>
              <th>Number of Students</th>
              <th>Average Grade</th>
              <th>Actions</th>
            </tr>
            </thead>
            <tbody>
            <tr v-for="c in this.getFilteredCourses.slice().reverse()" :key="c.id">
              <td>{{ c.name }}</td>
              <td>{{ getStudentCount(c.id) }}</td>
              <td>{{ getAverageGrade(c.id)?.toFixed(2) }}</td>
              <td>
                <div class="action-button-wrapper">
                  <button class="action-button" @click="editCourse(c)">Edit Course</button>
                  <button class="action-button"  @click="deleteCourse(c)">Delete Course</button>
                </div>
              </td>
            </tr>
            </tbody>
          </table>
        </div>

        <div class="form-wrapper">
          <div class="create-course-form" v-if="createCourseModal">
            <h3>Create Course</h3>
            <form @submit.prevent="createCourse">
              <div class="form-row">
                  <div class="form-group">
                    <label for="courseName">Course name:</label>
                    <input type="text" required placeholder="course name..." v-model="newCourse.name">
                  </div>
              </div>
              <button type="submit">Create Course</button>
              <button class="cancel-button" @click="createCourseModal = false">Cancel</button>
            </form>
          </div>

          <div class="profile" v-if="showCourseProfile">
            <h3>Course Info</h3>
            <p>Name: {{showCourseProfile.name}}</p>
            <p>Number of Students Enrolled: {{this.getStudentCount(showCourseProfile.id)}} </p>
            <p>Average Grade: {{this.getAverageGrade(showCourseProfile.id)}} </p>
            <button @click="editCourse(showCourseProfile)">Edit</button>
            <button @click="showCourseProfile = null">Close</button>
          </div>

          <div class="create-form" v-if="editingCourse">
            <h3>Edit Course</h3>
            <form @submit.prevent="updateCourse">
              <div class="form-row">
                <div class="form-group">
                  <label for="courseName">Course name:</label>
                  <input type="text" required placeholder="course name..." v-model="editingCourse.name">
                </div>
              </div>
              <button type="submit">Update Course</button>
              <button class="cancel-button" @click="editingCourse = null">Cancel</button>
            </form>
          </div>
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
/*
        name: '',
*/
        minAverage: '',
        maxAverage: '',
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
    this.fetchCourses();
    this.fetchFilteredCourses(this.filter);
  },
  computed: {
    ...mapGetters("courses", [
        "getAllCourses",
        "getStudentCount",
        "getAverageGrade",
        "getFilteredCourses"
    ])
  },
  methods: {
    ...mapActions("courses", [
        "fetchCourses",
        "fetchStudentCount",
        "fetchAverageGrade",
        "fetchFilteredCourses"
    ]),
    async searchCourseByName() {
      if (this.searchCourseNameInput.trim() === "") {
        this.searchedCourses= [];
        return;
      }
      const response = await fetch(`/api/course/search?input=${this.searchCourseNameInput}`, {
        method: "GET",
        headers: {
          "Content-Type": "application/json",
        },
      })
      this.searchedCourses = await response.json();
    },
    async createCourse() {
      let response = await fetch(`/api/course`, {
        method: "POST",
        headers: {
          "Content-Type": "application/json",
        },
        body: JSON.stringify({
          name: this.newCourse.name
        }),
      });
      await response.json();
      this.createCourseModal = false;
      await this.fetchCourses();
    },
    editCourse(course) {
      this.editingCourse = {...course};
    },
    async updateCourse() {
      const tempCourse = {
        ...this.editingCourse
      };
      let response = await fetch(`/api/course/${this.editingCourse.id}`, {
        method: "PUT",
        headers: {
          "Content-Type": "application/json",
        },
        body: JSON.stringify(tempCourse),
      })
      await response.json();
      this.editingCourse = null;
      await this.fetchCourses();
      // await this.fetchFilteredCourses(this.filter);
    },
    showSelectedCourse(course) {
      this.showCourseProfile = course;
      this.searchCourseNameInput = '';
    },
    deleteCourse(course) {
      fetch(`/api/course/${course.id}`, {
        method: "DELETE",
        headers: {
          "Content-Type": "application/json",
        },
      })
      this.fetchCourses();
    }
  }
}
</script>

<style>

</style>