package com.cicad.app.service;

import com.cicad.app.entities.Course;
import com.cicad.app.entities.CourseFilter;
import com.cicad.app.repository.CourseRepository;
import com.cicad.app.repository.StudentCoursesRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class CourseService {

    @Autowired
    private CourseRepository courseRepository;

    @Autowired
    private StudentCoursesRepository studentCoursesRepository;

    public Course get(Integer id) {
        return courseRepository.get(id);
    }

    public List<Course> getAll() {
        return courseRepository.getAll();
    }

    public List<Course> searchByName(String input) {
        return courseRepository.searchByName(input);
    }

    public Long countStudents(Integer courseId) {
        return courseRepository.countStudents(courseId);
    }

    public Course create(Course actualCourse) {
        return courseRepository.create(actualCourse);
    }

    public Double calculateAverage(Integer courseId) {
        return courseRepository.calculateAverage(courseId);
    }

    public Course update(Course actualCourse) {
        return courseRepository.update(actualCourse);
    }

    public void delete(Integer id) {
        studentCoursesRepository.deleteByCourse(id);
        courseRepository.delete(id);
    }

    public List<Course> filter(CourseFilter coursefilter) {
        return studentCoursesRepository.filter(coursefilter);
    }
}
