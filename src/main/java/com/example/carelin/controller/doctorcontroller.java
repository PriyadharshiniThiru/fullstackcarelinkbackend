package com.example.carelin.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.carelin.entity.doctorentity;
import com.example.carelin.service.doctorservice;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/doc")
public class doctorcontroller {

    @Autowired
    private doctorservice docuser;

    
    @PostMapping("/postData")
    public doctorentity saveData(@Valid @RequestBody doctorentity data) {
        return docuser.saveData(data);
    }

    
    @GetMapping("/getdoc")
    public List<doctorentity> getData() {
        return docuser.getAllData();
    }

    
    @GetMapping("/getdoc/{id}")
    public doctorentity getDocData(@PathVariable int id) {
        return docuser.getDocDetail(id);
    }

    
    @PutMapping("/update/{id}")
    public doctorentity updateData(@PathVariable int id,
                                   @RequestBody doctorentity data) {
        return docuser.updateDatabase(id, data);
    }

    
    @DeleteMapping("/delete/{id}")
    public doctorentity deleteData(@PathVariable int id) {
        return docuser.getDelete(id);
    }

    
    @PatchMapping("/patch/{id}")
    public doctorentity patchData(@PathVariable int id,
                                  @RequestBody doctorentity data) {
        return docuser.PatchDatabase(id, data);
    }
}