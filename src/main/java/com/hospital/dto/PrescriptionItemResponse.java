package com.hospital.dto;

public record PrescriptionItemResponse(

        Long id,

        String medicineName,

        String dosage,

        String frequency,

        Integer durationDays,

        String instructions

) {
}
