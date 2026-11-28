package org.example.pc.service;

import org.example.pc.model.DiscountModel;
import org.example.pc.model.ProductModel;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface DiscountService {
    Page<DiscountModel> findAll(Pageable pageable);
    DiscountModel findById(Long id);
    DiscountModel save(DiscountModel discount);
    void deleteById(Long id);
    Page<DiscountModel> searchByName(String name, Pageable pageable);
    Page<DiscountModel> findByProduct(ProductModel product, Pageable pageable);
    long getTotalCount();
}