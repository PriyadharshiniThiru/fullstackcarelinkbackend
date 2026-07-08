package com.example.carelin.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.carelin.entity.availentity;
import com.example.carelin.exception.CareLinkAlreadyExistsException;
import com.example.carelin.exception.CareLinkNotFoundException;
import com.example.carelin.repositry.availrepositry;

@Service
public class availservice {

    @Autowired
    private availrepositry avarepo;

    
    public availentity saveData(availentity data) {
        return avarepo.save(data);
    }

    
    public List<availentity> getAllData() {
        return avarepo.findAll();
    }

    
    public availentity getAvaDetail(int id) {

        return avarepo.findById(id)
                .orElseThrow(() ->
                        new CareLinkNotFoundException(
                                "Availability Slot not found"));
    }

    
    public availentity bookSlot(int id) {

        availentity ava = getAvaDetail(id);

        if (ava.isBooked()) {
            throw new CareLinkAlreadyExistsException("Slot already booked");
        }

        ava.setBooked(true);

        return avarepo.save(ava);
    }

    
    public availentity updateDatabase(int id, availentity data) {

        availentity viewacc = getAvaDetail(id);

        viewacc.setDoctorId(data.getDoctorId());
        viewacc.setStarTime(data.getStarTime());
        viewacc.setEndtime(data.getEndtime());
        viewacc.setBooked(data.isBooked());

        return avarepo.save(viewacc);
    }

    
    public availentity getDelete(int id) {

        availentity ava = getAvaDetail(id);

        avarepo.delete(ava);

        return ava;
    }

    
    public availentity PatchDatabase(int id, availentity data) {

        availentity viewData = getAvaDetail(id);

        if (data.getDoctorId() != 0) {
            viewData.setDoctorId(data.getDoctorId());
        }

        if (data.getStarTime() != null) {
            viewData.setStarTime(data.getStarTime());
        }

        if (data.getEndtime() != null) {
            viewData.setEndtime(data.getEndtime());
        }

        viewData.setBooked(data.isBooked());

        return avarepo.save(viewData);
    }
}