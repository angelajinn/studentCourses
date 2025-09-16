package com.cicad.app.controller;

import com.cicad.app.entities.Course;
import com.cicad.app.entities.CourseFilter;
import com.cicad.app.service.CourseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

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

    @RequestMapping(value="/search", method = RequestMethod.GET)
    public Object searchByName(@RequestParam String input) {
        return courseService.searchByName(input);
    }

    @RequestMapping(value="{courseId}/count", method = RequestMethod.GET)
    public Long countStudents(@PathVariable Integer courseId) {
        return courseService.countStudents(courseId);
    }

    @RequestMapping(value="{courseId}/grade", method = RequestMethod.GET)
    public Double calculateAverage(@PathVariable Integer courseId) {
        return courseService.calculateAverage(courseId);
    }

    @RequestMapping(method = RequestMethod.POST)
    public Object create(@RequestBody Course sourceCourse) {
        return courseService.create(sourceCourse);
    }

    @RequestMapping(value="/{id}", method = RequestMethod.PUT)
    public Object update(@PathVariable Integer id, @RequestBody Course sourceCourse) {
        sourceCourse.setId(id);
        return courseService.update(sourceCourse);
    }

    @RequestMapping(value="/{id}", method = RequestMethod.DELETE)
    public void delete(@PathVariable Integer id) {
        courseService.delete(id);
    }

    @RequestMapping(value="/filter", method = RequestMethod.POST)
    public Object filter(@RequestBody CourseFilter coursefilter) {
        return courseService.filter(coursefilter);
    }


}
