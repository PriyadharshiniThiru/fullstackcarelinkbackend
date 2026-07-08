package com.example.carelin.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.carelin.entity.patiententity;
import com.example.carelin.service.patientservice;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/pat")
public class patientcontroller {

    @Autowired
    private patientservice patuser;

    
    @PostMapping("/postpat")
    public patiententity saveData(@Valid @RequestBody patiententity data) {
        return patuser.saveData(data);
    }

    
    @GetMapping("/getpat")
    public List<patiententity> getData() {
        return patuser.getAllData();
    }

    
    @GetMapping("/getpat/{id}")
    public patiententity getPatData(@PathVariable int id) {
        return patuser.getpatDetail(id);
    }

    
    @PutMapping("/update/{id}")
    public patiententity updateData(@PathVariable int id,
                                    @RequestBody patiententity data) {
        return patuser.updateDatabase(id, data);
    }

    
    @DeleteMapping("/delete/{id}")
    public patiententity deleteData(@PathVariable int id) {
        return patuser.getDelete(id);
    }

    
    @PatchMapping("/patch/{id}")
    public patiententity patchData(@PathVariable int id,
                                   @RequestBody patiententity data) {
        return patuser.patchDatabase(id, data);
    }

}