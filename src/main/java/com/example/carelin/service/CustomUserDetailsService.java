package com.example.carelin.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.example.carelin.entity.accountentity;
import com.example.carelin.exception.CareLinkNotFoundException;
import com.example.carelin.repositry.accountrepositry;

@Service
public class CustomUserDetailsService implements UserDetailsService {

    @Autowired
    private accountrepositry repo;

    @Override
    public UserDetails loadUserByUsername(String email)
            throws UsernameNotFoundException {

        accountentity user = repo.findByEmail(email)
                .orElseThrow(() ->
                        new CareLinkNotFoundException("User Not Found"));

        String roleName = user.getRole().name();
        if ("CLINIC_ADMIN".equals(roleName)) {
            roleName = "ADMIN";
        }

        return User.builder()
                .username(user.getEmail())
                .password(user.getPassword())
                .roles(roleName)
                .build();
    }
    
}