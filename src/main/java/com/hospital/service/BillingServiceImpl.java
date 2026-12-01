package com.hospital.service;

import com.hospital.dto.BillingRequest;
import com.hospital.dto.BillingResponse;
import com.hospital.dto.PaymentRequest;
import com.hospital.entity.Appointment;
import com.hospital.entity.AppointmentStatus;
import com.hospital.entity.Billing;
import com.hospital.entity.PaymentStatus;
import com.hospital.exception.ResourceNotFoundException;
import com.hospital.repository.AppointmentRepository;
import com.hospital.repository.BillingRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Service
@Transactional
public class BillingServiceImpl implements BillingService{
    private final BillingRepository billingRepository;
    private final AppointmentRepository appointmentRepository;

    public BillingServiceImpl(
            BillingRepository billingRepository,
            AppointmentRepository appointmentRepository) {
        this.billingRepository = billingRepository;
        this.appointmentRepository = appointmentRepository;
    }

    @Override
    public BillingResponse generateBill(BillingRequest request) {

        Appointment appointment = appointmentRepository.findById(request.appointmentId())
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Appointment not found with ID: " + request.appointmentId()));

        if (appointment.getStatus() != AppointmentStatus.COMPLETED) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Bill can only be generated for completed appointments");
        }

        if (billingRepository.existsByAppointmentId(request.appointmentId())) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "Bill already exists for this appointment");
        }

        BigDecimal consultationFee = appointment.getDoctor().getConsultationFee();

        if (consultationFee == null || consultationFee.signum() < 0) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Doctor consultation fee is invalid");
        }

        Billing billing = new Billing();

        billing.setAppointment(appointment);
        billing.setConsultationFee(consultationFee);
        billing.setMedicineCharges(request.medicineCharges());
        billing.setOtherCharges(request.otherCharges());

        BigDecimal total = consultationFee
                .add(request.medicineCharges())
                .add(request.otherCharges());

        billing.setTotalAmount(total);
        billing.setPaidAmount(BigDecimal.ZERO);
        billing.setPaymentStatus(PaymentStatus.PENDING);

        return mapToResponse(billingRepository.save(billing));
    }

    @Override
    @Transactional(readOnly = true)
    public List<BillingResponse> getAllBills() {
        return billingRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public BillingResponse getBillById(Long id) {
        return mapToResponse(findBill(id));
    }

    @Override
    @Transactional(readOnly = true)
    public BillingResponse getBillByAppointmentId(Long appointmentId) {
        Billing billing = billingRepository.findByAppointmentId(appointmentId)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Bill not found for appointment ID: " + appointmentId));

        return mapToResponse(billing);
    }

    @Override
    @Transactional(readOnly = true)
    public List<BillingResponse> getBillsByPatient(Long patientId) {
        return billingRepository.findByAppointmentPatientId(patientId)
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    @Override
    public BillingResponse makePayment(Long billId, PaymentRequest request) {

        Billing billing = findBill(billId);

        if (billing.getPaymentStatus() == PaymentStatus.PAID) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Bill is already fully paid");
        }

        BigDecimal newPaidAmount = billing.getPaidAmount().add(request.amount());

        if (newPaidAmount.compareTo(billing.getTotalAmount()) > 0) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Payment amount exceeds remaining balance");
        }

        billing.setPaidAmount(newPaidAmount);
        billing.setPaymentMethod(request.paymentMethod());

        if (newPaidAmount.compareTo(billing.getTotalAmount()) == 0) {
            billing.setPaymentStatus(PaymentStatus.PAID);
            billing.setPaidAt(LocalDateTime.now());
        } else {
            billing.setPaymentStatus(PaymentStatus.PARTIALLY_PAID);
        }

        return mapToResponse(billingRepository.save(billing));
    }

    private Billing findBill(Long id) {
        return billingRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Bill not found with ID: " + id));
    }

    private BillingResponse mapToResponse(Billing billing) {

        Appointment appointment = billing.getAppointment();

        BigDecimal remainingAmount = billing.getTotalAmount()
                .subtract(billing.getPaidAmount());

        return new BillingResponse(
                billing.getId(),
                appointment.getId(),
                appointment.getPatient().getId(),
                appointment.getPatient().getFirstName() + " "
                        + appointment.getPatient().getLastName(),
                appointment.getDoctor().getFullName(),
                billing.getConsultationFee(),
                billing.getMedicineCharges(),
                billing.getOtherCharges(),
                billing.getTotalAmount(),
                billing.getPaidAmount(),
                remainingAmount,
                billing.getPaymentStatus(),
                billing.getPaymentMethod(),
                billing.getGeneratedAt(),
                billing.getPaidAt()
        );
    }

}
