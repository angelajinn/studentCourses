export default {
    getAllStudents(state) {
        console.log("STUDENTS RETRIEVED")
        return state.allStudents;
    },
    getStudentEnrolledCourses(state) {
        console.log("STUDENT COURSES RETRIEVED")
        return state.studentEnrolledCourses;
    },
    getStudentCourses(state) {
        console.log("STUDENT STUDENT COURSES RETRIEVED")
        return state.studentCourses;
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