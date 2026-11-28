package org.example.pc.service;

import org.example.pc.model.WarehouseModel;
import org.example.pc.repository.WarehouseRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class WarehouseServiceImpl implements WarehouseService {

    @Autowired
    private WarehouseRepository warehouseRepository;

    @Override
    public Page<WarehouseModel> findAll(Pageable pageable) {
        return warehouseRepository.findAll(pageable);
    }

    @Override
    public WarehouseModel findById(Long id) {
        return warehouseRepository.findById(id).orElse(null);
    }

    @Override
    public WarehouseModel save(WarehouseModel warehouse) {
        return warehouseRepository.save(warehouse);
    }

    @Override
    public void deleteById(Long id) {
        warehouseRepository.deleteById(id);
    }

    @Override
    public Page<WarehouseModel> searchByName(String name, Pageable pageable) {
        if (name == null || name.trim().isEmpty()) {
            return warehouseRepository.findAll(pageable);
        }
        return warehouseRepository.findByNameContainingIgnoreCase(name, pageable);
    }

    @Override
    public long getTotalCount() {
        return warehouseRepository.count();
    }

    @Override
    public boolean existsByName(String name) {
        return warehouseRepository.existsByNameIgnoreCase(name);
    }
}