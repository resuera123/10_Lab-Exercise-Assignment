package com.appdev.error404.resuerag6.service;

import com.appdev.error404.resuerag6.entity.SellerApplicationEntity;
import com.appdev.error404.resuerag6.entity.StudentEntity;
import com.appdev.error404.resuerag6.repository.SellerApplicationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.NoSuchElementException;

@Service
public class SellerApplicationService {

    @Autowired
    private SellerApplicationRepository sarepo;

    // CREATE
    public SellerApplicationEntity createApplication(SellerApplicationEntity application) {
        return sarepo.save(application);
    }

    // READ (All)
    public List<SellerApplicationEntity> getAllApplications() {
        return sarepo.findAll();
    }

    // READ (By ID)
    public Optional<SellerApplicationEntity> getApplicationById(Long id) {
        return sarepo.findById(id);
    }

    // READ (By Student)
    public List<SellerApplicationEntity> getApplicationsByStudent(StudentEntity student) {
        return sarepo.findByStudent(student);
    }

    // READ (By Status)
    public List<SellerApplicationEntity> getApplicationsByStatus(String status) {
        return sarepo.findByApplicationStatus(status);
    }

    // UPDATE
    @SuppressWarnings("finally")
    public SellerApplicationEntity updateApplication(Long id, SellerApplicationEntity updatedApp) {
        SellerApplicationEntity application = new SellerApplicationEntity();
        try {
            application = sarepo.findById(id).get();

            application.setSellerDetails(updatedApp.getSellerDetails());
            application.setProductDetails(updatedApp.getProductDetails());
            application.setApplicationStatus(updatedApp.getApplicationStatus());
        } catch (NoSuchElementException ex) {
            throw new NoSuchElementException("Application " + id + " does not exist");
        } finally {
            return sarepo.save(application);
        }
    }

    // DELETE
    public String deleteApplication(Long id) {
        String msg = "";

        if(sarepo.findById(id).isPresent()) {
            sarepo.deleteById(id);
            msg = "Application " + id + " deleted successfully";
        } else {
            msg = "Application " + id + " does not exist";
        }

        return msg;
    }
}
