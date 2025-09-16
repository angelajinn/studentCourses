package com.cicad.app.repository;

import com.cicad.app.entities.CourseFilter;
import com.cicad.app.entities.Student;
import com.cicad.app.entities.Course;
import com.cicad.app.entities.StudentCourses;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.TypedQuery;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@Repository
@Transactional
public class StudentCoursesRepository {

    @PersistenceContext
    private EntityManager entityManager;

    public StudentCourses get(Integer id) {
        return entityManager.find(StudentCourses.class, id);
    }

    public List<StudentCourses> create(Integer studentId, List<Integer> courseIds) {
        Student student = entityManager.find(Student.class, studentId);
        List<StudentCourses> created = new ArrayList<>();

        for (Integer courseId : courseIds){
            Course course = entityManager.find(Course.class, courseId);

            StudentCourses studentCourses = new StudentCourses();
            studentCourses.setStudent(student);
            studentCourses.setCourse(course);
            entityManager.persist(studentCourses);
            created.add(studentCourses);
        }
        return created;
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

    public List<StudentCourses> addGrades(Integer studentId, Map<Integer, Double>grades) {
        // Student student = entityManager.find(Student.class, studentId);
        List<StudentCourses> created = new ArrayList<>();

        for (Map.Entry<Integer,Double> entry : grades.entrySet()) {
            Integer courseId = entry.getKey();
            Double grade = entry.getValue();
            if (grade < 0 ) {
                grade = 0.0;
            }
            if (grade > 100) {
                grade = 100.0;
            }
            TypedQuery<StudentCourses> query =
                    entityManager.createQuery("SELECT sc from StudentCourses sc WHERE sc.student.id = :studentId AND sc.course.id = :courseId",StudentCourses.class);
            query.setParameter("studentId", studentId);
            query.setParameter("courseId", courseId);

            List <StudentCourses> results = query.getResultList();
            results.get(0).setGrade(grade);

            created.add(results.get(0));
            // create check is results is empty?
        }
        return created;
    }

    public void deleteByStudent(Integer studentId) {
        String jpql = "Select sc from  StudentCourses sc where sc.student.id = :studentId";
        List<StudentCourses> query = entityManager.createQuery(jpql, StudentCourses.class)
                .setParameter("studentId", studentId)
                .getResultList();
        for (StudentCourses sc : query) {
            entityManager.remove(sc);
        }
    }

    public void deleteByCourse(Integer courseId) {
        String jpql = "Select sc from StudentCourses sc where sc.course.id = :courseId";
        List<StudentCourses> query = entityManager.createQuery(jpql, StudentCourses.class)
                .setParameter("courseId", courseId)
                .getResultList();
        for (StudentCourses sc : query) {
            entityManager.remove(sc);
        }
    }

    public List<Course> filter(CourseFilter courseFilter) {
        String jpql = "SELECT c FROM Course c LEFT JOIN StudentCourses sc ON sc.course = c GROUP BY c " +
                "HAVING AVG(COALESCE(sc.grade, 0)) BETWEEN :min and :max";
        // we want to left join here since we want courses without any grade entries to have an average of 0 as well
        if (courseFilter.getMinAverage() != null && courseFilter.getMaxAverage() != null) {
            return entityManager.createQuery(jpql, Course.class)
                    .setParameter("min", courseFilter.getMinAverage())
                    .setParameter("max", courseFilter.getMaxAverage())
                    .getResultList();
        } else if (courseFilter.getMinAverage() != null) {
            return entityManager.createQuery(jpql, Course.class)
                    .setParameter("min", courseFilter.getMinAverage())
                    .setParameter("max", 100)
                    .getResultList();
        }
        return entityManager.createQuery(jpql, Course.class)
                .setParameter("min", 0)
                .setParameter("max", courseFilter.getMaxAverage())
                .getResultList();
    }

}
