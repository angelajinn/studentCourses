package com.cicad.app.repository;

import com.cicad.app.entities.Course;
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
}
