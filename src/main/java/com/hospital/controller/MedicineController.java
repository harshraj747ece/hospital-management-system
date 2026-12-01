package com.hospital.controller;

import com.hospital.dto.MedicineRequest;
import com.hospital.dto.MedicineResponse;
import com.hospital.dto.StockUpdateRequest;
import com.hospital.service.MedicineService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/medicines")
public class MedicineController {


    private final MedicineService medicineService;

    public MedicineController(MedicineService medicineService) {
        this.medicineService = medicineService;
    }

    @PostMapping
    public ResponseEntity<MedicineResponse> addMedicine(
            @Valid @RequestBody MedicineRequest request) {

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(medicineService.addMedicine(request));
    }

    @GetMapping
    public ResponseEntity<List<MedicineResponse>> getAllMedicines() {

        return ResponseEntity.ok(medicineService.getAllMedicines());
    }

    @GetMapping("/{id}")
    public ResponseEntity<MedicineResponse> getMedicineById(
            @PathVariable Long id) {

        return ResponseEntity.ok(medicineService.getMedicineById(id));
    }

    @GetMapping("/search")
    public ResponseEntity<List<MedicineResponse>> searchMedicine(
            @RequestParam String name) {

        return ResponseEntity.ok(medicineService.searchMedicine(name));
    }

    @PutMapping("/{id}")
    public ResponseEntity<MedicineResponse> updateMedicine(
            @PathVariable Long id,
            @Valid @RequestBody MedicineRequest request) {

        return ResponseEntity.ok(
                medicineService.updateMedicine(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteMedicine(@PathVariable Long id) {

        medicineService.deleteMedicine(id);

        return ResponseEntity.noContent().build();
    }

    @PatchMapping("/{id}/add-stock")
    public ResponseEntity<MedicineResponse> addStock(
            @PathVariable Long id,
            @Valid @RequestBody StockUpdateRequest request) {

        return ResponseEntity.ok(medicineService.addStock(id, request));
    }

    @PatchMapping("/{id}/issue-stock")
    public ResponseEntity<MedicineResponse> issueStock(
            @PathVariable Long id,
            @Valid @RequestBody StockUpdateRequest request) {

        return ResponseEntity.ok(medicineService.issueStock(id, request));
    }

    @GetMapping("/low-stock")
    public ResponseEntity<List<MedicineResponse>> getLowStockMedicines() {

        return ResponseEntity.ok(medicineService.getLowStockMedicines());
    }

    @GetMapping("/expired")
    public ResponseEntity<List<MedicineResponse>> getExpiredMedicines() {

        return ResponseEntity.ok(medicineService.getExpiredMedicines());
    }

}
