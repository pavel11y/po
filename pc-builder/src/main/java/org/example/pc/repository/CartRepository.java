package org.example.pc.repository;

import org.example.pc.model.CartModel;
import org.example.pc.model.UserModel;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CartRepository extends JpaRepository<CartModel, Long> {
    Page<CartModel> findByUser(UserModel user, Pageable pageable);
    List<CartModel> findByUser(UserModel user);
    void deleteByUser(UserModel user);
}