package com.cicad.app.entities;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;

import java.io.Serial;
import java.io.Serializable;
import java.util.List;
import java.util.Set;

@Entity
@Table(name = "COURSES")
public class Course implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Id
    @Column(name = "ID", nullable = false, unique = true, updatable = false)
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "NAME")
    private String name;

    @OneToMany(mappedBy = "course")
    @JsonIgnoreProperties({"course", "studentCourses"})
    private List<StudentCourses> students;

    @OneToMany(mappedBy = "course")
    @JsonIgnoreProperties({"course", "professorCourses"})
    private List<ProfessorCourses> professors;

    public Integer getId() { return id; }

    public void setId(Integer id) { this.id = id; }

    public String getName() { return name; }

    public void setName(String name) { this.name = name; }

    public List<StudentCourses> getStudents() { return students; }

    public void setStudents(List<StudentCourses> students) {  this.students = students; }

    public List<ProfessorCourses> getProfessors() {
        return professors;
    }

    public void setProfessors(List<ProfessorCourses> professors) {
        this.professors = professors;
    }
}
