package com.cicad.app.service;

import com.cicad.app.entities.Course;
import com.cicad.app.repository.CourseRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class CourseService {

    @Autowired
    private CourseRepository courseRepository;

    public Course get(Integer id) {
        return courseRepository.get(id);
    }

    public List<Course> getAll() {
        return courseRepository.getAll();
    }

}
