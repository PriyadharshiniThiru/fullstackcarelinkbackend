package com.example.carelin.service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.example.carelin.entity.accountentity;
import com.example.carelin.exception.CareLinkAlreadyExistsException;
import com.example.carelin.exception.CareLinkNotFoundException;
import com.example.carelin.repositry.accountrepositry;

@Service
public class accountservice {

    @Autowired
    private accountrepositry repo;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private JwtService jwtService;

    // Register
    public accountentity register(accountentity user) {

        if (repo.existsByEmail(user.getEmail())) {
            throw new CareLinkAlreadyExistsException("Email already exists");
        }

        user.setPassword(passwordEncoder.encode(user.getPassword()));

        return repo.save(user);
    }

    // Login
    public Map<String, Object> login(String email, String password) {

    accountentity user = repo.findByEmail(email)
            .orElseThrow(() ->
                    new CareLinkNotFoundException("Invalid Email"));

    if (!passwordEncoder.matches(password, user.getPassword())) {
        throw new CareLinkNotFoundException("Invalid Password");
    }

    String token = jwtService.generateToken(email);

    Map<String, Object> response = new HashMap<>();
    response.put("token", token);
    response.put("email", user.getEmail());
    response.put("role", user.getRole().name());
    response.put("active", user.isActive());

    return response;
}
    
    public List<accountentity> getAll() {
        return repo.findAll();
    }

    
    public accountentity getById(Long id) {

        return repo.findById(id)
                .orElseThrow(() ->
                        new CareLinkNotFoundException("User Not Found"));
    }

    
    public accountentity getByEmail(String email) {

        return repo.findByEmail(email)
                .orElseThrow(() ->
                        new CareLinkNotFoundException("User Not Found"));
    }

    
    public accountentity update(Long id, accountentity user) {

        accountentity old = getById(id);

        if (user.getEmail() != null
                && !user.getEmail().equals(old.getEmail())
                && repo.existsByEmail(user.getEmail())) {

            throw new CareLinkAlreadyExistsException("Email already exists");
        }

        if (user.getEmail() != null) {
            old.setEmail(user.getEmail());
        }

        if (user.getPassword() != null && !user.getPassword().isEmpty()) {
            old.setPassword(passwordEncoder.encode(user.getPassword()));
        }

        if (user.getRole() != null) {
            old.setRole(user.getRole());
        }

        old.setActive(user.isActive());

        return repo.save(old);
    }

    
    public String delete(Long id) {

        accountentity user = getById(id);

        repo.delete(user);

        return "Account Deleted Successfully";
    }

    // Patch Account (PATCH)
    public accountentity patchAccount(Long id, accountentity user) {

        accountentity old = getById(id);

        if (user.getEmail() != null) {

            if (!user.getEmail().equals(old.getEmail())
                    && repo.existsByEmail(user.getEmail())) {

                throw new CareLinkAlreadyExistsException("Email already exists");
            }

            old.setEmail(user.getEmail());
        }

        if (user.getPassword() != null
                && !user.getPassword().isEmpty()) {

            old.setPassword(passwordEncoder.encode(user.getPassword()));
        }

        if (user.getRole() != null) {
            old.setRole(user.getRole());
        }

        old.setActive(user.isActive());

        return repo.save(old);
    }
}