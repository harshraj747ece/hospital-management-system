package com.hospital.dto;

import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.time.LocalDateTime;

public record AppointmentRequest(
        @NotNull(message = "Patient ID is required")
        Long patientId,

        @NotNull(message = "Doctor ID is required")
        Long doctorId,

        @NotNull(message = "Appointment start time is required")
        @Future(message = "Appointment must be in the future")
        LocalDateTime startTime,

        @NotNull(message = "Appointment end time is required")
        LocalDateTime endTime,

        @Size(max = 500, message = "Reason cannot exceed 500 characters")
        String reason

) {
}
