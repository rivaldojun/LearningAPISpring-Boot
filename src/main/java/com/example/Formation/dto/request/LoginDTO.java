package com.example.Formation.dto.request;

import lombok.NonNull;

public record LoginDTO(
        @NonNull
        String email,
        @NonNull
        String password
) {}

