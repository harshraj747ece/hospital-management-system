package com.hospital.service;

import com.hospital.dto.PrescriptionRequest;
import com.hospital.dto.PrescriptionResponse;

import java.util.List;

public interface PrescriptionService {


    PrescriptionResponse createPrescription(PrescriptionRequest request);

    List<PrescriptionResponse> getAllPrescriptions();

    PrescriptionResponse getPrescriptionById(Long id);

    PrescriptionResponse getPrescriptionByAppointmentId(Long appointmentId);

    List<PrescriptionResponse> getPrescriptionsByPatient(Long patientId);

    PrescriptionResponse updatePrescription(Long id, PrescriptionRequest request);

    void deletePrescription(Long id);

}
