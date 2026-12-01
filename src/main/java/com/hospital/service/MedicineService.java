package com.hospital.service;

import com.hospital.dto.MedicineRequest;
import com.hospital.dto.MedicineResponse;
import com.hospital.dto.StockUpdateRequest;

import java.util.List;

public interface MedicineService {

    MedicineResponse addMedicine(MedicineRequest request);

    List<MedicineResponse> getAllMedicines();

    MedicineResponse getMedicineById(Long id);

    List<MedicineResponse> searchMedicine(String name);

    MedicineResponse updateMedicine(Long id, MedicineRequest request);

    void deleteMedicine(Long id);

    MedicineResponse addStock(Long id, StockUpdateRequest request);

    MedicineResponse issueStock(Long id, StockUpdateRequest request);

    List<MedicineResponse> getLowStockMedicines();

    List<MedicineResponse> getExpiredMedicines();

}
