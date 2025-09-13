package com.cicad.app.service;

import com.cicad.app.entities.Course;
import com.cicad.app.entities.StudentCourses;
import com.cicad.app.repository.StudentCoursesRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
@Transactional
public class StudentCoursesService {

    @Autowired
    private StudentCoursesRepository studentCoursesRepository;

    public List<StudentCourses> create(Integer studentId, List<Integer> courseIds) {
        return studentCoursesRepository.create(studentId, courseIds);
    }

    public List<Course> update(Integer studentId, List<Integer> courseIds) {
        return studentCoursesRepository.update(studentId, courseIds);
    }

    public List<StudentCourses> addGrades(Integer studentId, Map<Integer, Double> grades) {
        return studentCoursesRepository.addGrades(studentId, grades);
    }

    public void delete(Integer studentId) {
        studentCoursesRepository.deleteByStudent(studentId);
    }
}
