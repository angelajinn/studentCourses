export default {
    fetchCourses(context) {
        return fetch('/api/course/')
            .then(response => response.json())
            .then(data => {
                context.commit("setCourses", data);
                data.forEach(c => {
                    context.dispatch("fetchStudentCount", c.id);
                    context.dispatch("fetchAverageGrade", c.id);
                });
            });
    },
    fetchStudentCount(context, courseId) {
        return fetch(`/api/course/${courseId}/count`)
            .then(response => response.json())
            .then(data => {
                context.commit("setStudentCount", {courseId, data});
            });
    },
    fetchAverageGrade(context, courseId) {
        return fetch(`/api/course/${courseId}/grade`)
            .then(response => response.json())
            .then(data => {
                context.commit("setAverageGrade", {courseId, data});
            });
    },
    fetchFilteredCourses(context, filters) {
        return fetch(`/api/course/filter`, {
            method: "POST",
            headers: {
                "Content-Type": "application/json"
            },
            body: JSON.stringify(filters)
        })
            .then(response => response.json())
            .then(data => {
                context.commit("setFilteredCourses", data);
            });
    },
}