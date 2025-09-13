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
    fetchStudentCourses(context, id) {
        return fetch(`/api/student/${id}/studentCourses`)
            .then(response => response.json())
            .then(data => {
                context.commit("setStudentCourses", data);
            });
    },
    fetchFilteredStudents(context, filters) {
        return fetch(`/api/student/filter`, {
            method: "POST",
            headers: {
                "Content-Type": "application/json"
            },
            body: JSON.stringify(filters)
        })
            .then(response => response.json())
            .then(data => {
                context.commit("setFilteredStudents", data);
            });
    },
    fetchStudentById(context, id) {
        return fetch(`/api/student/${id}`)
            .then(response => response.json())
            .then(data => {
                context.commit("setStudentById", data);
            });
    }

}