package com.example.exercise.web.request;

import java.time.LocalDate;

import jakarta.validation.constraints.*;

public class TodoUpdateRequest {
    @Size(max = 255)
    private String description;

    private LocalDate deadline;

    private Boolean done;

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

    public Boolean getDone() {
        return done;
    }

    public void setDone(Boolean done) {
        this.done = done;
    }
}
