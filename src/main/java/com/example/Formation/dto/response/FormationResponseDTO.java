package com.example.Formation.dto.response;

import com.example.Formation.model.entity.Formation;

public record FormationResponseDTO(Formation formation, Long ProfUserId) {
}
