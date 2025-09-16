<template>
  <div>
    <div class = "topbar">
      <Menu />
      <div class ="search-bar">
        <button class="search-button" @click="searchStudentByName">
          <img src="http://localhost:3000/assets/search.png" alt="" class="icon" />
        </button>
        <div class ="search-input">
          <input type="text" v-model="searchStudentNameInput"
                 placeholder="Search for students..."
                 @input="searchStudentByName"
          />
          <ul class="search-results" v-if="searchStudentNameInput.trim().length > 0">
            <li v-for="s in searchedStudents" :key="s.id" class="search-item" @click="showSelectedStudent(s)">
              <span class="student-name"> {{ s.firstName }} {{ s.lastName }} </span>
            </li>
            <li v-if="searchedStudents.length === 0" class="no-results">
              <p>No results</p>
            </li>
          </ul>
        </div>
      </div>
    </div>

    <div class="content">
      <div class="page-name">Students</div>
      <div class="filters">
        <h3>Filter by:</h3>
        <div class="filter-fields">
          <input class="form-control" v-model="filter.firstName" placeholder="first name" @input="this.fetchFilteredStudents(this.filter)"/>
          <input class="form-control" v-model="filter.lastName" placeholder="last name" @input="this.fetchFilteredStudents(this.filter)"/>
          <input class="form-control" v-model="filter.gpa" placeholder="gpa" @input="this.fetchFilteredStudents(this.filter)"/>
          <select class="form-control" v-model="filter.programId" @change="this.fetchFilteredStudents(this.filter)">
            <option disabled value="">program</option>
            <option v-for="program in this.getAllPrograms()" :key="program.id" :value="program.id">
              {{ program.name }}
            </option>
          </select>
          <button class="button" @click="clearFilters">Clear</button>
        </div>
        <button class="button" @click="createStudentModal = true">Add Student</button>
      </div>

      <div class="middle-wrapper">
        <div class="table-wrapper">
          <table>
            <thead>
            <tr>
              <th>First Name</th>
              <th>Last Name</th>
              <th>Date of Birth</th>
              <th>GPA</th>
              <th>Program</th>
              <th>Courses</th>
              <th>Actions</th>
            </tr>
            </thead>
            <tbody>
            <tr v-for="s in this.getFilteredStudents.slice().reverse()" :key="s.id">
              <td>{{ s.firstName }}</td>
              <td>{{ s.lastName }}</td>
              <td>{{ s.dateOfBirth }}</td>
              <td>{{ s.gpa }}</td>
              <td>{{ s.program ? s.program.name : 'N/A' }}</td> <!-- Handle Program association -->
              <td>
                <ul>
                  <li v-for="course in s.courses" :key="course.id">
                    {{course.course.name}}
                  </li>
                </ul>
              </td>
              <td>
                <div class="action-button-wrapper">
                  <button class="action-button" @click="editStudent(s)">Edit Student</button>
                  <button class="action-button" @click="editCourses(s)">Edit Courses</button>
                  <button class="action-button" v-if="s.courses.length > 0" @click="editGrades(s)">Edit Grades</button>
                  <button class="action-button"  @click="deleteStudent(s)">Delete Student</button>
                </div>
              </td>
            </tr>
            </tbody>
          </table>
        </div>

        <div class="form-wrapper">
          <div class="create-student-form" v-if="!studentCreated && createStudentModal">
            <h3>Create Student</h3>
            <form @submit.prevent="createStudent">
              <div class="form-row">
                <div class="form-group">
                  <label for="firstName">First name:</label>
                  <input type="text" required placeholder="first name..." v-model="newStudent.firstName">
                </div>

                <div class="form-group">
                  <label for="lastName">Last name:</label>
                  <input type="text" placeholder="last name..." v-model="newStudent.lastName">
                </div>

                <div class="form-group">
                  <label for="dateOfBirth">Date of birth:</label>
                  <input type="date" placeholder="dob..." v-model="newStudent.dateOfBirth">
                </div>

                <div class="form-group">
                  <label for="gpa">GPA:</label>
                  <input type="number" placeholder="gpa..." v-model="newStudent.gpa">
                </div>

                <div class="form-group">
                  <label for="program">Program:</label>
                  <select v-model="newStudent.program">
                    <option disabled value="">Select program</option>
                    <option v-for="program in this.getAllPrograms()" :key="program.id" :value="program.id">
                      {{ program.name }}
                    </option>
                  </select>
                </div>

              </div>
              <button type="submit">Create Student</button>
              <button class="cancel-button" @click="createStudentModal = false">
                Cancel
              </button>
            </form>
          </div>

          <div class="addCourses" v-if="studentCreated && addCoursesModal && !coursesAdded">
            <h3>Add Courses</h3>
            <form @submit.prevent="enrollCourses">
              <div class="form-group">
                <label for="courses">Course(s):</label>
                <multiselect v-model="coursesToAdd" :options="this.getAllCourses()" :searchable="true"
                             :multiple="true" :close-on-select="false" :preserve-search="true"
                             placeholder="Select course(s)" label="name" track-by="id"
                />
              </div>
              <button type="submit">Add Courses</button>
              <button class="cancel-button" @click="addCoursesModal = false">
                Cancel
              </button>
            </form>
          </div>

          <div class="addGrades" v-if="studentCreated && coursesAdded && addGradesModal && this.getStudentEnrolledCourses().length > 0">
            <h3>Add Grades</h3>
            <form @submit.prevent="addGrades">
              <div class="form-group">
                <label v-for="course in this.getStudentEnrolledCourses()" :key="course.id" class="grade-input">
                  {{ course.name }}
                  <input type="number" placeholder="grade..." v-model="gradesToAdd[course.id]">
                </label>
              </div>
              <button type="submit">Submit Grades</button>
              <button class="cancel-button" @click="addGradesModal = false">
                Cancel
              </button>
            </form>
          </div>

          <div class="profile" v-if="showStudentProfile">
            <h3>Student Info</h3>
            <p>First Name: {{showStudentProfile.firstName}}</p>
            <p>Last Name: {{showStudentProfile.lastName}}</p>
            <p>DOB: {{showStudentProfile.dateOfBirth}}</p>
            <p>GPA: {{showStudentProfile.gpa}}</p>
            <p>Program: {{showStudentProfile.program.name }}</p>
            <button @click="editStudent(showStudentProfile)">Edit Student</button>
            <button @click="deleteStudent(showStudentProfile)">Delete Student</button>
            <button @click="showStudentProfile = null">Close</button>
          </div>

          <div class="create-form" v-if="editingStudent">
            <h3>Edit Student</h3>
            <form @submit.prevent="updateStudent">
              <div class="form-row">
                <div class="form-group">
                  <label for="firstName">First name:</label>
                  <input type="text" required placeholder="first name..." v-model="editingStudent.firstName">
                </div>

                <div class="form-group">
                  <label for="lastName">Last name:</label>
                  <input type="text" placeholder="last name..." v-model="editingStudent.lastName">
                </div>

                <div class="form-group">
                  <label for="dateOfBirth">Date of birth:</label>
                  <input type="date" placeholder="dob..." v-model="editingStudent.dateOfBirth">
                </div>

                <div class="form-group">
                  <label for="gpa">GPA:</label>
                  <input type="number" placeholder="gpa..." v-model="editingStudent.gpa">
                </div>

                <div class="form-group">
                  <label for="program">Program:</label>
                  <select v-model="editingStudent.program">
                    <option disabled value="">Select program</option>
                    <option v-for="program in this.getAllPrograms()" :key="program.id" :value="program.id">
                      {{ program.name }}
                    </option>
                  </select>
                </div>
              </div>
              <button type="submit">Update Student</button>
              <button type="button" @click="cancelUpdateStudent">Cancel</button>
            </form>
          </div>

          <div class="create-form" v-if="coursesEdited">
            <h3>Edit Courses</h3>
            <form @submit.prevent="updateCourses">
              <div class="form-row">
                <div class="form-group">
                  <label for="courses">Course(s):</label>
                  <multiselect v-model="editingCourses.course" :options="this.getAllCourses()" :searchable="true"
                               :multiple="true" :close-on-select="false" :preserve-search="true"
                               placeholder="Select course(s)" label="name" track-by="id"
                  />
                </div>
              </div>
              <button type="submit">Update Courses</button>
              <button type="button" @click="cancelUpdateCourses">Cancel</button>
            </form>
          </div>

          <div class="create-form" v-if="gradesEdited">
            <h3>Edit Grades</h3>
            <form @submit.prevent="updateGrades">
              <div class="form-row">
                <div class="form-group">
                  <label v-for="sc in this.getStudentCourses()" :key="sc.id">
                    {{ sc.course.name }}
                    <input type="number" placeholder="grade..." v-model="editingGrades.grade[sc.course.id]">
                  </label>
                </div>
                <button type="submit">Update Grades</button>
                <button class="cancel-button" @click="cancelUpdateGrades">
                  Cancel
                </button>
              </div>
            </form>
          </div>

        </div>
      </div>
    </div>

  </div>
</template>
<script>

import Multiselect from "vue-multiselect";
import Menu from "./Menu.vue";
import "vue-multiselect/dist/vue-multiselect.min.css";
import {mapActions, mapGetters, mapMutations} from "vuex";

export default {
  name: "App",
  components: {Multiselect, Menu},
  data() {
    return {
      newStudent: {
        firstName: '',
        lastName: '',
        dateOfBirth: '',
        gpa: '',
        program: '',
        course: [],
      },
      filter: {
        firstName: '',
        lastName: '',
        gpa: '',
        programId: '',
        // course: '',
      },
      coursesToAdd: [],
      gradesToAdd: {},
      studentId: '',
      editingStudent: null,
      editingCourses: {
        studentId: '',
        course: [],
      },
      editingGrades: {
        studentId: '',
        grade: {},
      },
      createStudentModal: false,
      addCoursesModal: false,
      coursesAdded: false,
      addGradesModal: false,
      coursesEdited: false,
      gradesEdited: false,
      studentCreated: false,
      studentUpdated: false,
      showStudentProfile: null,
      searchStudentNameInput: '',
      searchedStudents: []
    };
  },
  created() {
    this.fetchStudents();
    this.fetchPrograms();
    this.fetchCourses();
    this.fetchFilteredStudents(this.filter);
  },
  computed: {
    ...mapGetters("students", [
      "getFilteredStudents",
    ])
  },
  methods: {
    ...mapActions("programs", [
      "fetchPrograms"
    ]),
    ...mapGetters("programs", [
      "getAllPrograms"
    ]),
    ...mapActions("courses", [
      "fetchCourses"
    ]),
    ...mapGetters("courses", [
      "getAllCourses"
    ]),
    ...mapActions("students", [
        "fetchStudents",
        "fetchEnrolledCourses",
        "fetchFilteredStudents",
        "fetchStudentById",
        "fetchStudentCourses"
    ]),
    ...mapGetters("students", [
        "getAllStudents",
        "getStudentEnrolledCourses",
        "getStudentById",
        "getStudentCourses"
    ]),
    showSelectedStudent(student) {
      this.showStudentProfile = student;
      this.searchStudentNameInput = '';
    },
    async createStudent() {
      let response = await fetch("/api/student", {
        method: "POST",
        headers: {
          "Content-Type": "application/json",
          // 'Content-Type': 'application/x-www-form-urlencoded',
        },
        body: JSON.stringify({
          firstName: this.newStudent.firstName,
          lastName: this.newStudent.lastName,
          dateOfBirth: this.newStudent.dateOfBirth,
          gpa: this.newStudent.gpa,
          program: {
            id: this.newStudent.program
          },
          course: this.newStudent.course.map((course) => course.id),
        }), // body data type must match "Content-Type" header
      });
      const data = await response.json();
      this.studentId = data.id;
      this.studentCreated = true;
      this.addCoursesModal = true;
      this.newStudent = {firstName:'', lastName: '', dateOfBirth: '', gpa: '', program: '', course: []};
    },
    async enrollCourses() {
      let response = await fetch(`/api/studentCourses/${this.studentId}/create`, {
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
      this.addGradesModal = true;
      this.coursesAdded = true;
      this.fetchStudents();
      await this.fetchFilteredStudents(this.filter);
      await this.fetchEnrolledCourses(this.studentId);
    },
    async addGrades() {
      let response = await fetch(`/api/studentCourses/${this.studentId}/grade`, {
        method: "POST",
        headers: {
          "Content-Type": "application/json",
        },
        body: JSON.stringify(this.gradesToAdd),
      })
      await response.json();
      this.studentCreated = true;
      this.addGradesModal = false;
      await this.fetchStudents();
    },
    editStudent(student) {
      this.editingStudent = {...student}; // create a shallow copy (not reference)
      this.editingStudent.program = student.program ? student.program.id : null; // since program is an object, have to individually make a copy
    },
    async updateStudent() {
      const tempStudent = { // create temp student to shallow copy -> prevent just referencing items
        ...this.editingStudent,
        program: this.editingStudent.program ? {
          id: this.editingStudent.program
        } : null,
      };
      let response = await fetch(`/api/student/${this.editingStudent.id}`, {
        method: "PUT",
        headers: {
          "Content-Type": "application/json",
        },
        body: JSON.stringify(tempStudent),
      })
      await response.json();
      this.studentUpdated = true;
      this.editingStudent = null;
      await this.fetchFilteredStudents(this.filter);
    },
    cancelUpdateStudent() {
      this.editingStudent = null;
    },
    async editCourses(student) {
      this.coursesEdited = true;
      this.editingCourses.studentId = student.id;
      await this.fetchEnrolledCourses(student.id);
      this.editingCourses.course = this.getStudentEnrolledCourses();
    },
    async updateCourses() {
      const tempCourses = [
        ...this.editingCourses.course,
      ];
      let response = await fetch(`/api/studentCourses/${this.editingCourses.studentId}/update`, {
        method: "PUT",
        headers: {
          "Content-Type": "application/json",
        },
        body: JSON.stringify({
          courseIds: tempCourses.map((course) => course.id)
        }),
      })
      await response.json();
      this.coursesEdited = false;
      await this.fetchFilteredStudents(this.filter);
    },
    cancelUpdateCourses() {
      this.coursesEdited = false;
    },
    async editGrades(student) {
      this.gradesEdited = true;
      this.editingGrades.studentId = student.id;
      await this.fetchStudentCourses(student.id);
      this.getStudentCourses().forEach(sc => {
        this.editingGrades.grade[sc.course.id] = sc.grade;
      })
    },
    async updateGrades() {
      const tempGrades = {
          ...this.editingGrades.grade,
      };
      let response = await fetch(`/api/studentCourses/${this.editingGrades.studentId}/grade`, {
        method: "POST",
        headers: {
          "Content-Type": "application/json",
        },
        body: JSON.stringify(tempGrades),
      })
      await response.json();
      this.gradesEdited = false;
      await this.fetchFilteredStudents(this.filter);
    },
    cancelUpdateGrades() {
      this.gradesEdited = false;
    },
    deleteStudent(student) {
      fetch(`/api/student/${student.id}`, {
        method: "DELETE",
        headers: {
          "Content-Type": "application/json",
        },
      })
      this.fetchStudents();
      this.fetchFilteredStudents(this.filter);
    },
    async searchStudentByName() {
      if (this.searchStudentNameInput.trim() === "") {
        this.searchedStudents= [];
        return;
      }
      const response = await fetch(`/api/student/search?input=${this.searchStudentNameInput}`, {
        method: "GET",
        headers: {
          "Content-Type": "application/json",
        },
      })
      this.searchedStudents = await response.json();
    },
    clearFilters() {
      this.filter.firstName = ''
      this.filter.lastName = ''
      this.filter.gpa = ''
      this.filter.programId = ''
      this.fetchFilteredStudents(this.filter)
    }
  }
}
</script>

<style>
@import url('https://fonts.googleapis.com/css2?family=Rubik:ital,wght@0,300..900;1,300..900&display=swap');
body {
  font-family: 'Rubik', sans-serif;
  font-weight: 400;
}

.topbar{
  display: flex;
  gap: 200px;
}

.search-bar {
  width: 1200px;
  display: flex;
  position: relative;
  align-items: center;
}

.search-input {
  position: relative;
  flex-grow: 1;
}

.search-item {
  padding: 10px;
  cursor: pointer;
}

.search-item:hover {
  background: #f2f2f2;
}

.search-button {
  height: 55px;
  width: 55px;
  border-radius: 50px;

  display: flex;
  justify-content: center;
  align-items: center;
  background-color: white;

  border: none;
  margin-right: 20px;
  box-shadow: 0 4px 8px rgba(0,0,0,0.1);
}

.search-input {
  flex: 1;
  position: relative;
}

.search-input input {
  height: 55px;
  width: 100%;
  border-radius: 20px;
  padding: 0 20px;
  border: none;
  outline: none;
  box-shadow: 0 4px 8px rgba(0,0,0,0.1);
}

.search-input ul {
  list-style: none;
  position: absolute;
  top: 39px;
  width: 100%;
  background: white;
  border-radius: 0px;
  max-height: 150px;
  overflow-y: auto;
  box-shadow: 0 4px 8px rgba(0,0,0,0.1);
}

.content {
  margin-left: 185px;
  padding: 20px;
}

.page-name{
  font-size: 50px;
  font-weight: bold;
  color: #275E8B;
}

.filters {
  display: flex;
  align-items: center;
  gap: 1rem;
  justify-content: space-between;
}

.filter-fields {
  display: flex;
  flex: 1;
  align-content: center;
  flex-wrap: wrap;
  gap: 20px;
}

.form-control {
  height: 35px;
  border-radius: 15px;
  padding: 0 20px;
  border: none;
  outline: none;
  box-shadow: 0 2px 4px rgba(0,0,0,0.1);
}

.button {
  height: 35px;
  border-radius: 9px;
  border: none;
  background-color: #b3dcfe;
  box-shadow: 0 2px 4px rgba(39, 94, 139, 0.42);
  padding: 5px;
  font-family: 'Rubik', sans-serif;
}

.button:hover {
  background-color: #275E8B;
  color: #b3dcfe;
  font-family: 'Rubik', sans-serif;
}

.middle-wrapper {
  display: flex;
  gap: 40px;
  align-items: flex-start;
}

.table-wrapper {
  width: 100%;
  max-width: 1240px;
  max-height: 670px; /* Maximum height */
  overflow-y: auto; /* Enable scrolling for excess rows */
  display: flex;
  border-radius: 15px;
}
.action-button {
  background-color: #b3dcfe;
  border: none;
  margin-top: 5px;
  margin-bottom: 5px;
  padding: 5px;
  border-radius: 5px;
  font-family: 'Rubik', sans-serif;
  box-shadow: 0 2px 4px rgba(39, 94, 139, 0.42);
}

.action-button:hover {
  box-shadow: 0 4px 8px rgba(39, 94, 139, 0.42);
}

table {
  width: 100%;
  table-layout: fixed; /* Prevents column resizing based on content */
  border-collapse: collapse;
  background-color: white;
}

th {
  position: sticky;
  top: 0;
  background-color: #275E8B;
  color: #b3dcfe;
  z-index: 1;
  height: 50px;
}

td, td {
  padding: 8px;
  text-align: center;
  border-bottom: 1px solid #ddd;
}

.form-wrapper {
  background: white;
  padding: 20px;
  border-radius: 8px;
  box-shadow: 0 4px 8px rgba(0,0,0,0.1);
  flex: 1;
}


</style>