export default {
    setAllPrograms(state, programs) {
        state.allPrograms = programs;
    },
    setStudentCount(state, { programId, data }) {
        state.studentCount = {
            ...state.studentCount,
            [programId]: data
        };
        console.log(data);
    },
    setPrograms(state, programs) {
        state.programs = programs;
    },
    setTotalPrograms(state, count) {
        state.totalPrograms = count;
    }
};