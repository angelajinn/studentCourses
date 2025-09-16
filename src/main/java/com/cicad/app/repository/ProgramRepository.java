package com.cicad.app.repository;

import com.cicad.app.entities.Course;
import com.cicad.app.entities.Program;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Repository;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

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
        return entityManager.createQuery(jpql, Program.class).getResultList();
    }

    public Map<String, Object> getPaginated(int page, int size) {
        Long totalCount = entityManager.createQuery("select count(p) from Program p", Long.class)
                .getSingleResult();

        String jpql = "select p from Program p order by p.id desc";
        List<Program> programs = entityManager.createQuery(jpql, Program.class)
                .setFirstResult(page * size)
                .setMaxResults(size)
                .getResultList();

        Map<String, Object> result = new HashMap<>();
        result.put("programs", programs);
        result.put("totalCount", totalCount);

        return result;
    }

    public Program create(Program actualProgram) {
        entityManager.persist(actualProgram);
        return actualProgram;
    }

    public Program update(Program actualProgram) {
        entityManager.merge(actualProgram);
        return actualProgram;
    }

    public void delete(Integer id) {
        Program program = entityManager.find(Program.class, id);
        entityManager.remove(program);
    }

    public List<Program> searchByName(String input) {
        String jpql = "select p from Program p where p.name like :input";
        return entityManager.createQuery(jpql, Program.class)
                .setParameter("input", "%" + input + "%")
                .getResultList();
    }

    public Long countStudents(Integer programId) {
        String jpql = "Select count(s.id) from Student s where s.program.id = :programId";
        return entityManager.createQuery(jpql, Long.class)
                .setParameter("programId", programId)
                .getSingleResult();
    }

}
