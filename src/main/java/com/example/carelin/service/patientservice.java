package com.example.carelin.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.carelin.entity.patiententity;
import com.example.carelin.exception.CareLinkNotFoundException;
import com.example.carelin.exception.CarelinkResorceunabileException;
import com.example.carelin.repositry.patientrepositry;

@Service
public class patientservice {

    @Autowired
    private patientrepositry patrepo;

    
    public patiententity saveData(patiententity data) {

        if (data.getEmergencycontact() == null
                || data.getEmergencycontact().isEmpty()) {

            throw new CarelinkResorceunabileException(
                    "Patient emergency contact is required");
        }

        return patrepo.save(data);
    }

    
    public List<patiententity> getAllData() {
        return patrepo.findAll();
    }

    
    public patiententity getpatDetail(int id) {

        return patrepo.findById(id)
                .orElseThrow(() ->
                        new CareLinkNotFoundException("Patient not found"));
    }

    
    public patiententity updateDatabase(int id, patiententity data) {

        patiententity viewData = getpatDetail(id);

        viewData.setFullname(data.getFullname());
        viewData.setEmergencycontact(data.getEmergencycontact());
        viewData.setBloodgroup(data.getBloodgroup());

        return patrepo.save(viewData);
    }

    
    public patiententity getDelete(int id) {

        patiententity patient = getpatDetail(id);

        patrepo.delete(patient);

        return patient;
    }

    
    public patiententity patchDatabase(int id, patiententity data) {

        patiententity viewData = getpatDetail(id);

        if (data.getFullname() != null) {
            viewData.setFullname(data.getFullname());
        }

        if (data.getBloodgroup() != null) {
            viewData.setBloodgroup(data.getBloodgroup());
        }

        if (data.getEmergencycontact() != null) {
            viewData.setEmergencycontact(data.getEmergencycontact());
        }

        return patrepo.save(viewData);
    }
}