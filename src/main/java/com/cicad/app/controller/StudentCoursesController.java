package com.cicad.app.controller;

import com.cicad.app.entities.Course;
import com.cicad.app.entities.StudentCourses;
import com.cicad.app.service.StudentCoursesService;
import org.junit.runner.Request;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("api/studentCourses")
public class StudentCoursesController {
    @Autowired
    private StudentCoursesService studentCoursesService;

    public static class StudentCourseRequest {
        List<Integer> courseIds;
        public List<Integer> getCourseIds() {
            return courseIds;
        }
        public void setCourseIds(List<Integer> courseIds) {
            this.courseIds = courseIds;
        }
    }

    @RequestMapping(value="/{studentId}/create", method = RequestMethod.POST)
    public List<StudentCourses> create(@PathVariable Integer studentId, @RequestBody StudentCourseRequest request) {
        return studentCoursesService.create(studentId, request.getCourseIds());
    }

    @RequestMapping(value="{studentId}/update", method = RequestMethod.PUT)
    public List<Course> update(@PathVariable Integer studentId, @RequestBody StudentCourseRequest request) {
        return studentCoursesService.update(studentId, request.getCourseIds());
    }

    @RequestMapping(value="{studentId}/grade", method = RequestMethod.POST)
    public List<StudentCourses> addGrades(@PathVariable Integer studentId, @RequestBody Map<Integer, Double> grades) {
        return studentCoursesService.addGrades(studentId, grades);
    }

    @RequestMapping(value="{studentId}", method = RequestMethod.DELETE)
    public void delete(@PathVariable Integer studentId) {
        studentCoursesService.delete(studentId);
    }

}
