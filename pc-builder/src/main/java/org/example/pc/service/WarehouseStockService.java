package org.example.pc.service;

import org.example.pc.model.WarehouseStockModel;
import org.example.pc.model.WarehouseModel;
import org.example.pc.model.ProductModel;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface WarehouseStockService {
    Page<WarehouseStockModel> findAll(Pageable pageable);
    WarehouseStockModel findById(Long id);
    WarehouseStockModel findByWarehouseAndProduct(WarehouseModel warehouse, ProductModel product);
    WarehouseStockModel save(WarehouseStockModel stock);
    void deleteById(Long id);
    Page<WarehouseStockModel> findByWarehouse(WarehouseModel warehouse, Pageable pageable);
    long getTotalCount();
}