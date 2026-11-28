package org.example.pc.service;

import org.example.pc.model.CategoryModel;
import org.example.pc.repository.CategoryRepository;
import org.example.pc.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class CategoryServiceImpl implements CategoryService {

    @Autowired
    private CategoryRepository categoryRepository;

    @Autowired
    private ProductRepository productRepository;

    @Override
    public Page<CategoryModel> findAll(Pageable pageable) {
        return categoryRepository.findAll(pageable);
    }

    @Override
    public CategoryModel findById(Long id) {
        return categoryRepository.findById(id).orElse(null);
    }

    @Override
    public CategoryModel save(CategoryModel category) {
        return categoryRepository.save(category);
    }

    @Override
    public void deleteById(Long id) {
        categoryRepository.deleteById(id);
    }

    @Override
    public Page<CategoryModel> searchByName(String name, Pageable pageable) {
        if (name == null || name.isEmpty()) {
            return categoryRepository.findAll(pageable);
        }
        return categoryRepository.findByNameContainingIgnoreCase(name, pageable);
    }

    @Override
    public long getTotalCount() {
        return categoryRepository.count();
    }

    @Override
    public boolean existsByName(String name) {
        return categoryRepository.existsByName(name);
    }

    @Override
    public boolean hasProductsAssigned(Long categoryId) {
        CategoryModel category = categoryRepository.findById(categoryId).orElse(null);
        if (category == null) return false;
        return productRepository.findByCategory(category, Pageable.unpaged()).hasContent();
    }
}