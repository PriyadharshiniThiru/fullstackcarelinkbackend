package com.example.carelin.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.carelin.entity.doctorentity;
import com.example.carelin.exception.CareLinkAlreadyExistsException;
import com.example.carelin.exception.CareLinkNotFoundException;
import com.example.carelin.exception.CarelinkResorceunabileException;
import com.example.carelin.repositry.doctorrepositry;

@Service
public class doctorservice {

    @Autowired
    private doctorrepositry docrepo;

    
    public doctorentity saveData(doctorentity data) {

        if (data.getYearsofExperiance() == 0) {
            throw new CarelinkResorceunabileException(
                    "Doctor is not available");
        }

        if (data.getId() != 0 && docrepo.existsById(data.getId())) {
            throw new CareLinkAlreadyExistsException(
                    "Doctor already exists");
        }

        return docrepo.save(data);
    }

    
    public List<doctorentity> getAllData() {
        return docrepo.findAll();
    }

    
    public doctorentity getDocDetail(int id) {

        return docrepo.findById(id)
                .orElseThrow(() ->
                        new CareLinkNotFoundException("Doctor not found"));
    }

    
    public doctorentity updateDatabase(int id, doctorentity data) {

        doctorentity viewdoc = getDocDetail(id);

        viewdoc.setFullname(data.getFullname());
        viewdoc.setSpecialization(data.getSpecialization());
        viewdoc.setConsultationfee(data.getConsultationfee());
        viewdoc.setYearsofExperiance(data.getYearsofExperiance());

        return docrepo.save(viewdoc);
    }

    
    public doctorentity getDelete(int id) {

        doctorentity doctor = getDocDetail(id);

        docrepo.delete(doctor);

        return doctor;
    }

    
    public doctorentity PatchDatabase(int id, doctorentity data) {

        doctorentity viewData = getDocDetail(id);

        if (data.getFullname() != null) {
            viewData.setFullname(data.getFullname());
        }

        if (data.getSpecialization() != null) {
            viewData.setSpecialization(data.getSpecialization());
        }

        if (data.getConsultationfee() != null) {
            viewData.setConsultationfee(data.getConsultationfee());
        }

        if (data.getYearsofExperiance() != 0) {
            viewData.setYearsofExperiance(data.getYearsofExperiance());
        }

        return docrepo.save(viewData);
    }
}