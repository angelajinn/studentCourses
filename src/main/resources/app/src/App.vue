<template>
  <div>
    <div class="create-form">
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
              <option v-for="program in allPrograms" :key="program.id" :value="program.id">
                {{ program.name }}
              </option>
            </select>
          </div>

        </div>
        <button type="submit">Create student</button>
      </form>
    </div>

  </div>
</template>
<script>
import TestComponent from "./TestComponent.vue";
import {mapActions, mapGetters, mapMutations} from "vuex";

export default {
  name: "App",
  components: {TestComponent},
  data() {
    return {
      newStudent: {
        firstName: '',
        lastName: '',
        dateOfBirth: '',
        gpa: '',
        program: ''
      },
      createdStudents: [],
      allPrograms: []
    }
  },
  created() {
    this.fetchPrograms();
    this.allPrograms = this.getAllPrograms();
  },
  methods: {
    ...mapActions("programs", [
      "fetchPrograms"
    ]),
    ...mapGetters("programs", [
      "getAllPrograms"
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
          program: this.newStudent.program
        }), // body data type must match "Content-Type" header
      });
      await response.json();
      // this.createdStudents.push(await response.json());
    },
  }
}
</script>