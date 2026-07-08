package com.example.carelin.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.carelin.entity.availentity;
import com.example.carelin.service.availservice;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/ava")
public class availcontroller {

    @Autowired
    private availservice avauser;

    
    @PostMapping("/postava")
    public availentity saveData(@Valid @RequestBody availentity data) {
        return avauser.saveData(data);
    }

    
    @GetMapping("/getava")
    public List<availentity> getData() {
        return avauser.getAllData();
    }

    
    @GetMapping("/getava/{id}")
    public availentity getAvaData(@PathVariable int id) {
        return avauser.getAvaDetail(id);
    }

    
    @PutMapping("/update/{id}")
    public availentity updateData(@PathVariable int id,
                                  @RequestBody availentity data) {
        return avauser.updateDatabase(id, data);
    }

    
    @DeleteMapping("/delete/{id}")
    public availentity deleteData(@PathVariable int id) {
        return avauser.getDelete(id);
    }

    
    @PatchMapping("/patch/{id}")
    public availentity patchData(@PathVariable int id,
                                 @RequestBody availentity data) {
        return avauser.PatchDatabase(id, data);
    }

    
    @PatchMapping("/bookslot/{id}")
    public availentity bookSlot(@PathVariable int id) {
        return avauser.bookSlot(id);
    }
}