package com.example.Formation.controller;


import com.example.Formation.dto.request.CommentDTO;
import com.example.Formation.model.entity.Etudiant;
import com.example.Formation.model.entity.EtudiantComment;
import com.example.Formation.service.EtudiantCommentService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/etudiant-comments")
@RequiredArgsConstructor
public class EtudiantCommentController {

    @Autowired
    private final EtudiantCommentService etudiantCommentService;

    @GetMapping("/{formationId}")
    public Page<EtudiantComment> getPostComments(@PathVariable("formationId") Long formationId,
                                                @RequestParam(defaultValue = "0") int page,
                                                @RequestParam(defaultValue = "6") int size){
        return etudiantCommentService.getCommentByPostId(formationId, page, size);
    }

    @GetMapping("/comment-by-id/{commentId}")
    public EtudiantComment getCommentById(@PathVariable("commentId") Long commentId){
        return etudiantCommentService.getCommentById(commentId);
    }

    @PostMapping("/{formationId}")
    public ResponseEntity<EtudiantComment> addCommentToPost(@PathVariable("formationId") Long formationId, @RequestBody CommentDTO dto, @AuthenticationPrincipal Etudiant etudiant){
        System.out.println(dto.comment()+"********COMMENT CONTROLLER********");
        return ResponseEntity.ok(etudiantCommentService.addComment(dto.comment(), formationId, etudiant));
    }

    @DeleteMapping("/{commentId}")
    public void deleteComment(@PathVariable("commentId") Long commentId){
        etudiantCommentService.deleteComment(commentId);
    }

}
