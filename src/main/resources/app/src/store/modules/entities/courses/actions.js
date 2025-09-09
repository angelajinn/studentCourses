export default {
    fetchCourses(context) {
        fetch('/api/course/')
            .then(response => response.json())
            .then(data => {
                context.commit("setCourses", data);
            });
    }
}