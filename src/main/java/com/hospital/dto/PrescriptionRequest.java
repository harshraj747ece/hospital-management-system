package com.hospital.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.util.List;

public record PrescriptionRequest(@NotNull(message = "Appointment ID is required")
                                          Long appointmentId,

                                  @Size(max = 1000)
                                          String diagnosis,

                                  @Size(max = 1000)
                                          String instructions,

                                  @NotEmpty(message = "At least one medicine is required")
                                  List<@Valid PrescriptionItemRequest> medicines

)  {
}
