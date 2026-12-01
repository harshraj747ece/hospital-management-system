package com.hospital.dto;

import com.hospital.entity.AppointmentStatus;

import java.time.LocalDateTime;

public record AppointmentResponse(Long id,

                                  Long patientId,

                                  String patientName,

                                  Long doctorId,

                                  String doctorName,

                                  LocalDateTime startTime,

                                  LocalDateTime endTime,

                                  String reason,

                                  AppointmentStatus status,

                                  LocalDateTime createdAt

)  {
}
