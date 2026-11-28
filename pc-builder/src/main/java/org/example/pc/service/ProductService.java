package org.example.pc.service;

import org.example.pc.model.CategoryModel;
import org.example.pc.model.ComponentType;
import org.example.pc.model.ProductModel;
import org.example.pc.model.SupplierModel;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.Map;

public interface ProductService {
    Page<ProductModel> findAll(Pageable pageable);
    ProductModel findById(Long id);
    ProductModel save(ProductModel product);
    void deleteById(Long id);
    Page<ProductModel> searchByName(String name, Pageable pageable);
    Page<ProductModel> findByCategory(CategoryModel category, Pageable pageable);
    Page<ProductModel> findBySupplier(SupplierModel supplier, Pageable pageable);
    Page<ProductModel> findByPriceRange(double min, double max, Pageable pageable);
    long getTotalCount();

    Map<ComponentType, List<ProductModel>> findAllGroupedByType();
}