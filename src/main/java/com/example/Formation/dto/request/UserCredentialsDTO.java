package com.example.Formation.dto.request;

import com.example.Formation.model.enums.Role;
import lombok.NonNull;

public record UserCredentialsDTO(
        @NonNull
        String email,
        @NonNull
        String password,
        @NonNull
        Role role) { }
