package com.example.carelin.security;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;

import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import com.example.carelin.util.JwtFilter;

@Configuration
@EnableMethodSecurity
public class SecurityConfig {

    @Autowired
    private JwtFilter jwtFilter;

    @Bean
    public PasswordEncoder passwordEncoder() {

        return new BCryptPasswordEncoder();

    }

    @Bean
    public AuthenticationManager authenticationManager(
            AuthenticationConfiguration configuration)
            throws Exception {

        return configuration.getAuthenticationManager();

    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http)
            throws Exception {

        http

                // Disable CSRF
                .csrf(csrf -> csrf.disable())

                // Enable CORS
                .cors(cors -> {
                })

                // Stateless Session
                .sessionManagement(session -> session
                        .sessionCreationPolicy(SessionCreationPolicy.STATELESS))

                // Authorization
                .authorizeHttpRequests(auth -> auth

                        // Public APIs
                        .requestMatchers(
            "/account/register",
            "/account/login"
    ).permitAll()

    .requestMatchers(
            "/account/get",
            "/account/get/**",
            "/account/email/**"
    ).hasAnyRole("ADMIN","DOCTOR")

    .requestMatchers(
            "/account/update/**",
            "/account/patch/**"
    ).hasAnyRole("ADMIN","DOCTOR","PATIENT")

    .requestMatchers(
            "/account/delete/**"
    ).hasRole("ADMIN")

    // ================= APPOINTMENT =================

    .requestMatchers(
            "/app/postapp"
    ).hasRole("PATIENT")

    .requestMatchers(
            "/app/getapp"
    ).hasAnyRole("ADMIN","DOCTOR","PATIENT")

    .requestMatchers(
            "/app/getapp/**"
    ).hasAnyRole("ADMIN","DOCTOR","PATIENT")

    .requestMatchers(
            "/app/getapp/medication/**"
    ).hasAnyRole("ADMIN","DOCTOR")

    .requestMatchers(
            "/app/update/**",
            "/app/patch/**"
    ).hasAnyRole("ADMIN","DOCTOR")

    .requestMatchers(
            "/app/delete/**"
    ).hasRole("ADMIN")

    // ================= DOCTOR =================

    .requestMatchers(
            "/doc/postData"
    ).hasRole("ADMIN")

    .requestMatchers(
            "/doc/getdoc",
            "/doc/getdoc/**"
    ).hasAnyRole("ADMIN","DOCTOR","PATIENT")

    .requestMatchers(
            "/doc/update/**",
            "/doc/patch/**",
            "/doc/delete/**"
    ).hasRole("ADMIN")

    // ================= PATIENT =================

    .requestMatchers(
            "/pat/postpat"
    ).hasAnyRole("ADMIN","PATIENT")

    .requestMatchers(
            "/pat/getpat"
    ).hasAnyRole("ADMIN","DOCTOR")

    .requestMatchers(
            "/pat/getpat/**"
    ).hasAnyRole("ADMIN","DOCTOR","PATIENT")

    .requestMatchers(
            "/pat/update/**",
            "/pat/patch/**"
    ).hasAnyRole("ADMIN","PATIENT")

    .requestMatchers(
            "/pat/delete/**"
    ).hasRole("ADMIN")

    // ================= DOCTOR AVAILABILITY =================

    .requestMatchers(
            "/ava/postava"
    ).hasAnyRole("ADMIN","DOCTOR")

    .requestMatchers(
            "/ava/getava",
            "/ava/getava/**"
    ).hasAnyRole("ADMIN","DOCTOR","PATIENT")

    .requestMatchers(
            "/ava/bookslot/**"
    ).hasRole("PATIENT")

    .requestMatchers(
            "/ava/update/**",
            "/ava/patch/**",
            "/ava/delete/**"
    ).hasAnyRole("ADMIN","DOCTOR")

    // ================= PRESCRIPTION =================

    .requestMatchers(
            "/pres/postpre"
    ).hasAnyRole("ADMIN","DOCTOR")

    .requestMatchers(
            "/pres/getpre/**"
    ).hasAnyRole("ADMIN","DOCTOR","PATIENT")

    .requestMatchers(
            "/pres/update/**",
            "/pres/patch/**",
            "/pres/delete/**"
    ).hasAnyRole("ADMIN","DOCTOR")

    .anyRequest()
    .authenticated()
)

                // JWT Filter
                .addFilterBefore(jwtFilter,
                        UsernamePasswordAuthenticationFilter.class);

        return http.build();

    }

}