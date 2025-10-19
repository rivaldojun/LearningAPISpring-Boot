package com.example.Formation.repository;

import com.example.Formation.model.entity.EtudiantComment;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EtudiantCommentRepository extends JpaRepository<EtudiantComment, Long> {
    public Page<EtudiantComment> findByFormationIdOrderByCreatedAtDesc(Long formationId, Pageable pageable);
}
