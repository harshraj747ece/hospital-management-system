package com.hospital.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;

public record BillingRequest(

        @NotNull
        Long appointmentId,

        @NotNull
        @DecimalMin("0.0")
        @Digits(integer = 8, fraction = 2)
        BigDecimal medicineCharges,

        @NotNull
        @DecimalMin("0.0")
        @Digits(integer = 8, fraction = 2)
        BigDecimal otherCharges

)  {
}
