package com.example.carelin.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

@Entity
public class doctorentity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private String fullname;
    private String specialization;
    @NotNull(message = "Consultation fee is required")
    @Min(value = 0, message = "Consultation fee cannot be negative")
    private Double consultationfee;
    private int yearsofExperiance;

    public doctorentity(int id, String fullname, String specialization, Double consultationfee, int yearsofExperiance) {
        this.id = id;
        this.fullname = fullname;
        this.specialization = specialization;
        this.consultationfee = consultationfee;
        this.yearsofExperiance = yearsofExperiance;
    }
    public doctorentity(int id, String specialization, Double consultationfee, int yearsofExperiance) {
        this.id = id;
        this.specialization = specialization;
        this.consultationfee = consultationfee;
        this.yearsofExperiance = yearsofExperiance;
    }
    public doctorentity() {
    }
    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }
    public String getFullname() {
        return fullname;
    }
    public void setFullname(String fullname) {
        this.fullname = fullname;
    }
    public String getSpecialization() {
        return specialization;
    }
    public void setSpecialization(String specialization) {
        this.specialization = specialization;
    }
    public Double getConsultationfee() {
        return consultationfee;
    }
    public void setConsultationfee(Double consultationfee) {
        this.consultationfee = consultationfee;
    }
    public int getYearsofExperiance() {
        return yearsofExperiance;
    }
    public void setYearsofExperiance(int yearsofExperiance) {
        this.yearsofExperiance = yearsofExperiance;
    }


    
    
    
}

