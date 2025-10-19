package com.example.Formation.controller;

import com.example.Formation.dto.request.FormationDTO;
import com.example.Formation.model.entity.Formation;
import com.example.Formation.model.entity.Prof;
import com.example.Formation.model.enums.FormationCategory;
import com.example.Formation.model.enums.FormationType;
import com.example.Formation.service.FormationService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

@RestController
@RequestMapping("/formations")
@RequiredArgsConstructor
public class FormationController {

    @Autowired
    private final FormationService formationService;

    @GetMapping("/")
    Page<Formation> getAllFormations(@RequestParam(defaultValue = "0") int page,
                                     @RequestParam(defaultValue = "6") int size){
        return formationService.getAllFormation(page, size);
    }


    @GetMapping("/formation-for-prof")
    @PreAuthorize("hasRole('PROF')")
    Page<Formation> getFormationForProf(@AuthenticationPrincipal Prof prof,
                                        @RequestParam(defaultValue = "0") int page,
                                        @RequestParam(defaultValue = "6") int size){
        System.out.println(prof+"*******PROF*******");
        return formationService.getFormationsForProf(prof, page, size);
    }

    @GetMapping("/formation-by-prof-id/{id}")
    Page<Formation> getFormationByProfId(@PathVariable("id") Long Id,
                                         @RequestParam(defaultValue = "0") int page,
                                         @RequestParam(defaultValue = "6") int size){
        return formationService.getFormationsByProfId(Id, page, size);
    }

    @GetMapping("/formation-by-id/{id}")
    Formation getFormationById(@PathVariable("id") Long Id){
        return formationService.getFormationById(Id);
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('PROF')")
    ResponseEntity<HttpStatus> deleteFormationById(@PathVariable("id") Long Id, @AuthenticationPrincipal Prof prof){
        formationService.deleteFormationById(Id, prof);
        return ResponseEntity.ok(HttpStatus.OK);
    }

    @PostMapping(consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    @PreAuthorize("hasRole('PROF')")
    ResponseEntity<Formation> createOrUpdateFormation(
            @RequestParam(required = false) Long Id,
            @RequestParam("title") String title,
            @RequestParam("description") String description,
            @RequestParam("category") FormationCategory category,
            @RequestParam("type") FormationType type,
            @RequestParam("price") double price,
            @RequestParam(value = "image", required = false) MultipartFile image,
            @AuthenticationPrincipal Prof prof
    ) throws IOException {
        FormationDTO dto = new FormationDTO(
                title,
                description,
                category,
                type,
                price,
                image != null ? image.getBytes() : null
        );
        return ResponseEntity.ok(formationService.createOrUpdateFormation(Id,dto,prof));
    }
}
