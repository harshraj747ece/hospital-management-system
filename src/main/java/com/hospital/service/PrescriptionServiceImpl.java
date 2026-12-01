package com.hospital.service;

import com.hospital.dto.PrescriptionItemRequest;
import com.hospital.dto.PrescriptionItemResponse;
import com.hospital.dto.PrescriptionRequest;
import com.hospital.dto.PrescriptionResponse;
import com.hospital.entity.*;
import com.hospital.exception.ResourceNotFoundException;
import com.hospital.repository.AppointmentRepository;
import com.hospital.repository.PatientRepository;
import com.hospital.repository.PrescriptionRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
@Transactional
public class PrescriptionServiceImpl implements PrescriptionService{
    private final PrescriptionRepository prescriptionRepository;
    private final AppointmentRepository appointmentRepository;
    private final PatientRepository patientRepository;

    public PrescriptionServiceImpl(
            PrescriptionRepository prescriptionRepository,
            AppointmentRepository appointmentRepository,
            PatientRepository patientRepository
    ) {
        this.prescriptionRepository = prescriptionRepository;
        this.appointmentRepository = appointmentRepository;
        this.patientRepository = patientRepository;
    }

    // Create Prescription
    @Override
    public PrescriptionResponse createPrescription(PrescriptionRequest request) {

        Appointment appointment = appointmentRepository
                .findById(request.appointmentId())
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Appointment not found with ID: " + request.appointmentId()
                        ));

        if (appointment.getStatus() != AppointmentStatus.CONFIRMED
                && appointment.getStatus() != AppointmentStatus.COMPLETED) {

            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "Prescription can only be created for confirmed or completed appointments"
            );
        }

        if (prescriptionRepository.existsByAppointmentId(request.appointmentId())) {

            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "Prescription already exists for this appointment"
            );
        }

        Prescription prescription = new Prescription();

        prescription.setAppointment(appointment);
        prescription.setDiagnosis(request.diagnosis());
        prescription.setInstructions(request.instructions());

        for (PrescriptionItemRequest itemRequest : request.medicines()) {

            PrescriptionItem item = new PrescriptionItem();

            item.setMedicineName(itemRequest.medicineName());
            item.setDosage(itemRequest.dosage());
            item.setFrequency(itemRequest.frequency());
            item.setDurationDays(itemRequest.durationDays());
            item.setInstructions(itemRequest.instructions());

            prescription.addMedicine(item);
        }

        Prescription savedPrescription =
                prescriptionRepository.save(prescription);

        return mapToResponse(savedPrescription);
    }

    // Get All Prescriptions
    @Override
    @org.springframework.transaction.annotation.Transactional(readOnly=true)
    public List<PrescriptionResponse> getAllPrescriptions() {

        return prescriptionRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    // Get Prescription By ID
    @Override
    @Transactional(readOnly = true)
    public PrescriptionResponse getPrescriptionById(Long id) {

        Prescription prescription = prescriptionRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Prescription not found with ID: " + id
                        ));

        return mapToResponse(prescription);
    }

    // Get Prescription By Appointment ID
    @Override
    @Transactional(readOnly = true)
    public PrescriptionResponse getPrescriptionByAppointmentId(Long appointmentId) {

        Prescription prescription = prescriptionRepository
                .findByAppointmentId(appointmentId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Prescription not found for appointment ID: " + appointmentId
                        ));

        return mapToResponse(prescription);
    }

    // Get Prescriptions By Patient
    @Override
    @Transactional(readOnly = true)
    public List<PrescriptionResponse> getPrescriptionsByPatient(Long patientId) {

        if (!patientRepository.existsById(patientId)) {
            throw new ResourceNotFoundException(
                    "Patient not found with ID: " + patientId
            );
        }

        return prescriptionRepository.findByAppointmentPatientId(patientId)
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    // Update Prescription
    @Override
    public PrescriptionResponse updatePrescription(
            Long id,
            PrescriptionRequest request
    ) {

        Prescription prescription = prescriptionRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Prescription not found with ID: " + id
                        ));

        if (!prescription.getAppointment().getId()
                .equals(request.appointmentId())) {

            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Appointment ID cannot be changed"
            );
        }

        prescription.setDiagnosis(request.diagnosis());
        prescription.setInstructions(request.instructions());

        prescription.getMedicines().clear();

        for (PrescriptionItemRequest itemRequest : request.medicines()) {

            PrescriptionItem item = new PrescriptionItem();

            item.setMedicineName(itemRequest.medicineName());
            item.setDosage(itemRequest.dosage());
            item.setFrequency(itemRequest.frequency());
            item.setDurationDays(itemRequest.durationDays());
            item.setInstructions(itemRequest.instructions());

            prescription.addMedicine(item);
        }

        Prescription updatedPrescription =
                prescriptionRepository.save(prescription);

        return mapToResponse(updatedPrescription);
    }

    // Delete Prescription
    @Override
    public void deletePrescription(Long id) {

        Prescription prescription = prescriptionRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Prescription not found with ID: " + id
                        ));

        prescriptionRepository.delete(prescription);
    }

    // Entity To DTO Mapping
    private PrescriptionResponse mapToResponse(Prescription prescription) {

        Appointment appointment = prescription.getAppointment();

        Patient patient = appointment.getPatient();

        Doctor doctor = appointment.getDoctor();

        List<PrescriptionItemResponse> medicineResponses =
                prescription.getMedicines()
                        .stream()
                        .map(item -> new PrescriptionItemResponse(
                                item.getId(),
                                item.getMedicineName(),
                                item.getDosage(),
                                item.getFrequency(),
                                item.getDurationDays(),
                                item.getInstructions()
                        ))
                        .toList();

        return new PrescriptionResponse(
                prescription.getId(),
                appointment.getId(),
                patient.getId(),
                patient.getFirstName() + " " + patient.getLastName(),
                doctor.getId(),
                doctor.getFullName(),
                prescription.getDiagnosis(),
                prescription.getInstructions(),
                prescription.getPrescribedAt(),
                medicineResponses
        );
    }

}
