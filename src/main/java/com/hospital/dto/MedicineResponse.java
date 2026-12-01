package com.hospital.dto;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

public record MedicineResponse(
        Long id,
        String name,
        String manufacturer,
        String category,
        BigDecimal price,
        Integer quantity,
        Integer minimumStock,
        LocalDate expiryDate,
        boolean lowStock,
        LocalDateTime createdAt

) {
}
