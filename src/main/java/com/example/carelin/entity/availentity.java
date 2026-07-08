package com.example.carelin.entity;

import java.time.LocalDateTime;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.validation.constraints.NotNull;

@Entity
public class availentity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private int doctorId;
    @NotNull(message = "starttime is required")
    private LocalDateTime starTime;
     @NotNull(message = "End time is required")
    private  LocalDateTime endtime;
    boolean booked;
    public availentity(int id, int doctorId, LocalDateTime starTime, LocalDateTime endtime, boolean booked) {
        this.id = id;
        this.doctorId = doctorId;
        this.starTime = starTime;
        this.endtime = endtime;
        this.booked = booked;
    }
    public availentity(int id, LocalDateTime starTime, LocalDateTime endtime, boolean booked) {
        this.id = id;
        this.starTime = starTime;
        this.endtime = endtime;
        this.booked = booked;
    }
    public availentity() {
    }
    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }
    public int getDoctorId() {
        return doctorId;
    }
    public void setDoctorId(int doctorId) {
        this.doctorId = doctorId;
    }
    public LocalDateTime getStarTime() {
        return starTime;
    }
    public void setStarTime(LocalDateTime starTime) {
        this.starTime = starTime;
    }
    public LocalDateTime getEndtime() {
        return endtime;
    }
    public void setEndtime(LocalDateTime endtime) {
        this.endtime = endtime;
    }
    public boolean isBooked() {
        return booked;
    }
    public void setBooked(boolean booked) {
        this.booked = booked;
    }
    
    




    
}
