

<template>
  <div>
    <div class = "topbar">
      <Menu />
      <div class ="search-bar">
        <button class="search-button" @click="searchProgramByName">
          <img src="http://localhost:3000/assets/search.png" alt="" class="icon" />
        </button>
        <div class ="search-input">
          <input type="text" v-model="searchProgramNameInput"
                 placeholder="Search for programs..."
                 @input="searchProgramByName"
          />
          <ul v-if="searchProgramNameInput.trim().length > 0">
            <li v-for="c in searchedPrograms" :key="c.id" class="search-item" @click="showSelectedProgram(c)">
              {{ c.name }}
            </li>
            <li v-if="searchedPrograms.length === 0">
              <p>No results</p>
            </li>
          </ul>
        </div>
      </div>
    </div>

    <div class="content">
      <div class="page-name">Programs</div>
      <div class="filters">
<!--        <h3>Filter by:</h3>-->
        <div class="filter-fields">
<!--
          <input class="form-control" v-model="filter.name" placeholder="name" @input="this.fetchFilteredPrograms(this.filter)"/>
-->
          <!--          <input class="form-control" v-model="filter.enrolledNumber" placeholder="last name" @input="this.fetchFilteredCourses(this.filter)"/>
                    <input class="form-control" v-model="filter.average" placeholder="gpa" @input="this.fetchFilteredCourses(this.filter)"/>
                    <button class="button" @click="clearFilters">Clear</button>-->
        </div>
        <button class="button" @click="createProgramModal = true">Add Programs</button>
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
            <tr v-for="p in this.getPaginatedPrograms" :key="p.id">
              <td>{{ p.name }}</td>
              <td>{{ getStudentCount(p.id) }}</td>
              <td>
                <div class="action-button-wrapper">
                  <button class="action-button" @click="editProgram(p)">Edit Program</button>
                  <button class="action-button"  @click="deleteProgram(p)">Delete Program</button>
                </div>
              </td>
            </tr>
            </tbody>
          </table>

          <div class="pagination">
            <button @click="prevPage" :disabled="page ===0">Prev</button>
            <span> Page {{page + 1 }} of {{ totalPages }}</span>
            <button @click="nextPage" :disabled="page >= totalPages -1">Next</button>
          </div>
        </div>

        <div class="form-wrapper">
          <div class="create-course-form" v-if="createProgramModal">
            <h3>Create Program</h3>
            <form @submit.prevent="createProgram">
              <div class="form-row">
                <div class="form-group">
                  <label for="programName">Program name:</label>
                  <input type="text" required placeholder="program name..." v-model="newProgram.name">
                </div>
              </div>
              <button type="submit">Create Program</button>
              <button class="cancel-button" @click="createProgramModal = false">Cancel</button>
            </form>
          </div>

          <div class="profile" v-if="showProgramProfile">
            <h3>Program Info</h3>
            <p>Name: {{showProgramProfile.name}}</p>
            <p> Number of Students Enrolled: {{getStudentCount(showProgramProfile.id)}} </p>
            <button @click="editProgram(showProgramProfile)">Edit</button>
            <button @click="deleteProgram(showProgramProfile)">Delete</button>
            <button @click="showProgramProfile = null">Close</button>
          </div>

          <div class="create-form" v-if="editingProgram">
            <h3>Edit Program</h3>
            <form @submit.prevent="updateProgram">
              <div class="form-row">
                <div class="form-group">
                  <label for="courseName">Program name:</label>
                  <input type="text" required placeholder="course name..." v-model="editingProgram.name">
                </div>
              </div>
              <button type="submit">Update Program</button>
              <button class="cancel-button" @click="editingProgram = null">Cancel</button>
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
        name: ''
      },
      newProgram: {
        name: ''
      },
      studentCount: [],
      searchProgramNameInput: '',
      searchedPrograms: [],
      createProgramModal: false,
      editingProgram: null,
      showProgramProfile: null,

      page: 0,
      size: 7,
    }
  },
  created() {
    this.fetchPrograms();
  },
  computed: {
    ...mapGetters("programs", [
        "getAllPrograms",
        "getStudentCount",
        "getTotalCount",
        "getPaginatedPrograms"
    ]),
    totalPages() {
      return Math.ceil(this.getTotalCount / this.size);
    }
  },
  mounted() {
    this.fetchData();
  },
  methods: {
    ...mapActions("programs", [
      "fetchPrograms",
      "fetchPaginatedPrograms",
      "fetchStudentCount",
    ]),
    async searchProgramByName() {
      if (this.searchProgramNameInput.trim() === "") {
        this.searchedPrograms = [];
        return;
      }
      const response = await fetch(`/api/program/search?input=${this.searchProgramNameInput}`, {
        method: "GET",
        headers: {
          "Content-Type": "application/json",
        },
      })
      this.searchedPrograms = await response.json();
    },
    async fetchData() {
      await this.fetchPaginatedPrograms({ page: this.page, size: this.size });
    },
    prevPage() {
      if (this.page > 0) {
        this.page--;
        this.fetchData();
      }
    },
    nextPage() {
      if (this.page < this.totalPages - 1) {
        this.page++;
        this.fetchData();
      }
    },
    async createProgram() {
      let response = await fetch(`/api/program`, {
        method: "POST",
        headers: {
          "Content-Type": "application/json",
        },
        body: JSON.stringify({
          name: this.newProgram.name
        }),
      });
      await response.json();
      this.createProgramModal = false;
      await this.fetchPrograms();
    },
    editProgram(program) {
      this.editingProgram = {...program};
    },
    async updateProgram() {
      const tempProgram = {
        ...this.editingProgram
      };
      let response = await fetch(`/api/program/${this.editingProgram.id}`, {
        method: "PUT",
        headers: {
          "Content-Type": "application/json",
        },
        body: JSON.stringify(tempProgram),
      })
      await response.json();
      this.editingProgram = null;
      await this.fetchPrograms();
    },
    showSelectedProgram(program) {
      this.showProgramProfile = program;
      this.searchProgramNameInput = '';
    },
    deleteProgram(program) {
      fetch(`/api/program/${program.id}`, {
        method: "DELETE",
        headers: {
          "Content-type": "application/json",
        },
      })
      this.fetchPrograms();
    },
  }
}
</script>

<style>
.table-wrapper {
  width: 100%;
  max-width: 1240px;
  max-height: 670px; /* Maximum height */
  overflow-y: auto; /* Enable scrolling for excess rows */
  display: flex;
  border-radius: 15px;
  flex-direction: column;
}

.pagination {
  display: flex;
  justify-content: center;
  align-items: center;
  margin-top: 1rem;
  gap: 1rem;
}

.pagination button {
  background-color: #b3dcfe;
  border: none;
  margin-top: 5px;
  margin-bottom: 5px;
  padding: 5px;
  border-radius: 5px;
  font-family: 'Rubik', sans-serif;
  box-shadow: 0 2px 4px rgba(39, 94, 139, 0.42);
}
.pagination button:hover {
  background-color: #275E8B;
  color: #b3dcfe;
}
</style>