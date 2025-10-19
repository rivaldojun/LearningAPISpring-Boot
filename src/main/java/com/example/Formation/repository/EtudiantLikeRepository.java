package com.example.Formation.repository;

import com.example.Formation.model.entity.EtudiantLike;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EtudiantLikeRepository extends JpaRepository<EtudiantLike, Long> {
    public int countByFormationId(Long formationId);
    public boolean existsByEtudiantIdAndFormationId(Long etudiantId, Long formationId);
    public void deleteByEtudiantIdAndFormationId(Long etudiantId, Long formationId);
}
