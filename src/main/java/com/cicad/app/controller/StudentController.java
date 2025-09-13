package com.cicad.app.controller;

import com.cicad.app.common.Test8DTO;
import com.cicad.app.entities.Student;
import com.cicad.app.entities.StudentFilter;
import com.cicad.app.service.StudentService;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.io.Serializable;
import java.util.Collection;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("api/student")
public class StudentController {

    @Autowired
    private StudentService studentService;

    @RequestMapping(value = "/{id}", method = RequestMethod.GET)
    public Object get(@PathVariable Integer id) {
        return studentService.get(id);
    }

    @RequestMapping(value = "/", method = RequestMethod.GET)
    public Object getAll() {
        return studentService.getAll();
    }

    @RequestMapping(value = "/{id}/enrolledCourses", method = RequestMethod.GET)
    public Object getEnrolledCourses(@PathVariable Integer id) {
        return studentService.getEnrolledCourses(id);
    }

    @RequestMapping(value = "/{id}/studentCourses", method = RequestMethod.GET)
    public Object getStudentCourses(@PathVariable Integer id) {
        return studentService.getStudentCourses(id);
    }

    @RequestMapping(method = RequestMethod.POST)
    public Object create(@RequestBody Student sourceStudent) {
        return studentService.create(sourceStudent);
    }

    @RequestMapping(value = "/{id}", method = RequestMethod.PUT)
    public Object update(@PathVariable Integer id, @RequestBody Student sourceStudent) {
        sourceStudent.setId(id);
        return studentService.update(sourceStudent);
    }

    @RequestMapping(value = "/{id}", method = RequestMethod.DELETE)
    public void delete(@PathVariable Integer id) {
        studentService.delete(id);
    }

    @RequestMapping(value = "/search", method = RequestMethod.GET)
    public Object searchByName(@RequestParam String input) {
        return studentService.searchByName(input);
    }

    @RequestMapping(value = "/filter", method = RequestMethod.POST)
    public List<Student> filterStudents(@RequestBody StudentFilter studentFilter) {
        return studentService.filter(studentFilter);
    }





}
