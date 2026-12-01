package com.hospital.service;

import com.hospital.dto.DoctorRequest;
import com.hospital.dto.DoctorResponse;
import com.hospital.entity.Doctor;
import com.hospital.exception.ResourceNotFoundException;
import com.hospital.repository.DoctorRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
@Service
@Transactional
public class DoctorServiceImpl implements DoctorService{


    private final DoctorRepository doctorRepository;

    public DoctorServiceImpl(DoctorRepository doctorRepository) {
        this.doctorRepository = doctorRepository;
    }

    // CREATE DOCTOR
    @Override
    public DoctorResponse createDoctor(DoctorRequest request) {

        if (doctorRepository.existsByPhone(request.phone())) {
            throw new IllegalArgumentException(
                    "Phone number already registered"
            );
        }

        if (request.email() != null
                && !request.email().isBlank()
                && doctorRepository.existsByEmail(request.email())) {

            throw new IllegalArgumentException(
                    "Email already registered"
            );
        }

        Doctor doctor = new Doctor();

        mapRequestToEntity(request, doctor);

        Doctor savedDoctor = doctorRepository.save(doctor);

        return mapToResponse(savedDoctor);
    }

    // GET ALL DOCTORS
    @Override
    @Transactional(readOnly = true)
    public List<DoctorResponse> getAllDoctors() {

        return doctorRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    // GET DOCTOR BY ID
    @Override
    @Transactional(readOnly = true)
    public DoctorResponse getDoctorById(Long id) {

        Doctor doctor = doctorRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Doctor not found with ID: " + id
                        )
                );

        return mapToResponse(doctor);
    }

    // UPDATE DOCTOR
    @Override
    public DoctorResponse updateDoctor(
            Long id,
            DoctorRequest request) {

        Doctor doctor = doctorRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Doctor not found with ID: " + id
                        )
                );

        if (doctorRepository.existsByPhoneAndIdNot(
                request.phone(), id)) {

            throw new IllegalArgumentException(
                    "Phone number already registered"
            );
        }

        if (request.email() != null
                && !request.email().isBlank()
                && doctorRepository.existsByEmailAndIdNot(
                request.email(), id)) {

            throw new IllegalArgumentException(
                    "Email already registered"
            );
        }

        mapRequestToEntity(request, doctor);

        Doctor updatedDoctor = doctorRepository.save(doctor);

        return mapToResponse(updatedDoctor);
    }

    // DELETE DOCTOR
    @Override
    public void deleteDoctor(Long id) {

        if (!doctorRepository.existsById(id)) {
            throw new ResourceNotFoundException(
                    "Doctor not found with ID: " + id
            );
        }

        doctorRepository.deleteById(id);
    }

    // SEARCH BY SPECIALIZATION
    @Override
    @Transactional(readOnly = true)
    public List<DoctorResponse> getDoctorsBySpecialization(
            String specialization) {

        return doctorRepository
                .findBySpecializationIgnoreCase(specialization)
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    // GET AVAILABLE DOCTORS
    @Override
    @Transactional(readOnly = true)
    public List<DoctorResponse> getAvailableDoctors() {

        return doctorRepository.findByAvailableTrue()
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    // REQUEST DTO TO ENTITY
    private void mapRequestToEntity(
            DoctorRequest request,
            Doctor doctor) {

        doctor.setFullName(request.fullName());
        doctor.setSpecialization(request.specialization());
        doctor.setQualification(request.qualification());
        doctor.setExperienceYears(request.experienceYears());
        doctor.setPhone(request.phone());
        doctor.setEmail(request.email());
        doctor.setConsultationFee(request.consultationFee());

        doctor.setAvailable(
                request.available() != null
                        ? request.available()
                        : true
        );
    }

    // ENTITY TO RESPONSE DTO
    private DoctorResponse mapToResponse(Doctor doctor) {

        return new DoctorResponse(
                doctor.getId(),
                doctor.getFullName(),
                doctor.getSpecialization(),
                doctor.getQualification(),
                doctor.getExperienceYears(),
                doctor.getPhone(),
                doctor.getEmail(),
                doctor.getConsultationFee(),
                doctor.getAvailable(),
                doctor.getCreatedAt()
        );
    }

}
