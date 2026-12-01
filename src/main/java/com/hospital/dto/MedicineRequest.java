package com.hospital.dto;

import jakarta.validation.constraints.*;

import java.math.BigDecimal;
import java.time.LocalDate;

public record MedicineRequest(
        @NotBlank
        @Size(max = 150)
        String name,

        @Size(max = 100)
        String manufacturer,

        @Size(max = 100)
        String category,

        @NotNull
        @DecimalMin("0.01")
        BigDecimal price,

        @NotNull
        @Min(0)
        Integer quantity,

        @NotNull
        @Min(0)
        Integer minimumStock,

        @Future
        LocalDate expiryDate

) {
}
