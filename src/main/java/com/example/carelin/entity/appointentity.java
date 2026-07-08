package com.example.carelin.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

@Entity
public class appointentity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    @NotBlank(message = "Doctor name is required")
    @Size(min = 2, max = 50, message = "Doctor name must be 2–50 characters")
    private String doctor;
    @NotBlank(message = "Patient name is required")
    @Size(min = 2, max = 50, message = "Patient name must be 2–50 characters")
    private String patient;
    @NotBlank(message = "Status is required")
    @Size(max = 20, message = "Status must not exceed 20 characters")
    private String status;

    private String reasonforvisit;
    private String datetime;
    
    @Size(max = 200, message = "Diagnosis must not exceed 200 characters")
    private String diagnosis;
    
    @Size(max = 200, message = "Medication must not exceed 200 characters")
    private String medication;

    public appointentity(int id, String doctor, String patient, String status, String reasonforvisit, String datetime, String diagnosis,
            String medication) {
        this.id = id;
        this.doctor = doctor;
        this.patient = patient;
        this.status = status;
        this.reasonforvisit = reasonforvisit;
        this.datetime = datetime;
        this.diagnosis = diagnosis;
        this.medication = medication;
    }
    public appointentity(int id, String doctor, String patient, String status, String reasonforvisit, String diagnosis,
            String medication) {
        this.id = id;
        this.doctor = doctor;
        this.patient = patient;
        this.status = status;
        this.reasonforvisit = reasonforvisit;
        this.diagnosis = diagnosis;
        this.medication = medication;
    }
    public appointentity() {
    }
    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }
    public String getDoctor() {
        return doctor;
    }
    public void setDoctor(String doctor) {
        this.doctor = doctor;
    }
    public String getPatient() {
        return patient;
    }
    public void setPatient(String patient) {
        this.patient = patient;
    }
    public String getStatus() {
        return status;
    }
    public void setStatus(String status) {
        this.status = status;
    }
    public String getReasonforvisit() {
        return reasonforvisit;
    }
    public void setReasonforvisit(String reasonforvisit) {
        this.reasonforvisit = reasonforvisit;
    }
    public String getDatetime() {
        return datetime;
    }
    public void setDatetime(String datetime) {
        this.datetime = datetime;
    }
    public String getDiagnosis() {
        return diagnosis;
    }
    public void setDiagnosis(String diagnosis) {
        this.diagnosis = diagnosis;
    }
    public String getMedication() {
        return medication;
    }
    public void setMedication(String medication) {
        this.medication = medication;
    }

    


    
}
