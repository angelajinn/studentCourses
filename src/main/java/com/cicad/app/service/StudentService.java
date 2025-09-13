package com.cicad.app.service;

import com.cicad.app.entities.Course;
import com.cicad.app.entities.Student;
import com.cicad.app.entities.StudentCourses;
import com.cicad.app.entities.StudentFilter;
import com.cicad.app.repository.StudentCoursesRepository;
import com.cicad.app.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

@Service
@Transactional
public class StudentService {

	@Autowired
	private StudentRepository studentRepository;

    @Autowired
    private StudentCoursesRepository studentCoursesRepository;

	public Student get(Integer id) {
		return studentRepository.get(id);
	}

    public List<Student> getAll() {
        return studentRepository.getAll();
    }

    public List<Course> getEnrolledCourses(Integer id) {
        return studentRepository.getEnrolledCourses(id);
    }

    public List<StudentCourses> getStudentCourses(Integer id) { return studentRepository.getStudentCourses(id); }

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
        actualStudent.setCourses(sourceStudent.getCourses());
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
       }
       return studentRepository.update(existingStudent);
    }

    public void delete(Integer id) {
        studentCoursesRepository.deleteByStudent(id);
        studentRepository.delete(id);
    }

    public List<Student> searchByName(String input) {
        return studentRepository.searchByName(input);
    }

    public List<Student> filter(StudentFilter studentFilter) {
        return studentRepository.filter(studentFilter);
    }
}
