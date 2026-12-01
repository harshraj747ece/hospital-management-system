package com.hospital.controller;

import com.hospital.dto.BillingRequest;
import com.hospital.dto.BillingResponse;
import com.hospital.dto.PaymentRequest;
import com.hospital.service.BillingService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/billings")
public class BillingController {


    private final BillingService billingService;

    public BillingController(BillingService billingService) {
        this.billingService = billingService;
    }

    @PostMapping
    public ResponseEntity<BillingResponse> generateBill(

            @RequestBody BillingRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(billingService.generateBill(request));
    }

    @GetMapping
    public ResponseEntity<List<BillingResponse>> getAllBills() {
        return ResponseEntity.ok(billingService.getAllBills());
    }

    @GetMapping("/{id}")
    public ResponseEntity<BillingResponse> getBillById(@PathVariable Long id) {
        return ResponseEntity.ok(billingService.getBillById(id));
    }

    @GetMapping("/appointment/{appointmentId}")
    public ResponseEntity<BillingResponse> getBillByAppointmentId(
            @PathVariable Long appointmentId) {
        return ResponseEntity.ok(
                billingService.getBillByAppointmentId(appointmentId));
    }

    @GetMapping("/patient/{patientId}")
    public ResponseEntity<List<BillingResponse>> getBillsByPatient(
            @PathVariable Long patientId) {
        return ResponseEntity.ok(billingService.getBillsByPatient(patientId));
    }

    @PostMapping("/{billId}/payments")
    public ResponseEntity<BillingResponse> makePayment(
            @PathVariable Long billId,
            @Valid @RequestBody PaymentRequest request) {
        return ResponseEntity.ok(billingService.makePayment(billId, request));
    }

}
