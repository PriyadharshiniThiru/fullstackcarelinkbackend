package com.example.carelin.controller;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.web.bind.annotation.*;

import com.example.carelin.entity.accountentity;
import com.example.carelin.service.JwtService;
import com.example.carelin.service.accountservice;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/account")
@CrossOrigin(origins = {
    "http://127.0.0.1:5500",
    "http://localhost:5500"
})
public class accountcontroller {

    @Autowired
    private accountservice service;

    @Autowired
    private JwtService jwtService;

    @Autowired
    private AuthenticationManager authenticationManager;

    
    @PostMapping("/register")
public ResponseEntity<?> register(@Valid @RequestBody accountentity user) {
    try {
        accountentity saved = service.register(user);
        return ResponseEntity.ok(saved);
    } catch (Exception e) {
        return ResponseEntity.badRequest().body(e.getMessage());
    }
}
    
 @PostMapping("/login")
public ResponseEntity<?> login(@RequestBody accountentity user) {
    try {
        return ResponseEntity.ok(
                service.login(user.getEmail(), user.getPassword())
        );
    } catch (Exception e) {
        return ResponseEntity.badRequest().body(e.getMessage());
    }
}

    
    @GetMapping("/get")
    public List<accountentity> getAllAccounts() {
        return service.getAll();
    }

    
    @GetMapping("/get/{id}")
    public accountentity getAccount(@PathVariable Long id) {
        return service.getById(id);
    }

    
    @GetMapping("/email/{email}")
    public accountentity getByEmail(@PathVariable String email) {
        return service.getByEmail(email);
    }

    
    @PutMapping("/update/{id}")
    public accountentity update(@PathVariable Long id,
                                @RequestBody accountentity user) {
        return service.update(id, user);
    }

    
    @DeleteMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        return service.delete(id);
    }
    @PatchMapping("/patch/{id}")
    public accountentity patchAccount(@PathVariable Long id,
                                  @RequestBody accountentity user) {
    return service.patchAccount(id, user);
   }

}
