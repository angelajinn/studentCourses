package com.cicad.app.controller;

import com.cicad.app.entities.Professor;
import com.cicad.app.service.ProfessorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("api/professor")
public class ProfessorController {

    @Autowired
    private ProfessorService professorService;

    @RequestMapping(value = "/{id}", method = RequestMethod.GET)
    public Object get(@PathVariable Integer id) {
        return professorService.get(id);
    }

    @RequestMapping(value = "/", method = RequestMethod.GET)
    public Object getAll() {
        return professorService.getAll();
    }

    @RequestMapping(method = RequestMethod.POST)
    public Object create(@RequestBody Professor sourceProfessor) {
        return professorService.create(sourceProfessor);
    }

    @RequestMapping(value = "/search", method = RequestMethod.GET)
    public Object searchByName(@RequestParam String input) {
        return professorService.searchByName(input);
    }

    @RequestMapping(value = "/{id}", method = RequestMethod.PUT)
    public Object update(@PathVariable Integer id, @RequestBody Professor sourceProfessor) {
        sourceProfessor.setId(id);
        return professorService.update(sourceProfessor);
    }
}
