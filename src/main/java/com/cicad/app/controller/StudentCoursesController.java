package com.cicad.app.controller;

import com.cicad.app.entities.Course;
import com.cicad.app.service.StudentCoursesService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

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
    public void create(@PathVariable Integer studentId, @RequestBody StudentCourseRequest request) {
        studentCoursesService.create(studentId, request.getCourseIds());
    }

    @RequestMapping(value="{studentId}/update", method = RequestMethod.PUT)
    public List<Course> update(@PathVariable Integer studentId, @RequestBody StudentCourseRequest request) {
        return studentCoursesService.update(studentId, request.getCourseIds());
    }

}
