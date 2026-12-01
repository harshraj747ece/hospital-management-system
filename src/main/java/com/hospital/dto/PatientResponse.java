package com.hospital.dto;

import java.time.LocalDate;
import java.time.LocalDateTime;

public record PatientResponse(

        Long id,
        String firstName,

        String lastName,
        LocalDate dateOfBirth,

        String gender,

        String phone,

        String email,

        String address,

        LocalDateTime createdAt

) {
}
