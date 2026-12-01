package com.hospital.dto;

import jakarta.validation.constraints.*;

import java.math.BigDecimal;

public record DoctorRequest(


        @NotBlank(message = "Doctor name is required")
        @Size(max = 100)
        String fullName,

        @NotBlank(message = "Specialization is required")
        @Size(max = 100)
        String specialization,

        @NotBlank(message = "Qualification is required")
        @Size(max = 100)
        String qualification,

        @NotNull(message = "Experience is required")
        @Min(value = 0, message = "Experience cannot be negative")
        Integer experienceYears,

        @NotBlank(message = "Phone number is required")
        @Pattern(
                regexp = "^[0-9]{10}$",
                message = "Phone number must contain 10 digits"
        )
        String phone,

        @Email(message = "Invalid email address")
        String email,

        @NotNull(message = "Consultation fee is required")
        @DecimalMin(
                value = "0.0",
                message = "Consultation fee cannot be negative"
        )
        BigDecimal consultationFee,

        Boolean available


) {
}
