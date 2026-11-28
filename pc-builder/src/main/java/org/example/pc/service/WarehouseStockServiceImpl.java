package org.example.pc.service;

import org.example.pc.model.WarehouseStockModel;
import org.example.pc.model.WarehouseModel;
import org.example.pc.model.ProductModel;
import org.example.pc.repository.WarehouseStockRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class WarehouseStockServiceImpl implements WarehouseStockService {

    @Autowired
    private WarehouseStockRepository warehouseStockRepository;

    @Override
    public Page<WarehouseStockModel> findAll(Pageable pageable) {
        return warehouseStockRepository.findAll(pageable);
    }

    @Override
    public WarehouseStockModel findById(Long id) {
        return warehouseStockRepository.findById(id).orElse(null);
    }

    @Override
    public WarehouseStockModel findByWarehouseAndProduct(WarehouseModel warehouse, ProductModel product) {
        return warehouseStockRepository.findByWarehouseAndProduct(warehouse, product);
    }

    @Override
    public WarehouseStockModel save(WarehouseStockModel stock) {
        return warehouseStockRepository.save(stock);
    }

    @Override
    public void deleteById(Long id) {
        warehouseStockRepository.deleteById(id);
    }

    @Override
    public Page<WarehouseStockModel> findByWarehouse(WarehouseModel warehouse, Pageable pageable) {
        return warehouseStockRepository.findByWarehouse(warehouse, pageable);
    }

    @Override
    public long getTotalCount() {
        return warehouseStockRepository.count();
    }
}