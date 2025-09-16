package com.cicad.app.controller;

import com.cicad.app.entities.Course;
import com.cicad.app.entities.ProfessorCourses;
import com.cicad.app.service.ProfessorCoursesService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/professorCourses")
public class ProfessorCoursesController {
    @Autowired
    private ProfessorCoursesService professorCoursesService;

    public static class ProfessorCoursesRequest {
        List<Integer> courseIds;
        public List<Integer> getCourseIds() {
            return courseIds;
        }
        public void setCourseIds(List<Integer> courseIds) {
            this.courseIds = courseIds;
        }
    }

    @RequestMapping(value="/{professorId}/create", method = RequestMethod.POST)
    public List<ProfessorCourses> create(@PathVariable Integer professorId, @RequestBody ProfessorCoursesController.ProfessorCoursesRequest request) {
        return professorCoursesService.create(professorId, request.getCourseIds());
    }

    @RequestMapping(value="{professorId}/update", method = RequestMethod.PUT)
    public List<Course> update(@PathVariable Integer professorId, @RequestBody ProfessorCoursesRequest request) {
        return professorCoursesService.update(professorId, request.getCourseIds());
    }

}
