export default {
    getAllPrograms(state) {
        console.log("PROGRAMS RETRIEVED");
        return state.allPrograms;
    },
    getStudentCount: (state) => (programId) => {
        console.log("STUDENT COUNT RETRIEVED")
        return state.studentCount[programId] ?? "...";
    },
    getPaginatedPrograms(state) {
        return state.programs;
    },
    getTotalCount(state) {
        return state.totalPrograms
    }
}