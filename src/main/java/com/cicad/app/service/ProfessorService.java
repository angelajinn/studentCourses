package com.cicad.app.service;

import com.cicad.app.entities.Professor;
import com.cicad.app.repository.ProfessorRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Transactional
public class ProfessorService {

    @Autowired
    private ProfessorRepository professorRepository;

    public Professor get(Integer id) {
        return professorRepository.get(id);
    }

    public List<Professor> getAll() {
        return professorRepository.getAll();
    }

    public Professor create(Professor actualProfessor) {
        return professorRepository.create(actualProfessor);
    }

    public List<Professor> searchByName(String input) {
        return professorRepository.searchByName(input);
    }

    public Professor update(Professor actualProfessor) {
        return professorRepository.update(actualProfessor);
    }
}