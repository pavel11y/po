package org.example.pc.service;

import org.example.pc.model.RoleEnum;
import org.example.pc.model.UserModel;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.Optional;

public interface UserService {
    Page<UserModel> findAll(Pageable pageable);
    UserModel findById(Long id);
    Optional<UserModel> findByUsername(String username);
    UserModel save(UserModel user);
    void deleteById(Long id);
    Page<UserModel> searchByLastName(String lastName, Pageable pageable);
    Page<UserModel> searchByEmail(String email, Pageable pageable);
    Page<UserModel> findByRole(RoleEnum role, Pageable pageable);
    long getTotalCount();
    boolean existsByEmail(String email);
    boolean existsByUsername(String username);
}