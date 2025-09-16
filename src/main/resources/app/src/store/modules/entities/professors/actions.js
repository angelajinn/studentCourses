export default {
    fetchProfessors(context) {
        return fetch(`/api/professor/`)
            .then(response => response.json())
            .then(data => {
                context.commit("setAllProfessors", data);
            })
    },
}