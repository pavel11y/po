package org.example.pc.repository;

import org.example.pc.model.CategoryModel;
import org.example.pc.model.ComponentType;
import org.example.pc.model.ProductModel;
import org.example.pc.model.SupplierModel;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ProductRepository extends JpaRepository<ProductModel, Long> {

    Page<ProductModel> findByNameContainingIgnoreCase(String name, Pageable pageable);
    Page<ProductModel> findByCategory(CategoryModel category, Pageable pageable);
    Page<ProductModel> findBySupplier(SupplierModel supplier, Pageable pageable);
    Page<ProductModel> findByPriceBetween(double minPrice, double maxPrice, Pageable pageable);
    List<ProductModel> findByComponentType(ComponentType componentType);
}