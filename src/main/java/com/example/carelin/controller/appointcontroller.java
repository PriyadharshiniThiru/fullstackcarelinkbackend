package com.example.carelin.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.carelin.entity.appointentity;
import com.example.carelin.service.appointservice;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/app")
public class appointcontroller {

    @Autowired
    private appointservice appuser;

    
    @PostMapping("/postapp")
    public appointentity saveData(@Valid @RequestBody appointentity data) {
        return appuser.saveData(data);
    }

    
    @GetMapping("/getapp")
    public List<appointentity> getData() {
        return appuser.getAllData();
    }

    
    @GetMapping("/getapp/{id}")
    public appointentity getAccData(@PathVariable int id) {
        return appuser.getAppDetail(id);
    }

    
    @GetMapping("/getapp/medication/{medication}")
    public appointentity getByMedication(@PathVariable String medication) {
        return appuser.getByMedication(medication);
    }

    
    @PutMapping("/update/{id}")
    public appointentity updateAcc(@PathVariable int id,
                                   @RequestBody appointentity data) {
        return appuser.updateDatabase(id, data);
    }

    
    @DeleteMapping("/delete/{id}")
    public appointentity deleteAcc(@PathVariable int id) {
        return appuser.getDelete(id);
    }

    
    @PatchMapping("/patch/{id}")
    public appointentity patchData(@PathVariable int id,
                                   @RequestBody appointentity data) {
        return appuser.PatchDatabase(id, data);
    }
}