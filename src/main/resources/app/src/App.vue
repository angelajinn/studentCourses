<template>
  <div>
    <div class="create-form" v-if="!studentCreated">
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
        <button type="submit">Next</button>
      </form>
    </div>

    <div class="addCourses" v-if="studentCreated">
      <form @submit.prevent="enrollCourses">
        <div class="form-group">
          <label for="courses">Course(s):</label>
          <multiselect v-model="newStudent.course" :options="this.getAllCourses()" :searchable="true"
                       :multiple="true" :close-on-select="false" :preserve-search="true"
                       placeholder="Select course(s)" label="name" track-by="id"
          />
        </div>
        <button type="submit">Create Student</button>
      </form>
    </div>

    <div>
      <li v-for="s in this.getAllStudents()">
        {{ s.firstName }} {{ s.lastName }}
        <button @click="editStudent(s.id)">Edit Student</button>
        <button @click="deleteStudent(s.id)">Delete Student</button>
      </li>
    </div>
  </div>
</template>
<script>

import Multiselect from "vue-multiselect";
import "vue-multiselect/dist/vue-multiselect.min.css";
import {mapActions, mapGetters, mapMutations} from "vuex";

export default {
  name: "App",
  components: {Multiselect},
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
      coursesToAdd: [],
      studentId: '',
      studentCreated: false,
    }
  },
  created() {
    this.fetchStudents();
    this.fetchPrograms();
    this.fetchCourses();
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
        "fetchStudents"
    ]),
    ...mapGetters("students", [
        "getAllStudents"
    ]),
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
      this.coursesToAdd = this.newStudent.course;
      this.studentCreated = true;
      this.newStudent = {firstName:'', lastName: '', dateOfBirth: '', gpa: '', program: '', course: []};
      // this.createdStudents.push(await response.json());
    },
    enrollCourses() {
      fetch(`/api/studentCourses/${this.studentId}/create`, {
        method: "POST",
        headers: {
          "Content-Type": "application/json",
        },
        body: JSON.stringify({
          courseIds: this.coursesToAdd.map((course) => course.id)
        }),
      })
        this.coursesToAdd = [];
        this.studentCreated = false;
        this.fetchStudents();
    },
    editStudent(studentId) {

    },
    deleteStudent(studentId) {
      fetch(`/api/student/${studentId}`, {
        method: "DELETE",
        headers: {
          "Content-Type": "application/json",
        },
      })
      this.fetchStudents();
    },
  }
}
</script>