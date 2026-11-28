package org.example.pc.service;

import org.example.pc.model.WarehouseModel;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface WarehouseService {
    Page<WarehouseModel> findAll(Pageable pageable);
    WarehouseModel findById(Long id);
    WarehouseModel save(WarehouseModel warehouse);
    void deleteById(Long id);
    Page<WarehouseModel> searchByName(String name, Pageable pageable);
    long getTotalCount();
    boolean existsByName(String name);
}