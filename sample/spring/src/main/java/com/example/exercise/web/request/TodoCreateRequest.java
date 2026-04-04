package com.example.exercise.web.request;

import java.time.LocalDate;

import jakarta.validation.constraints.*;

public class TodoCreateRequest {
    @NotBlank
    @Size(max = 255)
    private String description;

    @NotNull
    private LocalDate deadline;

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public LocalDate getDeadline() {
        return deadline;
    }

    public void setDeadline(LocalDate deadline) {
        this.deadline = deadline;
    }
}
