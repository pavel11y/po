package org.example.pc.service;

import org.example.pc.model.CategoryModel;
import org.example.pc.model.ComponentType;
import org.example.pc.model.ProductModel;
import org.example.pc.model.SupplierModel;
import org.example.pc.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.EnumMap;
import java.util.List;
import java.util.Map;

@Service
@Transactional
public class ProductServiceImpl implements ProductService {

    @Autowired
    private ProductRepository productRepository;

    @Override
    public Page<ProductModel> findAll(Pageable pageable) {
        return productRepository.findAll(pageable);
    }

    @Override
    public ProductModel findById(Long id) {
        return productRepository.findById(id).orElse(null);
    }

    @Override
    public ProductModel save(ProductModel product) {
        return productRepository.save(product);
    }

    @Override
    public void deleteById(Long id) {
        productRepository.deleteById(id);
    }

    @Override
    public Page<ProductModel> searchByName(String name, Pageable pageable) {
        if (name == null || name.isEmpty()) {
            return productRepository.findAll(pageable);
        }
        return productRepository.findByNameContainingIgnoreCase(name, pageable);
    }

    @Override
    public Page<ProductModel> findByCategory(CategoryModel category, Pageable pageable) {
        return productRepository.findByCategory(category, pageable);
    }

    @Override
    public Page<ProductModel> findBySupplier(SupplierModel supplier, Pageable pageable) {
        return productRepository.findBySupplier(supplier, pageable);
    }

    @Override
    public Page<ProductModel> findByPriceRange(double min, double max, Pageable pageable) {
        return productRepository.findByPriceBetween(min, max, pageable);
    }

    @Override
    public long getTotalCount() {
        return productRepository.count();
    }

    @Override
    public Map<ComponentType, List<ProductModel>> findAllGroupedByType() {
        Map<ComponentType, List<ProductModel>> map = new EnumMap<>(ComponentType.class);
        for (ComponentType type : ComponentType.values()) {
            map.put(type, productRepository.findByComponentType(type));
        }
        return map;
    }
}