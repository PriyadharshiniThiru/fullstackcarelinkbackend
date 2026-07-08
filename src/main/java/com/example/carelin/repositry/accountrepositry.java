package com.example.carelin.repositry;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.carelin.entity.accountentity;

@Repository
public interface accountrepositry extends JpaRepository<accountentity, Long> {

    Optional<accountentity> findByEmail(String email);

    boolean existsByEmail(String email);

}
