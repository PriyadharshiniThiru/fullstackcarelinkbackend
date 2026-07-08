package com.example.carelin.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

@Entity
public class prescriptionentity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private String appointment;
    @Size(max = 500, message = "Diagnosis cannot exceed 500 characters")     
    private String diagonis;
     @Size(max = 500, message = "Medication cannot exceed 500 characters")
    private String medication;
    private boolean dispensed;

    public prescriptionentity(int id, String appointment, String diagonis, String medication, boolean dispensed) {
        this.id = id;
        this.appointment = appointment;
        this.diagonis = diagonis;
        this.medication = medication;
        this.dispensed = dispensed;
    }

    public prescriptionentity() {
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getAppointment() {
        return appointment;
    }

    public void setAppointment(String appointment) {
        this.appointment = appointment;
    }

    public String getDiagonis() {
        return diagonis;
    }

    public void setDiagonis(String diagonis) {
        this.diagonis = diagonis;
    }

    public String getMedication() {
        return medication;
    }

    public void setMedication(String medication) {
        this.medication = medication;
    }

    public boolean isDispensed() {
        return dispensed;
    }

    public void setDispensed(boolean dispensed) {
        this.dispensed = dispensed;
    }
    

    

    
}

