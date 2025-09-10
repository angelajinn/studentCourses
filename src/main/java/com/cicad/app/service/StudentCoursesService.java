package com.cicad.app.service;

import com.cicad.app.entities.Course;
import com.cicad.app.entities.StudentCourses;
import com.cicad.app.repository.StudentCoursesRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Transactional
public class StudentCoursesService {

    @Autowired
    private StudentCoursesRepository studentCoursesRepository;

    public void create(Integer studentId, List<Integer> courseIds) {
        studentCoursesRepository.create(studentId, courseIds);
    }

    public List<Course> update(Integer studentId, List<Integer> courseIds) {
        return studentCoursesRepository.update(studentId, courseIds);
    }


}
