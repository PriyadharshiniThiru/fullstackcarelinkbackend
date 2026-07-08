package com.example.carelin.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.carelin.entity.prescriptionentity;
import com.example.carelin.exception.CareLinkNotFoundException;
import com.example.carelin.repositry.prescriptionrepositry;

@Service
public class prescriptionservice {

    @Autowired
    private prescriptionrepositry prerepo;

    
    public prescriptionentity saveData(prescriptionentity data) {
        return prerepo.save(data);
    }

    
    public List<prescriptionentity> getAllData() {
        return prerepo.findAll();
    }

    
    public prescriptionentity getPreDetail(int id) {

        return prerepo.findById(id)
                .orElseThrow(() ->
                        new CareLinkNotFoundException("Prescription not found"));
    }

    
    public prescriptionentity updateDatabase(int id, prescriptionentity data) {

        prescriptionentity viewData = getPreDetail(id);

        viewData.setAppointment(data.getAppointment());
        viewData.setDiagonis(data.getDiagonis());
        viewData.setMedication(data.getMedication());
        viewData.setDispensed(data.isDispensed());

        return prerepo.save(viewData);
    }

    
    public prescriptionentity getDelete(int id) {

        prescriptionentity prescription = getPreDetail(id);

        prerepo.delete(prescription);

        return prescription;
    }

    
    public prescriptionentity PatchDatabase(int id, prescriptionentity data) {

        prescriptionentity viewData = getPreDetail(id);

        if (data.getAppointment() != null) {
            viewData.setAppointment(data.getAppointment());
        }

        if (data.getDiagonis() != null) {
            viewData.setDiagonis(data.getDiagonis());
        }

        if (data.getMedication() != null) {
            viewData.setMedication(data.getMedication());
        }

        viewData.setDispensed(data.isDispensed());

        return prerepo.save(viewData);
    }
}