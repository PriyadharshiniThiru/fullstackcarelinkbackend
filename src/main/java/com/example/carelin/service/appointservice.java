package com.example.carelin.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.carelin.entity.appointentity;
import com.example.carelin.exception.CareLinkNotFoundException;
import com.example.carelin.repositry.appointrepositry;

@Service
public class appointservice {

    @Autowired
    private appointrepositry apprepo;

    
    public appointentity saveData(appointentity data) {
        return apprepo.save(data);
    }

    
    public List<appointentity> getAllData() {
        return apprepo.findAll();
    }

    
    public appointentity getAppDetail(int id) {
        return apprepo.findById(id)
                .orElseThrow(() ->
                        new CareLinkNotFoundException("Appointment not found"));
    }

    
    public appointentity getByMedication(String medication) {
        return apprepo.findByMedication(medication)
                .orElseThrow(() ->
                        new CareLinkNotFoundException("Medication not found"));
    }

    
    public appointentity updateDatabase(int id, appointentity data) {

        appointentity viewacc = getAppDetail(id);

        viewacc.setDoctor(data.getDoctor());
        viewacc.setPatient(data.getPatient());
        viewacc.setStatus(data.getStatus());
        viewacc.setReasonforvisit(data.getReasonforvisit());
        viewacc.setDatetime(data.getDatetime());
        viewacc.setDiagnosis(data.getDiagnosis());
        viewacc.setMedication(data.getMedication());

        return apprepo.save(viewacc);
    }

   
    public appointentity getDelete(int id) {

        appointentity appointment = getAppDetail(id);

        apprepo.delete(appointment);

        return appointment;
    }

    
    public appointentity PatchDatabase(int id, appointentity data) {

        appointentity viewData = getAppDetail(id);

        if (data.getDoctor() != null) {
            viewData.setDoctor(data.getDoctor());
        }

        if (data.getPatient() != null) {
            viewData.setPatient(data.getPatient());
        }

        if (data.getStatus() != null) {
            viewData.setStatus(data.getStatus());
        }

        if (data.getReasonforvisit() != null) {
            viewData.setReasonforvisit(data.getReasonforvisit());
        }

        if (data.getDatetime() != null) {
            viewData.setDatetime(data.getDatetime());
        }

        if (data.getDiagnosis() != null) {
            viewData.setDiagnosis(data.getDiagnosis());
        }

        if (data.getMedication() != null) {
            viewData.setMedication(data.getMedication());
        }

        return apprepo.save(viewData);
    }
}