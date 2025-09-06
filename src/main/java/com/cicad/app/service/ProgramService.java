package com.cicad.app.service;

import com.cicad.app.entities.Program;
import com.cicad.app.repository.ProgramRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

@Service
@Transactional
public class ProgramService {

    @Autowired
    private ProgramRepository programRepository;

    public Program get(Integer id) {
        return programRepository.get(id);
    }

    public List<Program> getAll() {
        return programRepository.getAll();
    }

}
