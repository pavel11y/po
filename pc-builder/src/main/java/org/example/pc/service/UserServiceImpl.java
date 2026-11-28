package org.example.pc.service;

import org.example.pc.model.RoleEnum;
import org.example.pc.model.UserModel;
import org.example.pc.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Service
@Transactional
public class UserServiceImpl implements UserService {

    @Autowired
    private UserRepository userRepository;

    @Override
    public Page<UserModel> findAll(Pageable pageable) {
        return userRepository.findAll(pageable);
    }

    @Override
    public UserModel findById(Long id) {
        return userRepository.findById(id).orElse(null);
    }

    @Override
    public Optional<UserModel> findByUsername(String username) {
        return userRepository.findByUsername(username);
    }

    @Override
    public UserModel save(UserModel user) {
        return userRepository.save(user);
    }

    @Override
    public void deleteById(Long id) {
        userRepository.deleteById(id);
    }

    @Override
    public Page<UserModel> searchByLastName(String lastName, Pageable pageable) {
        if (lastName == null || lastName.isEmpty()) {
            return userRepository.findAll(pageable);
        }
        return userRepository.findByLastNameContainingIgnoreCase(lastName, pageable);
    }

    @Override
    public Page<UserModel> searchByEmail(String email, Pageable pageable) {
        if (email == null || email.isEmpty()) {
            return userRepository.findAll(pageable);
        }
        return userRepository.findByEmailContainingIgnoreCase(email, pageable);
    }

    @Override
    public Page<UserModel> findByRole(RoleEnum role, Pageable pageable) {
        return userRepository.findByRole(role, pageable);
    }

    @Override
    public long getTotalCount() {
        return userRepository.count();
    }

    @Override
    public boolean existsByEmail(String email) {
        return userRepository.existsByEmail(email);
    }

    @Override
    public boolean existsByUsername(String username) {
        return userRepository.existsByUsername(username);
    }
}