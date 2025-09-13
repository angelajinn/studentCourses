export default {
    setCourses(state, courses) {
        state.allCourses = courses;
    },
    setStudentCount(state, { courseId, data }) {
        state.studentCount = {
            ...state.studentCount,
            [courseId]: data
        };
        console.log(data);
    },
    setAverageGrade(state, { courseId, data }) {
        state.averageGrade = {
            ...state.averageGrade,
            [courseId]: data
        };
        console.log(data);
    }
}