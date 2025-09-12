export default {
    getAllStudents(state) {
        console.log("STUDENTS RETRIEVED")
        return state.allStudents;
    },
    getStudentEnrolledCourses(state) {
        console.log("STUDENT COURSES RETRIEVED")
        return state.studentEnrolledCourses;
    },
    getFilteredStudents(state) {
        console.log("FILTERED STUDENTS RETRIEVED")
        return state.filteredStudents;
    },
    getStudentById(state) {
        console.log("STUDENT BY ID RETRIEVED")
        return state.studentById;
    }
}