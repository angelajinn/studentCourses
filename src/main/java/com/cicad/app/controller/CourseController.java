package com.cicad.app.controller;

import com.cicad.app.service.CourseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("api/course")
public class CourseController {

    @Autowired
    private CourseService courseService;

    @RequestMapping(value="/{id}", method = RequestMethod.GET)
    public Object getCourse(@PathVariable Integer id) {
        return courseService.get(id);
    }

    @RequestMapping(value="/", method = RequestMethod.GET)
    public Object getAllCourse() {
        return courseService.getAll();
    }

}
