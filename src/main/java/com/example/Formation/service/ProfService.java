package com.example.Formation.service;

import com.example.Formation.dto.request.ProfDTO;
import com.example.Formation.dto.request.UserCredentialsDTO;
import com.example.Formation.model.entity.Prof;
import com.example.Formation.model.entity.User;
import com.example.Formation.model.enums.Role;
import com.example.Formation.repository.ProfRepository;
import com.example.Formation.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.nio.file.AccessDeniedException;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ProfService {
    @Autowired
    private final ProfRepository profRepository;
    @Autowired
    private final UserRepository userRepository;

    private final PasswordEncoder passwordEncoder;

    public List<Prof> getAllProfs(){
        return profRepository.findAll();
    }

    public Prof getProfById(Long Id){
        return profRepository.findById(Id).orElseThrow(()-> new RuntimeException("Prof introuvable"));
    }

    public Prof getProfByEmail(String email){
        return profRepository.findByEmail(email);
    }


    public Prof createOrUpdateProfProfile(Long Id,ProfDTO dto){
        System.out.println(dto+"sdfgh************************");
        Prof prof = (Prof) userRepository.findById(Id).orElseThrow(()-> new RuntimeException("Utilisateur introuvable"));
        prof.setDateNaissance(dto.user().dateNaissance());
        prof.setNom(dto.user().nom());
        prof.setPrenom(dto.user().prenom());
        prof.setNationality(dto.user().nationality());
        return profRepository.save(prof);
    }


}
