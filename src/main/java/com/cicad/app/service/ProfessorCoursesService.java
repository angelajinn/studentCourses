package com.cicad.app.service;

import com.cicad.app.entities.Course;
import com.cicad.app.entities.ProfessorCourses;
import com.cicad.app.repository.ProfessorCoursesRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Transactional
public class ProfessorCoursesService {

    @Autowired
    private ProfessorCoursesRepository professorCoursesRepository;

    public List<ProfessorCourses> create(Integer professorId, List<Integer> courseIds) {
        return professorCoursesRepository.create(professorId, courseIds);
    }

    public List<Course> update(Integer professorId, List<Integer> courseIds) {
        return professorCoursesRepository.update(professorId, courseIds);
    }

}
