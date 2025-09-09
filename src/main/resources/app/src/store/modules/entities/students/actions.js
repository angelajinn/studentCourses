export default {
    fetchStudents(context) {
        fetch('/api/student/')
            .then(response => response.json())
            .then(data => {
                context.commit("setStudents", data);
            });
    },
}