package org.example.pc.service;

import org.example.pc.model.SupplierModel;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface SupplierService {
    Page<SupplierModel> findAll(Pageable pageable);
    SupplierModel findById(Long id);
    SupplierModel save(SupplierModel supplier);
    void deleteById(Long id);
    Page<SupplierModel> searchByName(String name, Pageable pageable);
    Page<SupplierModel> searchByContactPerson(String contactPerson, Pageable pageable);
    long getTotalCount();
}