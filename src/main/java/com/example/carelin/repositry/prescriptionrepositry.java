package com.example.carelin.repositry;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.carelin.entity.prescriptionentity;

@Repository
public interface prescriptionrepositry extends JpaRepository<prescriptionentity,Integer> {

}

