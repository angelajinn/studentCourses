

<template>
<div>

  <div class = "topbar">
    <Menu />
    <div class ="search-bar">
      <button class="search-button" @click="searchProfessorByName">
        <img src="http://localhost:3000/assets/search.png" alt="" class="icon" />
      </button>
      <div class ="search-input">
        <input type="text" v-model="searchProfessorNameInput"
               placeholder="Search for professor..."
               @input="searchProfessorByName"
        />
        <ul v-if="searchProfessorNameInput.trim().length > 0">
          <li v-for="c in searchedProfessors" :key="c.id" class="search-item" @click="showSelectedProfessor(c)">
            {{ c.name }}
          </li>
          <li v-if="searchedProfessors.length === 0">
            <p>No results</p>
          </li>
        </ul>
      </div>
    </div>
  </div>

  <div class="content">
    <div class="page-name">Professors</div>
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
      <button class="button" @click="createProfessorModal = true">Add Professor</button>
    </div>

    <div class="middle-wrapper">
      <div class="table-wrapper">
        <table>
          <thead>
          <tr>
            <th>First Name</th>
            <th>Last Name</th>
            <th>Courses</th>
            <th>Actions</th>
          </tr>
          </thead>
          <tbody>
          <tr v-for="p in this.getAllProfessors" :key="p.id">
            <td>{{ p.firstName }}</td>
            <td>{{ p.lastName }}</td>
            <td>
              <ul>
                <li v-for="course in p.courses" :key="course.id">
                  {{course.course.name}}
                </li>
              </ul>
            </td>
            <td>
              <div class="action-button-wrapper">
                <button class="action-button" @click="editProfessor(p)">Edit Professor</button>
<!--
                <button class="action-button"  @click="deleteProgram(p)">Delete Professor</button>
-->
              </div>
            </td>
          </tr>
          </tbody>
        </table>
      </div>

      <div class="form-wrapper">
        <div class="create-professor-form" v-if="!professorCreated && createProfessorModal">
          <h3>Create Professor</h3>
          <form @submit.prevent="createProfessor">
            <div class="form-row">
              <div class="form-group">
                <label for="programName">First name:</label>
                <input type="text" required placeholder="first name..." v-model="newProfessor.firstName">
              </div>

              <div class="form-group">
                <label for="programName">Last name:</label>
                <input type="text" required placeholder="last name..." v-model="newProfessor.lastName">
              </div>

            </div>
            <button type="submit">Create Professor</button>
            <button class="cancel-button" @click="createProfessorModal = false">Cancel</button>
          </form>
        </div>

        <div class="addCourses" v-if="professorCreated && addCoursesModal && !coursesAdded">
          <h3>Add Courses</h3>
          <form @submit.prevent="enrollCourses">
            <div class="form-group">
              <label for="courses">Course(s):</label>
              <multiselect v-model="coursesToAdd" :options="this.getAllCourses" :searchable="true"
                           :multiple="true" :close-on-select="false" :preserve-search="true"
                           placeholder="Select course(s)" label="name" track-by="id"
              />
            </div>
            <button type="submit">Add Courses</button>
            <button class="cancel-button" @click="addCoursesModal = false">Cancel</button>
          </form>
        </div>

        <!--
                <div class="profile" v-if="showProfessorProfile">
                  <h3>Program Info</h3>
                  <p>Name: {{showProgramProfile.name}}</p>
                  <p> Number of Students Enrolled: {{getStudentCount(showProgramProfile.id)}} </p>
                  <button @click="editProgram(showProgramProfile)">Edit</button>
                  <button @click="deleteProgram(showProgramProfile)">Delete</button>
                  <button @click="showProgramProfile = null">Close</button>
                </div>
-->
                <div class="create-form" v-if="editingProfessor">
                  <h3>Edit Professor</h3>
                  <form @submit.prevent="updateProfessor">
                    <div class="form-row">
                      <div class="form-group">
                        <label for="firstName">First name:</label>
                        <input type="text" required placeholder="first name..." v-model="editingProfessor.firstName">
                      </div>

                      <div class="form-group">
                        <label for="lastName">Last name:</label>
                        <input type="text" placeholder="last name..." v-model="editingProfessor.lastName">
                      </div>
                    </div>
                    <button type="submit">Update Professor</button>
                    <button class="cancel-button" @click="editingProfessor = null">Cancel</button>
                  </form>
                </div>

              </div>
    </div>
  </div>

</div>
</template>

<script>
import Menu from "./Menu.vue";
import Multiselect from "vue-multiselect";
import "vue-multiselect/dist/vue-multiselect.min.css";
import {mapActions, mapGetters} from "vuex";

export default {
  name: "App",
  components: {Multiselect, Menu},
  data() {
    return {
      newProfessor: {
        firstName: '',
        lastName: '',
        course: [],
      },
      editingProfessor: null,
      coursesToAdd: [],
      professorId: '',
      addCoursesModal: false,
      coursesAdded: false,
      searchProfessorNameInput: '',
      searchedProfessors: [],
      createProfessorModal: false,
      showProfessorProfile: null,
      professorCreated: false,
      professorUpdated: false,
    }
  },
  created() {
    this.fetchProfessors();
    this.fetchCourses();
  },
  computed: {
    ...mapGetters("professors", [
        "getAllProfessors"
    ]),
    ...mapGetters("courses", [
        "getAllCourses"
    ])
  },
  methods: {
    ...mapActions("professors", [
        "fetchProfessors",
    ]),
    ...mapActions("courses", [
        "fetchCourses",
    ]),
    async searchProfessorByName() {
      // Empty search input, don't display search dropdown
      if (this.searchProfessorNameInput.trim() === "") {
        this.searchedProfessors = [];
        return;
      }
      const response = await fetch(`/api/program/search?input=${this.searchProfessorNameInput}`, {
        method: "GET",
        headers: {
          "Content-Type": "application/json",
        },
      })
      this.searchedProfessors = await response.json();
    },
    async createProfessor() {
      let response = await fetch("/api/professor", {
        method: "POST",
        headers: {
          "Content-Type": "application/json",
        },
        body: JSON.stringify({
          firstName: this.newProfessor.firstName,
          lastName: this.newProfessor.lastName,
          course: this.newProfessor.course.map((course) => course.id),
        }),
      });
      const data = await response.json();
      this.professorId = data.id;
      this.professorCreated = true;
      this.addCoursesModal = true;
      this.newProfessor = {firstName:'', lastName: '', course: []};
    },
    async enrollCourses() {
      let response = await fetch(`/api/professorCourses/${this.professorId}/create`, {
        method: "POST",
        headers: {
          "Content-Type": "application/json",
        },
        body: JSON.stringify({
          courseIds: this.coursesToAdd.map((course) => course.id)
        }),
      })
      await response.json();
      this.coursesToAdd = [];
      this.coursesAdded = true;
      await this.fetchProfessors();
    },
    editProfessor(professor) {
      this.editingProfessor = {...professor};
    },
    async updateProfessor() {
      const tempProfessor = {
        ...this.editingProfessor,
      };
      let response = await fetch(`/api/professor/${this.editingProfessor.id}`, {
        method: "PUT",
        headers: {
          "Content-Type": "application/json",
        },
        body: JSON.stringify(tempProfessor),
      })
      await response.json();
      this.professorUpdated = true;
      this.editingProfessor = null;
      await this.fetchProfessors();
    }
  },

}

</script>

<style>

</style>