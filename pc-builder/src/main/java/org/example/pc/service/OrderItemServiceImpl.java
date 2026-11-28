package org.example.pc.service;

import org.example.pc.model.OrderItemModel;
import org.example.pc.model.ProductModel;
import org.example.pc.repository.OrderItemRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class OrderItemServiceImpl implements OrderItemService {

    @Autowired
    private OrderItemRepository orderItemRepository;

    @Override
    public Page<OrderItemModel> findAll(Pageable pageable) {
        return orderItemRepository.findAll(pageable);
    }

    @Override
    public OrderItemModel findById(Long id) {
        return orderItemRepository.findById(id).orElse(null);
    }

    @Override
    public OrderItemModel save(OrderItemModel orderItem) {
        return orderItemRepository.save(orderItem);
    }

    @Override
    public void deleteById(Long id) {
        orderItemRepository.deleteById(id);
    }

    @Override
    public Page<OrderItemModel> findByOrderId(Long orderId, Pageable pageable) {
        return orderItemRepository.findByOrderId(orderId, pageable);
    }

    @Override
    public Page<OrderItemModel> findByProduct(ProductModel product, Pageable pageable) {
        return orderItemRepository.findByProduct(product, pageable);
    }

    @Override
    public Page<OrderItemModel> findByStatus(String status, Pageable pageable) {
        if (status == null || status.isEmpty()) {
            return orderItemRepository.findAll(pageable);
        }
        return orderItemRepository.findByStatusContainingIgnoreCase(status, pageable);
    }

    @Override
    public long getTotalCount() {
        return orderItemRepository.count();
    }
}