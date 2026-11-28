package org.example.pc.service;
import org.example.pc.model.CategoryModel;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface CategoryService {
    Page<CategoryModel> findAll(Pageable pageable);
    CategoryModel findById(Long id);
    CategoryModel save(CategoryModel category);
    void deleteById(Long id);
    Page<CategoryModel> searchByName(String name, Pageable pageable);
    long getTotalCount();
    boolean existsByName(String name);
    boolean hasProductsAssigned(Long categoryId);
}