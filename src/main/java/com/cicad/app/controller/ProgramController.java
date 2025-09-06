package com.cicad.app.controller;

import com.cicad.app.repository.ProgramRepository;
import com.cicad.app.service.ProgramService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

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
}
