package com.appdev.error404.resuerag6.repository;

import com.appdev.error404.resuerag6.entity.SellerApplicationEntity;
import com.appdev.error404.resuerag6.entity.StudentEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface SellerApplicationRepository extends JpaRepository<SellerApplicationEntity, Long> {

    // Find all applications submitted by a specific student
    List<SellerApplicationEntity> findByStudent(StudentEntity student);

    // Find all applications with a given status
    List<SellerApplicationEntity> findByApplicationStatus(String applicationStatus);

    // Find all applications submitted by a student ID
    List<SellerApplicationEntity> findByStudent_StudentID(Long studentID);
}
