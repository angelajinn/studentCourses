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
          <multiselect v-model="coursesToAdd" :options="this.getAllCourses()" :searchable="true"
                       :multiple="true" :close-on-select="false" :preserve-search="true"
                       placeholder="Select course(s)" label="name" track-by="id"
          />
        </div>
        <button type="submit">Create Student</button>
      </form>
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

    <div>
      <li v-for="s in this.getAllStudents().slice().reverse()">
        {{ s.firstName }} {{ s.lastName }}
        <button @click="editStudent(s)">Edit Student</button>
        <button @click="editCourses(s)">Edit Courses</button>
        <button @click="deleteStudent(s)">Delete Student</button>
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
      editingStudent: null,
      editingCourses: {
        studentId: '',
        course: [],
      },
      coursesEdited: false,
      studentCreated: false,
      studentUpdated: false,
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
        "fetchStudents",
        "fetchEnrolledCourses"
    ]),
    ...mapGetters("students", [
        "getAllStudents",
        "getStudentEnrolledCourses"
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
      this.studentCreated = true;
      this.newStudent = {firstName:'', lastName: '', dateOfBirth: '', gpa: '', program: '', course: []};
      // this.createdStudents.push(await response.json());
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
      await response.text();
        this.coursesToAdd = [];
        this.studentCreated = false;
        this.fetchStudents();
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
    },
    cancelUpdateCourses() {
      this.coursesEdited = false;
    },
    deleteStudent(student) {
      fetch(`/api/student/${student.id}`, {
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