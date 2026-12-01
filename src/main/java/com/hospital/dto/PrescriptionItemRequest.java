package com.hospital.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record PrescriptionItemRequest(
        @NotBlank(message = "Medicine name is required")
        @Size(max = 150)
        String medicineName,

        @NotBlank(message = "Dosage is required")
        @Size(max = 100)
        String dosage,

        @NotBlank(message = "Frequency is required")
        @Size(max = 100)
        String frequency,

        @NotNull(message = "Duration is required")
        @Min(value = 1, message = "Duration must be at least one day")
        Integer durationDays,

        @Size(max = 500)
        String instructions

)  {
}
