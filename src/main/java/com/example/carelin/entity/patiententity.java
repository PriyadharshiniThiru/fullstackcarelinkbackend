package com.example.carelin.entity;



import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

@Entity

public class patiententity {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private String fullname;
    private String bloodgroup;
     @NotBlank(message = "Emergency contact is required")
     @Pattern(regexp = "^[0-9]{10}$", message = "Must be 10 digit number")
    private String emergencycontact;
    public patiententity(int id, String fullname, String bloodgroup, String emergencycontact) {
        this.id = id;
        this.fullname = fullname;
        this.bloodgroup = bloodgroup;
        this.emergencycontact = emergencycontact;
    }
    public patiententity() {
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
    public String getBloodgroup() {
        return bloodgroup;
    }
    public void setBloodgroup(String bloodgroup) {
        this.bloodgroup = bloodgroup;
    }
    public String getEmergencycontact() {
        return emergencycontact;
    }
    public void setEmergencycontact(String emergencycontact) {
        this.emergencycontact = emergencycontact;
    }
    
    
}

