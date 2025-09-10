package com.cicad.app.repository;

import com.cicad.app.entities.Course;
import com.cicad.app.entities.Student;
import com.cicad.app.entities.StudentCourses;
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

}
