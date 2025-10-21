package com.appdev.error404.resuerag6.entity;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "seller_application")
public class SellerApplicationEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long applicationID;

    @ManyToOne
    @JoinColumn(name = "studentID", nullable = false)
    private StudentEntity student;

    private Long adminID;

    @Column(length = 1000)
    private String sellerDetails;

    @Column(length = 1000)
    private String productDetails;

    private String applicationStatus;

    private LocalDate dateSubmitted;

    // Constructors
    public SellerApplicationEntity() {}

    public SellerApplicationEntity(StudentEntity student, Long adminID, String sellerDetails, String productDetails, String applicationStatus, LocalDate dateSubmitted) {
        this.student = student;
        this.adminID = adminID;
        this.sellerDetails = sellerDetails;
        this.productDetails = productDetails;
        this.applicationStatus = applicationStatus;
        this.dateSubmitted = dateSubmitted;
    }

    // Getters and Setters
    public Long getApplicationID() {
        return applicationID;
    }

    public void setApplicationID(Long applicationID) {
        this.applicationID = applicationID;
    }

    public StudentEntity getStudent() {
        return student;
    }

    public void setStudent(StudentEntity student) {
        this.student = student;
    }

    public Long getAdminID() {
        return adminID;
    }

    public void setAdminID(Long adminID) {
        this.adminID = adminID;
    }

    public String getSellerDetails() {
        return sellerDetails;
    }

    public void setSellerDetails(String sellerDetails) {
        this.sellerDetails = sellerDetails;
    }

    public String getProductDetails() {
        return productDetails;
    }

    public void setProductDetails(String productDetails) {
        this.productDetails = productDetails;
    }

    public String getApplicationStatus() {
        return applicationStatus;
    }

    public void setApplicationStatus(String applicationStatus) {
        this.applicationStatus = applicationStatus;
    }

    public LocalDate getDateSubmitted() {
        return dateSubmitted;
    }

    public void setDateSubmitted(LocalDate dateSubmitted) {
        this.dateSubmitted = dateSubmitted;
    }
}
