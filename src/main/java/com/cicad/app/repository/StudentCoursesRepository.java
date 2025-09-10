package com.cicad.app.repository;

import com.cicad.app.entities.Student;
import com.cicad.app.entities.Course;
import com.cicad.app.entities.StudentCourses;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
@Transactional
public class StudentCoursesRepository {

    @PersistenceContext
    private EntityManager entityManager;

    public StudentCourses get(Integer id) {
        return entityManager.find(StudentCourses.class, id);
    }

    public void create(Integer studentId, List<Integer> courseIds) {
        Student student = entityManager.find(Student.class, studentId);

        for (Integer courseId : courseIds){
            Course course = entityManager.find(Course.class, courseId);

            StudentCourses studentCourses = new StudentCourses();
            studentCourses.setStudent(student);
            studentCourses.setCourse(course);
            entityManager.persist(studentCourses);
        }
    }
// make this return something so that i can return json in the action
    public List<Course> update(Integer studentId, List<Integer> courseIds) {
        Student student = entityManager.find(Student.class, studentId);

        String jpql = "select sc from StudentCourses sc where sc.student.id = :studentId";
        // Get all courses the student is enrolled in
        List<StudentCourses> currentlyEnrolled = entityManager.createQuery(jpql, StudentCourses.class)
                .setParameter("studentId", studentId) // substitutes studentId variable into the jpql query
                .getResultList();

        for (StudentCourses sc : currentlyEnrolled) {
            // find courses in table the student is not enrolled in -> remove from table
            if (!courseIds.contains(sc.getCourse().getId())) {
                entityManager.remove(sc);
                // courses in table the student is 'enrolled in again' -> remove from courseIds
            } else {
                courseIds.remove(sc.getCourse().getId());
            }
        }

        for (Integer courseId : courseIds) {
            Course course = entityManager.find(Course.class, courseId);
            StudentCourses studentCourses = new StudentCourses();
            studentCourses.setStudent(student);
            studentCourses.setCourse(course);
            entityManager.persist(studentCourses);
        }

        String updatedJpql = "select sc.course from StudentCourses sc where sc.student.id = :studentId";
        return entityManager.createQuery(updatedJpql, Course.class)
                .setParameter("studentId", studentId)
                .getResultList();
    }
}
