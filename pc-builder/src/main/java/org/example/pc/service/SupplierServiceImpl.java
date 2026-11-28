package org.example.pc.service;

import org.example.pc.model.SupplierModel;
import org.example.pc.repository.SupplierRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class SupplierServiceImpl implements SupplierService {

    @Autowired
    private SupplierRepository supplierRepository;

    @Override
    public Page<SupplierModel> findAll(Pageable pageable) {
        return supplierRepository.findAll(pageable);
    }

    @Override
    public SupplierModel findById(Long id) {
        return supplierRepository.findById(id).orElse(null);
    }

    @Override
    public SupplierModel save(SupplierModel supplier) {
        return supplierRepository.save(supplier);
    }

    @Override
    public void deleteById(Long id) {
        supplierRepository.deleteById(id);
    }

    @Override
    public Page<SupplierModel> searchByName(String name, Pageable pageable) {
        if (name == null || name.isEmpty()) {
            return supplierRepository.findAll(pageable);
        }
        return supplierRepository.findByNameContainingIgnoreCase(name, pageable);
    }

    @Override
    public Page<SupplierModel> searchByContactPerson(String contactPerson, Pageable pageable) {
        if (contactPerson == null || contactPerson.isEmpty()) {
            return supplierRepository.findAll(pageable);
        }
        return supplierRepository.findByContactPersonContainingIgnoreCase(contactPerson, pageable);
    }

    @Override
    public long getTotalCount() {
        return supplierRepository.count();
    }
}