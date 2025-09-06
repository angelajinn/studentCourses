package com.cicad.app.service;

import com.cicad.app.entities.Student;
import com.cicad.app.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;

@Service
@Transactional
public class StudentService {

	@Autowired
	private StudentRepository studentRepository;

	public Student get(Integer id) {
		return studentRepository.get(id);
	}

	public Student create(Student sourceStudent) {
		Student actualStudent = new Student();
		actualStudent.setFirstName(sourceStudent.getFirstName());
		actualStudent.setLastName(sourceStudent.getLastName());
		if (sourceStudent.getDateOfBirth() != null
				&& sourceStudent.getDateOfBirth().isBefore(LocalDate.now())) {
			actualStudent.setDateOfBirth(sourceStudent.getDateOfBirth());
		}
        if (sourceStudent.getGpa() != null && sourceStudent.getGpa() >= 0 && sourceStudent.getGpa() <= 5) {
            actualStudent.setGpa(sourceStudent.getGpa());
        }
        actualStudent.setProgram(sourceStudent.getProgram());
        actualStudent.setStudentCourses(sourceStudent.getStudentCourses());
		return studentRepository.create(actualStudent);
	}

    public Student update(Student sourceStudent) {
       Student existingStudent = studentRepository.get(sourceStudent.getId());
       if (existingStudent != null) {
            existingStudent.setFirstName(sourceStudent.getFirstName());
            existingStudent.setLastName(sourceStudent.getLastName());
            existingStudent.setDateOfBirth(sourceStudent.getDateOfBirth());
            existingStudent.setGpa(sourceStudent.getGpa());
            existingStudent.setProgram(sourceStudent.getProgram());
            existingStudent.setStudentCourses(sourceStudent.getStudentCourses());
       }
       return studentRepository.update(existingStudent);
    }

}
