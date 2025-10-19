package com.example.Formation.repository;

import com.example.Formation.model.entity.Prof;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProfRepository extends JpaRepository<Prof, Long> {
    Prof findByEmail(String email);
    Boolean existsByEmail(String email);
}
