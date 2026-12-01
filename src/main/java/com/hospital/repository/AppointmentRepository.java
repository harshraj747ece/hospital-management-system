package com.hospital.repository;

import com.hospital.entity.Appointment;
import com.hospital.entity.AppointmentStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface AppointmentRepository extends JpaRepository<Appointment,Long> {

    List<Appointment> findByPatientId(Long patientId);

    List<Appointment> findByDoctorId(Long doctorId);

    @Query("""
            SELECT COUNT(a)
            FROM Appointment a
            WHERE a.doctor.id = :doctorId
            AND a.status <> :cancelledStatus
            AND a.startTime < :requestedEnd
            AND a.endTime > :requestedStart
            """)
    long countDoctorOverlappingAppointments(
            @Param("doctorId") Long doctorId,
            @Param("requestedStart")
            java.time.LocalDateTime requestedStart,
            @Param("requestedEnd")
            java.time.LocalDateTime requestedEnd,
            @Param("cancelledStatus")
            AppointmentStatus cancelledStatus
    );

    @Query("""
            SELECT COUNT(a)
            FROM Appointment a
            WHERE a.patient.id = :patientId
            AND a.status <> :cancelledStatus
            AND a.startTime < :requestedEnd
            AND a.endTime > :requestedStart
            """)
    long countPatientOverlappingAppointments(
            @Param("patientId") Long patientId,
            @Param("requestedStart")
            java.time.LocalDateTime requestedStart,
            @Param("requestedEnd")
            java.time.LocalDateTime requestedEnd,
            @Param("cancelledStatus")
            AppointmentStatus cancelledStatus
    );
}

