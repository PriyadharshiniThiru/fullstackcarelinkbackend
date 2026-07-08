package com.example.carelin.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.carelin.entity.prescriptionentity;
import com.example.carelin.service.prescriptionservice;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/pres")
public class prescriptioncontroller {

    @Autowired
    private prescriptionservice preuser;

    
    @PostMapping("/postpre")
    public prescriptionentity saveData(@Valid @RequestBody prescriptionentity data) {
        return preuser.saveData(data);
    }

    
    @GetMapping("/getpre")
    public List<prescriptionentity> getData() {
        return preuser.getAllData();
    }

    
    @GetMapping("/getpre/{id}")
    public prescriptionentity getPreData(@PathVariable int id) {
        return preuser.getPreDetail(id);
    }

    
    @PutMapping("/update/{id}")
    public prescriptionentity updateData(@PathVariable int id,
                                         @RequestBody prescriptionentity data) {
        return preuser.updateDatabase(id, data);
    }

    
    @DeleteMapping("/delete/{id}")
    public prescriptionentity deleteData(@PathVariable int id) {
        return preuser.getDelete(id);
    }

    
    @PatchMapping("/patch/{id}")
    public prescriptionentity patchData(@PathVariable int id,
                                        @RequestBody prescriptionentity data) {
        return preuser.PatchDatabase(id, data);
    }
}