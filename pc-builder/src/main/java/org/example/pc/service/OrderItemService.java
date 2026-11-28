package org.example.pc.service;

import org.example.pc.model.OrderItemModel;
import org.example.pc.model.ProductModel;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface OrderItemService {
    Page<OrderItemModel> findAll(Pageable pageable);
    OrderItemModel findById(Long id);
    OrderItemModel save(OrderItemModel orderItem);
    void deleteById(Long id);
    Page<OrderItemModel> findByOrderId(Long orderId, Pageable pageable);
    Page<OrderItemModel> findByProduct(ProductModel product, Pageable pageable);
    Page<OrderItemModel> findByStatus(String status, Pageable pageable);
    long getTotalCount();
}