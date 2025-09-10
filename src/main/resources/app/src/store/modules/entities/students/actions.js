export default {
    fetchStudents(context) {
        fetch('/api/student/')
            .then(response => response.json())
            .then(data => {
                context.commit("setStudents", data);
            });
    },
    fetchEnrolledCourses(context, id) {
      return fetch(`/api/student/${id}/enrolledCourses`)
          .then(response => response.json())
          .then(data => {
              context.commit("setEnrolledCourses", data);
          });
    },
}