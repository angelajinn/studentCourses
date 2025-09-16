package com.cicad.app.repository;

import com.cicad.app.entities.Course;
import com.cicad.app.entities.Professor;
import com.cicad.app.entities.ProfessorCourses;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
@Transactional
public class ProfessorCoursesRepository {

    @PersistenceContext
    private EntityManager entityManager;

    public ProfessorCourses get(Integer id) {
        return entityManager.find(ProfessorCourses.class, id);
    }

    public List<ProfessorCourses> create(Integer professorId, List<Integer> courseIds) {
        Professor professor = entityManager.find(Professor.class, professorId);
        List<ProfessorCourses> created = new ArrayList<>();

        for (Integer courseId : courseIds) {
            Course course  = entityManager.find(Course.class, courseId);

            ProfessorCourses professorCourses = new ProfessorCourses();
            professorCourses.setCourse(course);
            professorCourses.setProfessor(professor);
            entityManager.persist(professorCourses);
            created.add(professorCourses);
        }
        return created;
    }

    public List<Course> update(Integer professorId, List<Integer> courseIds) {
        Professor professor = entityManager.find(Professor.class, professorId);

        String jpql = "select pc from ProfessorCourses pc where pc.professor.id = :professorId";
        List<ProfessorCourses> currentlyTeaching = entityManager.createQuery(jpql, ProfessorCourses.class)
                .setParameter("professorId", professorId)
                .getResultList();

        for (ProfessorCourses pc : currentlyTeaching) {
            if (!courseIds.contains(pc.getCourse().getId())) {
               entityManager.remove(pc);
            } else {
                courseIds.remove(pc.getCourse().getId());
            }
        }

        for (Integer courseId : courseIds) {
            Course course  = entityManager.find(Course.class, courseId);
            ProfessorCourses professorCourses = new ProfessorCourses();
            professorCourses.setProfessor(professor);
            professorCourses.setCourse(course);
            entityManager.persist(professorCourses);
        }

        String updatedJpql = "select pc.course from ProfessorCourses pc where pc.professor.id = :professorId";
        return entityManager.createQuery(updatedJpql, Course.class)
                .setParameter("professorId", professorId)
                .getResultList();
    }

}
