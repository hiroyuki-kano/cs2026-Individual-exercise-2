package com.example.exercise.web.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.time.LocalDate;

public record TodoCreateRequest(
        @NotBlank
        @Size(max = 255)
        String description,
        @NotNull
        LocalDate deadline) {
}
