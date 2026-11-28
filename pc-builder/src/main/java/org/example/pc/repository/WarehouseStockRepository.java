package org.example.pc.repository;

import org.example.pc.model.WarehouseStockModel;
import org.example.pc.model.WarehouseModel;
import org.example.pc.model.ProductModel;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface WarehouseStockRepository extends JpaRepository<WarehouseStockModel, Long> {
    Page<WarehouseStockModel> findByWarehouse(WarehouseModel warehouse, Pageable pageable);
    WarehouseStockModel findByWarehouseAndProduct(WarehouseModel warehouse, ProductModel product);
}