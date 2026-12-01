package com.hospital.service;

import com.hospital.dto.MedicineRequest;
import com.hospital.dto.MedicineResponse;
import com.hospital.dto.StockUpdateRequest;
import com.hospital.entity.Medicine;
import com.hospital.exception.ResourceNotFoundException;
import com.hospital.repository.MedicineRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDate;
import java.util.List;

@Service
@Transactional
public class MedicineServiceImpl implements MedicineService{

    private final MedicineRepository medicineRepository;

    public MedicineServiceImpl(MedicineRepository medicineRepository) {
        this.medicineRepository = medicineRepository;
    }

    @Override
    public MedicineResponse addMedicine(MedicineRequest request) {

        Medicine medicine = new Medicine();

        medicine.setName(request.name());
        medicine.setManufacturer(request.manufacturer());
        medicine.setCategory(request.category());
        medicine.setPrice(request.price());
        medicine.setQuantity(request.quantity());
        medicine.setMinimumStock(request.minimumStock());
        medicine.setExpiryDate(request.expiryDate());

        return mapToResponse(medicineRepository.save(medicine));
    }

    @Override
    @Transactional(readOnly = true)
    public List<MedicineResponse> getAllMedicines() {

        return medicineRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public MedicineResponse getMedicineById(Long id) {

        return mapToResponse(findMedicine(id));
    }

    @Override
    @Transactional(readOnly = true)
    public List<MedicineResponse> searchMedicine(String name) {

        return medicineRepository.findByNameContainingIgnoreCase(name)
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    @Override
    public MedicineResponse updateMedicine(Long id, MedicineRequest request) {

        Medicine medicine = findMedicine(id);

        medicine.setName(request.name());
        medicine.setManufacturer(request.manufacturer());
        medicine.setCategory(request.category());
        medicine.setPrice(request.price());
        medicine.setQuantity(request.quantity());
        medicine.setMinimumStock(request.minimumStock());
        medicine.setExpiryDate(request.expiryDate());

        return mapToResponse(medicineRepository.save(medicine));
    }

    @Override
    public void deleteMedicine(Long id) {

        Medicine medicine = findMedicine(id);

        medicineRepository.delete(medicine);
    }

    @Override
    public MedicineResponse addStock(Long id, StockUpdateRequest request) {

        Medicine medicine = findMedicine(id);

        medicine.setQuantity(
                Math.addExact(medicine.getQuantity(), request.quantity())
        );

        return mapToResponse(medicineRepository.save(medicine));
    }

    @Override
    public MedicineResponse issueStock(Long id, StockUpdateRequest request) {

        Medicine medicine = findMedicine(id);

        if (medicine.getExpiryDate() != null &&
                !medicine.getExpiryDate().isAfter(LocalDate.now())) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Expired medicine cannot be issued"
            );
        }

        if (medicine.getQuantity() < request.quantity()) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Insufficient medicine stock"
            );
        }

        medicine.setQuantity(
                medicine.getQuantity() - request.quantity()
        );

        return mapToResponse(medicineRepository.save(medicine));
    }

    @Override
    @Transactional(readOnly = true)
    public List<MedicineResponse> getLowStockMedicines() {

        return medicineRepository.findAll()
                .stream()
                .filter(m -> m.getQuantity() <= m.getMinimumStock())
                .map(this::mapToResponse)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public List<MedicineResponse> getExpiredMedicines() {

        return medicineRepository.findByExpiryDateBefore(LocalDate.now())
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    private Medicine findMedicine(Long id) {

        return medicineRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Medicine not found with ID: " + id
                ));
    }

    private MedicineResponse mapToResponse(Medicine medicine) {

        return new MedicineResponse(
                medicine.getId(),
                medicine.getName(),
                medicine.getManufacturer(),
                medicine.getCategory(),
                medicine.getPrice(),
                medicine.getQuantity(),
                medicine.getMinimumStock(),
                medicine.getExpiryDate(),
                medicine.getQuantity() <= medicine.getMinimumStock(),
                medicine.getCreatedAt()
        );
    }

}
