package de.rami.appointmentapi.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.time.LocalDateTime;

public record Appointment(
        Long id,
        @NotBlank String patientName,
        @NotBlank String doctorName,
        @NotNull LocalDateTime start,
        @Positive int durationMinutes) {
}
