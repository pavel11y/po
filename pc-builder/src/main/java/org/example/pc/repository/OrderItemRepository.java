package org.example.pc.repository;

import org.example.pc.model.OrderItemModel;
import org.example.pc.model.ProductModel;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface OrderItemRepository extends JpaRepository<OrderItemModel, Long> {
    Page<OrderItemModel> findByOrderId(Long orderId, Pageable pageable);
    Page<OrderItemModel> findByProduct(ProductModel product, Pageable pageable);
    Page<OrderItemModel> findByStatusContainingIgnoreCase(String status, Pageable pageable);
}