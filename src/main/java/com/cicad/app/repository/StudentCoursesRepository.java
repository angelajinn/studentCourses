package com.cicad.app.repository;

import com.cicad.app.entities.Student;
import com.cicad.app.entities.Course;
import com.cicad.app.entities.StudentCourses;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Repository;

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

        for(Integer courseId : courseIds){
            Course course = entityManager.find(Course.class, courseId);

            StudentCourses studentCourses = new StudentCourses();
            studentCourses.setStudent(student);
            studentCourses.setCourse(course);
            entityManager.persist(studentCourses);
        }
    }
}
