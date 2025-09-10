export default {
    getAllStudents(state) {
        console.log("STUDENTS RETRIEVED")
        return state.allStudents;
    },
    getStudentEnrolledCourses(state) {
        console.log("STUDENT COURSES RETRIEVED")
        return state.studentEnrolledCourses;
    }
}