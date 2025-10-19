package com.example.Formation.controller;


import com.example.Formation.dto.request.EtudiantDTO;
import com.example.Formation.dto.request.ProfDTO;
import com.example.Formation.dto.request.UserCredentialsDTO;
import com.example.Formation.model.entity.Etudiant;
import com.example.Formation.model.entity.Prof;
import com.example.Formation.service.EtudiantService;
import lombok.RequiredArgsConstructor;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/etudiants")
@RequiredArgsConstructor
public class EtudiantController {

    private static final Logger log = LogManager.getLogger(EtudiantController.class);
    @Autowired
    private final EtudiantService etudiantService;


    @GetMapping("/")
    public List<Etudiant> getAllEtudiant(){
        return etudiantService.getAllEtudiants();
    }


    @GetMapping("/{id}")
    public Etudiant getEtudiantById(@PathVariable("id") Long Id){
        return etudiantService.getEtudiantById(Id);
    }

    @PutMapping("/{id}")
    public Etudiant updateEtudiantProfile(@PathVariable("id") Long Id, @RequestBody EtudiantDTO dto){
        log.info("dto"+dto);
        return etudiantService.createOrUpdateEtudiantProfile(Id, dto);
    }
}
