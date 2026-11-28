package org.example.pc.service;

import org.example.pc.model.RoleEnum;
import org.example.pc.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Arrays;
import java.util.List;

@Service
@Transactional
public class RoleServiceImpl implements RoleService {

    @Autowired
    private UserRepository userRepository;

    @Override
    public Page<RoleEnum> findAll(Pageable pageable) {
        List<RoleEnum> roles = Arrays.asList(RoleEnum.values());
        int start = (int) pageable.getOffset();
        int end = Math.min((start + pageable.getPageSize()), roles.size());
        return new PageImpl<>(roles.subList(start, end), pageable, roles.size());
    }

    @Override
    public RoleEnum findByName(String name) {
        try {
            return RoleEnum.valueOf(name.toUpperCase());
        } catch (IllegalArgumentException e) {
            return null;
        }
    }

    @Override
    public long getTotalCount() {
        return RoleEnum.values().length;
    }

    @Override
    public boolean existsByName(String name) {
        try {
            RoleEnum.valueOf(name.toUpperCase());
            return true;
        } catch (IllegalArgumentException e) {
            return false;
        }
    }

    @Override
    public boolean hasUsersAssigned(RoleEnum role) {
        return userRepository.countUsersByRole(role) > 0;
    }
}