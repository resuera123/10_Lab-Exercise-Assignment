package com.appdev.error404.resuerag6.controller;

import com.appdev.error404.resuerag6.entity.StudentEntity;
import com.appdev.error404.resuerag6.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/students")
@CrossOrigin(origins = "*") // allows frontend (e.g., React) access
public class StudentController {

    @Autowired
    private StudentService sserv;

    // CREATE
    @PostMapping("/createStudent")
    public ResponseEntity<StudentEntity> createStudent(@RequestBody StudentEntity student) {
        StudentEntity created = sserv.createStudent(student);
        return ResponseEntity.ok(created);
    }

    // READ ALL
    @GetMapping("/getAllStudents")
    public ResponseEntity<List<StudentEntity>> getAllStudents() {
        List<StudentEntity> students = sserv.getAllStudents();
        return ResponseEntity.ok(students);
    }

    // READ BY ID
    @GetMapping("/getStudentById/{id}")
    public ResponseEntity<StudentEntity> getStudentById(@PathVariable Long id) {
        Optional<StudentEntity> student = sserv.getStudentById(id);
        return student.map(ResponseEntity::ok)
                      .orElseGet(() -> ResponseEntity.notFound().build());
    }

    // UPDATE
    @PutMapping("/updateStudent/{id}")
    public ResponseEntity<StudentEntity> updateStudent(@PathVariable Long id, @RequestBody StudentEntity updatedStudent) {
        StudentEntity updated = sserv.updateStudent(id, updatedStudent);
        return (updated != null) ? ResponseEntity.ok(updated) : ResponseEntity.notFound().build();
    }

    // DELETE
    @DeleteMapping("/deleteStudent/{id}")
    public ResponseEntity<String> deleteStudent(@PathVariable Long id) {
        String result = sserv.deleteStudent(id);
        if (result.contains("not found")) {
            return ResponseEntity.status(404).body(result);
        }
        return ResponseEntity.ok(result);
    }
}
