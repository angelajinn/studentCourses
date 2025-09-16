package com.cicad.app.service;

import com.cicad.app.entities.Program;
import com.cicad.app.repository.ProgramRepository;
import com.cicad.app.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

@Service
@Transactional
public class ProgramService {

    @Autowired
    private ProgramRepository programRepository;

    @Autowired
    private StudentRepository studentRepository;

    public Program get(Integer id) {
        return programRepository.get(id);
    }

    public List<Program> getAll() {
        return programRepository.getAll();
    }

    public Map<String, Object> getPaginated(int page, int size) {
        return programRepository.getPaginated(page, size);
    }

    public Program create(Program actualProgram) {
        return programRepository.create(actualProgram);
    }

    public Program update(Program actualProgram) {
        return programRepository.update(actualProgram);
    }

    public void delete(Integer id) {
        studentRepository.removeProgram(id);
        programRepository.delete(id);
    }

    public List<Program> searchByName(String input) {
        return programRepository.searchByName(input);
    }

    public Long countStudents(Integer programId) {
        return programRepository.countStudents(programId);
    }
}
