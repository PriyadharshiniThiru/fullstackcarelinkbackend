package com.example.carelin.repositry;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.carelin.entity.appointentity;

public interface appointrepositry  extends JpaRepository<appointentity,Integer>{
Optional<appointentity> findByMedication(String medication);
}

