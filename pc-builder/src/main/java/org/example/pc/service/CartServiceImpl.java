package org.example.pc.service;

import org.example.pc.model.CartModel;
import org.example.pc.model.UserModel;
import org.example.pc.repository.CartRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

@Service
@Transactional
public class CartServiceImpl implements CartService {

    @Autowired
    private CartRepository cartRepository;

    @Override
    public Page<CartModel> findAll(Pageable pageable) {
        return cartRepository.findAll(pageable);
    }

    @Override
    public CartModel findById(Long id) {
        return cartRepository.findById(id).orElse(null);
    }

    @Override
    public CartModel save(CartModel cart) {
        if (cart.getAddedAt() == null) {
            cart.setAddedAt(LocalDate.now());
        }
        return cartRepository.save(cart);
    }

    @Override
    public void deleteById(Long id) {
        cartRepository.deleteById(id);
    }

    @Override
    public void deleteByUser(UserModel user) {
        cartRepository.deleteByUser(user);
    }

    @Override
    public Page<CartModel> findByUser(UserModel user, Pageable pageable) {
        return cartRepository.findByUser(user, pageable);
    }

    @Override
    public List<CartModel> findByUser(UserModel user) {
        return cartRepository.findByUser(user);
    }

    @Override
    public void clearByUser(UserModel user) {
        cartRepository.deleteByUser(user);
    }

    @Override
    public long getTotalCount() {
        return cartRepository.count();
    }
}