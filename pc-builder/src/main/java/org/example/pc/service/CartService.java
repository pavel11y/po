package org.example.pc.service;

import org.example.pc.model.CartModel;
import org.example.pc.model.UserModel;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface CartService {
    Page<CartModel> findAll(Pageable pageable);
    CartModel findById(Long id);
    CartModel save(CartModel cart);
    void deleteById(Long id);
    void deleteByUser(UserModel user);
    Page<CartModel> findByUser(UserModel user, Pageable pageable);
    List<CartModel> findByUser(UserModel user);
    void clearByUser(UserModel user);
    long getTotalCount();
}