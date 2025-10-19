package com.example.Formation.repository;

import com.example.Formation.model.entity.EtudiantPaid;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EtudiantPaidRepository extends JpaRepository<EtudiantPaid, Long> {
}
