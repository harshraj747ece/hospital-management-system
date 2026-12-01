package com.hospital.service;

import com.hospital.dto.AppointmentRequest;
import com.hospital.dto.AppointmentResponse;
import com.hospital.dto.AppointmentStatusRequest;

import java.util.List;

public interface AppointmentService {

        AppointmentResponse bookAppointment(AppointmentRequest request);

        List<AppointmentResponse> getAllAppointments();

        AppointmentResponse getAppointmentById(Long id);

        List<AppointmentResponse> getAppointmentsByPatient(Long patientId);

        List<AppointmentResponse> getAppointmentsByDoctor(Long doctorId);

        AppointmentResponse updateAppointmentStatus(
            Long id,
            AppointmentStatusRequest request
    );

        AppointmentResponse cancelAppointment(Long id);

}
