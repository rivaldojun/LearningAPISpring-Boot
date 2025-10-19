package com.example.Formation.service;


import com.example.Formation.model.entity.Etudiant;
import com.example.Formation.model.entity.EtudiantComment;
import com.example.Formation.model.entity.Formation;
import com.example.Formation.repository.EtudiantCommentRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class EtudiantCommentService {
    @Autowired
    private final EtudiantCommentRepository etudiantCommentRepository;

    @Autowired
    private final FormationService formationService;

    public Page<EtudiantComment> getCommentByPostId(Long formationId, int page, int size) {
        Pageable pageable = PageRequest.of(page, size);
        return etudiantCommentRepository.findByFormationIdOrderByCreatedAtDesc(formationId, pageable);
    }

    public EtudiantComment addComment(String comment, Long formationId, Etudiant etudiant) {
        EtudiantComment commentEntity = new EtudiantComment();
        Formation formation = formationService.getFormationById(formationId);
        if (formation == null) {
            throw new EntityNotFoundException("Formation non trouvée pour l'id: " + formationId);
        }
        if (etudiant == null) {
            throw new IllegalArgumentException("L'étudiant ne peut pas être null");
        }
        commentEntity.setFormation(formation);
        commentEntity.setEtudiant(etudiant);
        commentEntity.setComment(comment);
        return etudiantCommentRepository.save(commentEntity);
    }

    public void deleteComment(Long commentId) {
        if(commentId != null){
            etudiantCommentRepository.deleteById(commentId);
        }

    }

    public EtudiantComment getCommentById(Long commentId){
        return etudiantCommentRepository.findById(commentId).orElseThrow();
    }

    }
