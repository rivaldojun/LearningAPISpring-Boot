package com.example.Formation.controller;

import com.example.Formation.model.entity.Etudiant;
import com.example.Formation.model.entity.EtudiantLike;
import com.example.Formation.service.EtudiantLikeService;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/etudiant-likes")
public class EtudiantLikeController {

    @Autowired
    private final EtudiantLikeService etudiantLikeService;

    @GetMapping("/count/{formationId}")
    public int getLikeCount(@PathVariable("formationId") Long formationId) {
        return etudiantLikeService.getLikeCountByFormationId(formationId);
    }

    @GetMapping("/has-liked/{formationId}")
    public boolean hasliked(@PathVariable("formationId") Long formationId, @AuthenticationPrincipal Etudiant etudiant) {
        return etudiantLikeService.hasLiked(formationId, etudiant.getId());
    }

    @PostMapping("/{formationId}" )
    public EtudiantLike addLikeToFormation(@PathVariable("formationId") Long formationId, @AuthenticationPrincipal Etudiant etudiant) {
        return etudiantLikeService.addLikeToFormation(formationId, etudiant);
    }

    @DeleteMapping("/{formationId}" )
    public void deleteLike(@PathVariable("formationId") Long formationId, @AuthenticationPrincipal Etudiant etudiant) {
        etudiantLikeService.deleteLike(formationId, etudiant.getId());
    }

}
