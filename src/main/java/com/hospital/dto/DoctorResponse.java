package com.hospital.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record DoctorResponse(

        Long id,
        String fullName,
        String specialization,
        String qualification,
        Integer experienceYears,
        String phone,
        String email,
        BigDecimal consultationFee,
        Boolean available,
        LocalDateTime createdAt

) {
}
