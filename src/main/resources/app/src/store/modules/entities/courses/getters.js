export default {
    getAllCourses(state) {
        console.log("COURSES RETRIEVED")
        return state.allCourses
    },
    getStudentCount: (state) => (courseId) => {
        console.log("STUDENT COUNT RETRIEVED")
        return state.studentCount[courseId] ?? "...";
    },
    getAverageGrade: (state) => (courseId) => {
        console.log("AVERAGE GRADE RETRIEVED")
        return state.averageGrade[courseId] ?? "...";
    },
    getFilteredCourses:(state) => {
        if(!state.filteredCourses || state.filteredCourses.length === 0) {
            return state.allCourses;
        }
        return state.filteredCourses
    }
}