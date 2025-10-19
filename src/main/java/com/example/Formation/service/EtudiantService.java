package com.example.Formation.service;

import com.example.Formation.dto.request.EtudiantDTO;
import com.example.Formation.dto.request.UserCredentialsDTO;
import com.example.Formation.model.entity.Etudiant;
import com.example.Formation.model.entity.Prof;
import com.example.Formation.model.enums.Role;
import com.example.Formation.repository.EtudiantRepository;
import com.example.Formation.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class EtudiantService {
    @Autowired
    private final EtudiantRepository etudiantRepository;
    @Autowired
    private final UserRepository userRepository;

    private final PasswordEncoder passwordEncoder;

    public List<Etudiant> getAllEtudiants(){
        return etudiantRepository.findAll();
    }

    public Etudiant getEtudiantById(Long Id){
        return etudiantRepository.findById(Id).orElseThrow(()-> new RuntimeException("Etudiant introuvable"));
    }

    public Etudiant createOrUpdateEtudiantProfile(Long Id, EtudiantDTO dto){
        Etudiant etudiant = (Etudiant) userRepository.findById(Id).orElseThrow(()-> new RuntimeException("Utilisateur introuvable"));
        etudiant.setDateNaissance(dto.user().dateNaissance());
        etudiant.setNom(dto.user().nom());
        etudiant.setPrenom(dto.user().prenom());
        etudiant.setNationality(dto.user().nationality());
        return etudiantRepository.save(etudiant);
    }
}
