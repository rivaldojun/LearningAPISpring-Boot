package com.example.Formation.dto.request;

import com.example.Formation.model.enums.FormationCategory;
import com.example.Formation.model.enums.FormationType;
import org.springframework.web.multipart.MultipartFile;

public record FormationDTO(String title, String description, FormationCategory category, FormationType type, double price, byte[] image) {
}
