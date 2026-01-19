package com.project.crud.controller;

import com.project.crud.model.Students;
import com.project.crud.repository.StudentsRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/students")
public class StudentController {

    @Autowired
    private final StudentsRepository studentsRepository;

    public StudentController(StudentsRepository studentsRepository) {
        this.studentsRepository = studentsRepository;
    }

    @PostMapping("/add_student")
    public Students addStudent(@RequestBody Students students) {
        return studentsRepository.save(students);
    }

    @GetMapping("/student_list")
    public List<Students> findAllStudents() {
        return studentsRepository.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Optional<Students>> findStudentById(@PathVariable Long id) {
        Optional<Students> students = studentsRepository.findById(id);
        return ResponseEntity.ok().body(students);
    }

    @PutMapping("/update_student/{id}")
    public ResponseEntity<Students> updateStudent(@PathVariable Long id, @RequestBody Students students) {
        Students existingStudent = studentsRepository.findById(id).get();
        existingStudent.setFirstName(students.getFirstName());
        existingStudent.setLastName(students.getLastName());
        existingStudent.setEmail(students.getEmail());
        existingStudent.setDepartment(students.getDepartment());
        existingStudent.setSpecialization(students.getSpecialization());
        existingStudent.setPhoneNo(students.getPhoneNo());
        studentsRepository.save(existingStudent);
        return ResponseEntity.ok().body(existingStudent);
    }

    @DeleteMapping("/delete_student/{id}")
    public void deleteStudent(@PathVariable Long id) {
        studentsRepository.deleteById(id);
    }
}
