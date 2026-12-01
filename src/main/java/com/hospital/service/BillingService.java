package com.hospital.service;

import com.hospital.dto.BillingRequest;
import com.hospital.dto.BillingResponse;
import com.hospital.dto.PaymentRequest;

import java.util.List;

public interface BillingService {

    BillingResponse generateBill(BillingRequest request);

    List<BillingResponse> getAllBills();

    BillingResponse getBillById(Long id);

    BillingResponse getBillByAppointmentId(Long appointmentId);

    List<BillingResponse> getBillsByPatient(Long patientId);

    BillingResponse makePayment(Long billId, PaymentRequest request);

}
