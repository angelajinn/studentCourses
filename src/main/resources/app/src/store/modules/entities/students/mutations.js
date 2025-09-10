export default {
    setStudents(state, students) {
        state.allStudents = students;
    },
    setEnrolledCourses(state, enrolledCourses) {
        state.studentEnrolledCourses = enrolledCourses;
    }
}