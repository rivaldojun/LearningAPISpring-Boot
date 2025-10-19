package com.example.Formation.repository;

import com.example.Formation.model.entity.EtudiantVue;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EtudiantVueRepository extends JpaRepository<EtudiantVue, Long> {
}
