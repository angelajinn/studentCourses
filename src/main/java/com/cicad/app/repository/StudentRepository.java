package com.cicad.app.repository;

import com.cicad.app.entities.*;
import com.cicad.app.entities.StudentCourses;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.TypedQuery;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

@Repository
@Transactional
public class StudentRepository {

	@PersistenceContext
	private EntityManager entityManager;

	public Student get(Integer id) {
		return entityManager.find(Student.class, id);
	}

    public List<Student> getAll() {
        String jpql = "select s from Student s ";
        return entityManager.createQuery(jpql, Student.class).getResultList();
    }

    public List<Course> getEnrolledCourses(Integer id) {
        String jpql = "select sc.course from StudentCourses sc where sc.student.id = :id";

        return entityManager.createQuery(jpql, Course.class)
                .setParameter("id", id)
                .getResultList();
    }

    public List<StudentCourses> getStudentCourses(Integer id) {
        String jpql = "select sc from StudentCourses sc where sc.student.id = :id";

        return entityManager.createQuery(jpql, StudentCourses.class)
                .setParameter("id", id)
                .getResultList();
    }

//    public List<Course> getEnrolledCourses(Integer id) {
//        String jpql = "select sc from StudentCourses sc where sc.student = :id";
//        List<StudentCourses> temp = entityManager.createQuery(jpql, StudentCourses.class)
//                .setParameter("id", id)
//                .getResultList();
//        List<Course> enrolledCourses = new ArrayList<>();
//        for (StudentCourses sc : temp) {
//            enrolledCourses.add(sc.getCourse());
//        }
//        return enrolledCourses;
//    }

	public Student create(Student actualStudent) {
		entityManager.persist(actualStudent);
		return actualStudent;
	}

    public Student update(Student actualStudent) {
        entityManager.merge(actualStudent);
        return actualStudent;
    }

    public void delete(Integer id) {
        Student student = entityManager.find(Student.class, id);
        entityManager.remove(student);
    }

    public void removeProgram(Integer programId) {
        String jpql = "Select s from Student s where program.id = :programId";
        List<Student> query = entityManager.createQuery(jpql, Student.class)
                .setParameter("programId", programId)
                .getResultList();
        for (Student student : query) {
            student.setProgram(null);
        }
    }

    public List<Student> searchByName(String input) {
        String jpql = "Select s from Student s where lower(s.firstName) like lower (:input) or lower(s.lastName) like lower (:input)";
        return entityManager.createQuery(jpql, Student.class)
                .setParameter("input", "%" + input + "%") // % allows for substring searching
                .getResultList();
    }

    public List<Student> filter(StudentFilter studentFilter) {
        StringBuilder jpql = new StringBuilder("Select s from Student s WHERE 1=1");

        if (studentFilter.getFirstName() != null && !studentFilter.getFirstName().trim().isEmpty()) {
            jpql.append(" AND LOWER(s.firstName) LIKE LOWER(:firstName)");
        }
        if (studentFilter.getLastName() != null  && !studentFilter.getLastName().trim().isEmpty()) {
            jpql.append(" AND LOWER(s.lastName) LIKE LOWER(:lastName)");
        }
        if (studentFilter.getGpa() != null) {
            jpql.append(" AND s.gpa = :gpa");
        }
        if (studentFilter.getProgramId() != null) {
            jpql.append(" AND s.program.id = :programId");
        }

        TypedQuery<Student> query = entityManager.createQuery(jpql.toString(), Student.class);

        if (studentFilter.getFirstName() != null && !studentFilter.getFirstName().trim().isEmpty()) {
            query.setParameter("firstName", "%" + studentFilter.getFirstName().toLowerCase() + "%");
        }
        if (studentFilter.getLastName() != null && !studentFilter.getLastName().trim().isEmpty()) {
            query.setParameter("lastName", "%" + studentFilter.getLastName().toLowerCase() + "%");
        }
        if (studentFilter.getGpa() != null) {
            query.setParameter("gpa", studentFilter.getGpa());
        }
        if (studentFilter.getProgramId() != null) {
            query.setParameter("programId", studentFilter.getProgramId());
        }

        return query.getResultList();
    }

}
