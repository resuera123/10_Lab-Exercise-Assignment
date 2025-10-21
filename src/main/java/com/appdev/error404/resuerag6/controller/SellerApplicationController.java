package com.appdev.error404.resuerag6.controller;

import com.appdev.error404.resuerag6.entity.SellerApplicationEntity;
import com.appdev.error404.resuerag6.entity.StudentEntity;
import com.appdev.error404.resuerag6.service.SellerApplicationService;
import com.appdev.error404.resuerag6.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/applications")
@CrossOrigin(origins = "*")
public class SellerApplicationController {

    @Autowired
    private SellerApplicationService saserv;

    @Autowired
    private StudentService sserv;

    // CREATE
    @PostMapping("/createApplication")
    public ResponseEntity<SellerApplicationEntity> createApplication(@RequestBody SellerApplicationEntity application) {
        SellerApplicationEntity created = saserv.createApplication(application);
        return ResponseEntity.ok(created);
    }

    // READ ALL
    @GetMapping("/getAllApplications")
    public ResponseEntity<List<SellerApplicationEntity>> getAllApplications() {
        List<SellerApplicationEntity> applications = saserv.getAllApplications();
        return ResponseEntity.ok(applications);
    }

    // READ BY ID
    @GetMapping("/getApplicationById/{id}")
    public ResponseEntity<SellerApplicationEntity> getApplicationById(@PathVariable Long id) {
        Optional<SellerApplicationEntity> application = saserv.getApplicationById(id);
        return application.map(ResponseEntity::ok)
                          .orElseGet(() -> ResponseEntity.notFound().build());
    }

    // READ BY STUDENT ID
    @GetMapping("/student/{studentId}")
    public ResponseEntity<List<SellerApplicationEntity>> getApplicationsByStudent(@PathVariable Long studentId) {
        Optional<StudentEntity> student = sserv.getStudentById(studentId);
        if (student.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        List<SellerApplicationEntity> apps = saserv.getApplicationsByStudent(student.get());
        return ResponseEntity.ok(apps);
    }

    // READ BY STATUS
    @GetMapping("/status/{status}")
    public ResponseEntity<List<SellerApplicationEntity>> getApplicationsByStatus(@PathVariable String status) {
        List<SellerApplicationEntity> apps = saserv.getApplicationsByStatus(status);
        return ResponseEntity.ok(apps);
    }

    // UPDATE
    @PutMapping("/updateApplication/{id}")
    public ResponseEntity<SellerApplicationEntity> updateApplication(@PathVariable Long id, @RequestBody SellerApplicationEntity updatedApp) {
        SellerApplicationEntity updated = saserv.updateApplication(id, updatedApp);
        return (updated != null) ? ResponseEntity.ok(updated) : ResponseEntity.notFound().build();
    }

    // DELETE
    @DeleteMapping("//{id}")
    public ResponseEntity<String> deleteApplication(@PathVariable Long id) {
        String result = saserv.deleteApplication(id);
        if (result.contains("not found")) {
            return ResponseEntity.status(404).body(result);
        }
        return ResponseEntity.ok(result);
    }
}
