package com.hospital.dto;

import com.hospital.entity.PaymentMethod;
import com.hospital.entity.PaymentStatus;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record BillingResponse(Long id,
                              Long appointmentId,
                              Long patientId,
                              String patientName,
                              String doctorName,
                              BigDecimal consultationFee,
                              BigDecimal medicineCharges,
                              BigDecimal otherCharges,
                              BigDecimal totalAmount,
                              BigDecimal paidAmount,
                              BigDecimal remainingAmount,
                              PaymentStatus paymentStatus,
                              PaymentMethod paymentMethod,
                              LocalDateTime generatedAt,
                              LocalDateTime paidAt

) {
}
