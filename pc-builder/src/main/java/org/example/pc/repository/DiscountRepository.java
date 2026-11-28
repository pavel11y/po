package org.example.pc.repository;

import org.example.pc.model.DiscountModel;
import org.example.pc.model.ProductModel;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DiscountRepository extends JpaRepository<DiscountModel, Long> {
    Page<DiscountModel> findByNameContainingIgnoreCase(String name, Pageable pageable);
    Page<DiscountModel> findByProduct(ProductModel product, Pageable pageable);
}