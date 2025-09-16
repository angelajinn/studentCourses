package com.cicad.app.repository;

import com.cicad.app.entities.Professor;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
@Transactional
public class ProfessorRepository {

    @PersistenceContext
    private EntityManager entityManager;

    public Professor get(Integer id) {
        return entityManager.find(Professor.class, id);
    }

    public List<Professor> getAll() {
        String jpql = "select p from Professor p";
        return entityManager.createQuery(jpql, Professor.class).getResultList();
    }

    public Professor create(Professor actualProfessor) {
        entityManager.persist(actualProfessor);
        return actualProfessor;
    }

    public List<Professor> searchByName(String input) {
        String jpql = "Select p from Professor p where lower(p.firstName) like lower(:input) or lower (p.lastName) like lower(:input)";
        return entityManager.createQuery(jpql, Professor.class)
                .setParameter("input", "%" + input + "%") // % allows for substring searching
                .getResultList();
    }

    public Professor update(Professor actualProfessor) {
        entityManager.merge(actualProfessor);
        return actualProfessor;
    }

}
