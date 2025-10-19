package com.example.Formation.service;

import com.example.Formation.model.entity.Etudiant;
import com.example.Formation.model.entity.EtudiantLike;
import com.example.Formation.model.entity.Formation;
import com.example.Formation.repository.EtudiantLikeRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class EtudiantLikeService {
    @Autowired
    private final EtudiantLikeRepository etudiantLikeRepository;
    @Autowired
    private final FormationService formationService;

    public int getLikeCountByFormationId(Long formationId) {
        return etudiantLikeRepository.countByFormationId(formationId);
    }

    public EtudiantLike addLikeToFormation(Long formationId, Etudiant etudiant) {
        EtudiantLike like = new EtudiantLike();
        like.setFormation(formationService.getFormationById(formationId));
        like.setEtudiant(etudiant);
        return etudiantLikeRepository.save(like);
    }

    public boolean hasLiked(Long formationId, Long etudiantId){
        return etudiantLikeRepository.existsByEtudiantIdAndFormationId(etudiantId, formationId);
    }

    @Transactional
    public void deleteLike(Long formationId, Long etudiantId) {
            etudiantLikeRepository.deleteByEtudiantIdAndFormationId(etudiantId, formationId);
    }
}
