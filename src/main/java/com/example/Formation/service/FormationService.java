package com.example.Formation.service;

import com.example.Formation.dto.request.FormationDTO;
import com.example.Formation.model.entity.Formation;
import com.example.Formation.model.entity.Prof;
import com.example.Formation.model.entity.User;
import com.example.Formation.repository.FormationRepository;
import com.example.Formation.repository.ProfRepository;
import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.data.web.SpringDataWebProperties;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.util.Collections;
import java.util.List;

@Service
@RequiredArgsConstructor
public class FormationService {

    @Autowired
    private final FormationRepository formationRepository;

    @Autowired
    private final ProfRepository profRepository;

    public Page<Formation> getAllFormation(int page, int size){
        Pageable pageable = PageRequest.of(page, size);
        return formationRepository.findAll(pageable);
    }

    public Page<Formation> getFormationsForProf(Prof prof, int page, int size) {
        if (prof != null) {
            Pageable pageable = PageRequest.of(page, size);
            return formationRepository.findByProfId(prof.getId(), pageable);
        }
        return Page.empty();
    }

    public Page<Formation> getFormationsByProfId(Long profId, int page, int size) {
        Prof prof = profRepository.findById(profId)
                .orElseThrow(() -> new EntityNotFoundException("Professeur non trouvé"));
        Pageable pageable = PageRequest.of(page, size);
        return formationRepository.findByProfId(prof.getId(), pageable);
    }

    public Formation getFormationById(Long formationId) {
        return formationRepository.findById(formationId)
                .orElseThrow(() -> new EntityNotFoundException("Professeur non trouvé"));
    }

    public void deleteFormationById(Long formationId, Prof currentProf) {
        if (currentProf == null) {
            throw new AccessDeniedException("Seuls les profs peuvent créer ou modifier une formation");
        }
        Formation formation = formationRepository.findById(formationId).orElseThrow(() -> new EntityNotFoundException("Formation non trouvée avec l'ID " + formationId));
        if (!formation.getProf().getId().equals(currentProf.getId())) {
            throw new AccessDeniedException("Vous ne pouvez supprimer que vos propres formations");
        }
        formationRepository.deleteById(formationId);
    }

    @Transactional
    public Formation createOrUpdateFormation(Long id, FormationDTO dto, Prof currentProf) throws IOException {

        if (currentProf == null) {
            throw new AccessDeniedException("Seuls les profs peuvent créer ou modifier une formation");
        }

        Formation formation = (id != null)
                ? formationRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Formation non trouvée avec l'ID " + id))
                : new Formation();

        if (id != null) {
            if (!formation.getProf().getId().equals(currentProf.getId())) {
                throw new AccessDeniedException("Vous ne pouvez modifier que vos propres formations");
            }
        }
        else {
            formation.setProf(currentProf);
        }
        formation.setTitle(dto.title());
        formation.setDescription(dto.description());
        formation.setCategory(dto.category());
        formation.setType(dto.type());
        formation.setPrice(dto.price());
        formation.setImage(dto.image());

        return formationRepository.save(formation);
    }
}
