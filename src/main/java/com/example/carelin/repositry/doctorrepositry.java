package com.example.carelin.repositry;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.carelin.entity.doctorentity;

@Repository
public interface doctorrepositry extends JpaRepository<doctorentity,Integer> {

}

