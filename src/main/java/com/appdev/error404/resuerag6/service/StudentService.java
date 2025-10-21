package com.appdev.error404.resuerag6.service;


import com.appdev.error404.resuerag6.entity.StudentEntity;
import com.appdev.error404.resuerag6.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.NoSuchElementException;

@Service
public class StudentService {

    @Autowired
    private StudentRepository srepo;

    // CREATE
    public StudentEntity createStudent(StudentEntity student) {
        return srepo.save(student);
    }

    // READ (All)
    public List<StudentEntity> getAllStudents() {
        return srepo.findAll();
    }

    // READ (By ID)
    public Optional<StudentEntity> getStudentById(Long id) {
        return srepo.findById(id);
    }

    // UPDATE
    @SuppressWarnings("finally")
    public StudentEntity updateStudent(Long id, StudentEntity updatedStudent) {
        StudentEntity student = new StudentEntity();
        try {
            student = srepo.findById(id).get();
            student.setFirstname(updatedStudent.getFirstname());
            student.setMiddlename(updatedStudent.getMiddlename());
            student.setLastname(updatedStudent.getLastname());
            student.setEmail(updatedStudent.getEmail());
            student.setPassword(updatedStudent.getPassword());
            student.setStatus(updatedStudent.getStatus());
            return srepo.save(student);
        } catch (NoSuchElementException ex) {
            throw new NoSuchElementException("Student " + id + " does not exist");
        } finally {
            return srepo.save(student);
        }
    }

    // DELETE
    public String deleteStudent(Long id) {
        String msg = "";
        
        if(srepo.findById(id).isPresent()) {
            srepo.deleteById(id);
            msg = "Student " + id + " deleted successfully";
        } else {
            msg = "Student " + id + " does not exist";
        }

        return msg;
    }
}
