package com.cicad.app.controller;

import com.cicad.app.entities.Program;
import com.cicad.app.service.ProgramService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("api/program")
public class ProgramController {

    @Autowired
    private ProgramService programService;

    @RequestMapping(value = "/{id}", method = RequestMethod.GET)
    public Object get(@PathVariable Integer id) { return programService.get(id); }

    @RequestMapping(value = "/", method = RequestMethod.GET)
    public Object getAll() {
        return programService.getAll();
    }

    @RequestMapping(value = "/paginated", method = RequestMethod.GET)
    public Object getPaginated(@RequestParam(defaultValue = "0") int page, @RequestParam int size) {
        return programService.getPaginated(page, size);
    }

    @RequestMapping(method = RequestMethod.POST)
    public Object create(@RequestBody Program sourceProgram) {
        return programService.create(sourceProgram);
    }

    @RequestMapping(value = "/{id}", method = RequestMethod.PUT)
    public Object update(@PathVariable Integer id, @RequestBody Program sourceProgram) {
        sourceProgram.setId(id);
        return programService.update(sourceProgram);
    }

    @RequestMapping(value = "/{id}", method = RequestMethod.DELETE)
    public void delete(@PathVariable Integer id) {
        programService.delete(id);
    }

    @RequestMapping(value = "/search", method = RequestMethod.GET)
    public Object searchBy(@RequestParam String input) {
        return programService.searchByName(input);
    }

    @RequestMapping(value="{programId}/count", method = RequestMethod.GET)
    public Object countStudents(@PathVariable Integer programId) {
        return programService.countStudents(programId);
    }
}
