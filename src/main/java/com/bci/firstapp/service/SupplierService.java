package com.bci.firstapp.service;

import com.bci.firstapp.model.Supplier;
import com.bci.firstapp.repository.SupplierRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class SupplierService {

    @Autowired
    private SupplierRepository supplierRepository;

    public List<Supplier> getAllSuppliers() {
        return supplierRepository.findAll();
    }

    public void saveSupplier(Supplier supplier) {
        supplierRepository.save(supplier);
    }

    public Supplier getSupplierById(Long id) {
        Optional<Supplier> optional = supplierRepository.findById(id);
        return optional.orElseThrow(() -> new RuntimeException("Supplier not found for id: " + id));
    }

    public void deleteSupplierById(Long id) {
        supplierRepository.deleteById(id);
    }
}