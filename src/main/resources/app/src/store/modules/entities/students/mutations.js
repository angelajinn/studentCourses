export default {
    setStudents(state, students) {
        state.allStudents = students;
    },
    setEnrolledCourses(state, enrolledCourses) {
        state.studentEnrolledCourses = enrolledCourses;
    },
    setFilteredStudents(state, filteredStudents) {
        state.filteredStudents = filteredStudents;
    },
    setStudentById(state, student) {
        state.studentById = student;
    },
    setStudentCourses(state, studentCourses) {
        state.studentCourses = studentCourses;
    }
}