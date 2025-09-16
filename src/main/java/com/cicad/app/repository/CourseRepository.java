package com.cicad.app.repository;

import com.cicad.app.entities.Course;
import com.cicad.app.entities.CourseFilter;
import com.cicad.app.entities.StudentCourses;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
@Transactional
public class CourseRepository {

    @PersistenceContext
    private EntityManager entityManager;

    public Course get(Integer id) {
        return entityManager.find(Course.class, id);
    }

    public List<Course> getAll() {
        String jpql = "select c from Course c";
        return entityManager.createQuery(jpql, Course.class).getResultList();
    }

    public List<Course> searchByName(String input) {
        String jpql = "select c from Course c where c.name like :input";
        return entityManager.createQuery(jpql, Course.class)
                .setParameter("input", "%" + input + "%")
                .getResultList();
    }

    public Course create(Course actualCourse) {
        entityManager.persist(actualCourse);
        return actualCourse;
    }

    public Long countStudents(Integer courseId) {
        String jpql = "Select count(sc.id) from StudentCourses sc where sc.course.id = :courseId";
        return entityManager.createQuery(jpql, Long.class)
                .setParameter("courseId", courseId)
                .getSingleResult();
    }

    public Double calculateAverage(Integer courseId) {
        String jpql = "Select sc from StudentCourses sc where sc.course.id = :courseId";
        List<StudentCourses> query = entityManager.createQuery(jpql, StudentCourses.class)
                .setParameter("courseId", courseId)
                .getResultList();
        if (query.isEmpty()) {
            return 0.0;
        }
        Double total = 0.0;
        for (StudentCourses sc : query) {
            if (sc.getGrade() != null) {
                total += sc.getGrade();
            } else {
                total += 0.0;
            }
        }
        return total / query.size();
    }

    public Course update(Course actualCourse) {
        entityManager.merge(actualCourse);
        return actualCourse;
    }

    public void delete(Integer id) {
        Course course = entityManager.find(Course.class, id);
        entityManager.remove(course);
    }




}
