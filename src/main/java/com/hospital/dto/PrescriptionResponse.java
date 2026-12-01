package com.hospital.dto;

import java.time.LocalDateTime;
import java.util.List;

public record PrescriptionResponse(
        Long id,

        Long appointmentId,

        Long patientId,

        String patientName,

        Long doctorId,

        String doctorName,

        String diagnosis,

        String instructions,

        LocalDateTime prescribedAt,

        List<PrescriptionItemResponse> medicines

)  {
}
