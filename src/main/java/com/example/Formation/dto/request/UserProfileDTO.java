package com.example.Formation.dto.request;

import com.example.Formation.model.enums.Nationality;

import java.time.LocalDate;

public record UserProfileDTO(String nom, String prenom, LocalDate dateNaissance, Nationality nationality) {
}
