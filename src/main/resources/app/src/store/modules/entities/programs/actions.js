export default {
    fetchPrograms(context) {
        return fetch('/api/program/')
            .then(response => response.json())
            .then(data => {
                context.commit("setAllPrograms", data);
/*                data.forEach(p => {
                    context.dispatch("fetchStudentCount", p.id);
                })*/
            });
    },
    fetchPaginatedPrograms(context, { page, size }) {
        return fetch(`/api/program/paginated?page=${page}&size=${size}`)
            .then(response => response.json())
            .then(data => {
                context.commit("setPrograms", data.programs);
                context.commit("setTotalPrograms", data.totalCount)
                data.programs.forEach(p => {
                    context.dispatch("fetchStudentCount", p.id);
                })
            });
    },
    fetchStudentCount(context, programId) {
        return fetch(`/api/program/${programId}/count`)
            .then(response => response.json())
            .then(data => {
                context.commit("setStudentCount", {programId, data})
            });
    }
}