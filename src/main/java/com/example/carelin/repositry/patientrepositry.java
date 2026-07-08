package com.example.carelin.repositry;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.carelin.entity.patiententity;

public interface patientrepositry  extends JpaRepository<patiententity,Integer>{

}

