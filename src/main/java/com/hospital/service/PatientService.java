package com.hospital.service;

import com.hospital.dto.PatientRequest;
import com.hospital.dto.PatientResponse;

import java.util.List;

public interface PatientService {
    PatientResponse createPatient(PatientRequest request);
    List<PatientResponse> getAllPatients();
    PatientResponse getPatientById(Long id);
    PatientResponse updatePatient(Long id, PatientRequest request);
    void deletePatient(Long id);

}


