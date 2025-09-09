package com.cicad.app.repository;

import com.cicad.app.entities.Program;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
@Transactional
public class ProgramRepository {

    @PersistenceContext
    private EntityManager entityManager;

    public Program get(Integer id) {
        return entityManager.find(Program.class, id);
    }

    public List<Program> getAll() {
        String jpql = "select p from Program p";
        // String jpql = "select distinct p.name from Program p";
        return entityManager.createQuery(jpql, Program.class).getResultList();
    }


}
