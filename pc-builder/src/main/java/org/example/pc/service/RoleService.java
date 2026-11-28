package org.example.pc.service;
import org.example.pc.model.RoleEnum;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface RoleService {
    Page<RoleEnum> findAll(Pageable pageable);
    RoleEnum findByName(String name);
    long getTotalCount();
    boolean existsByName(String name);
    boolean hasUsersAssigned(RoleEnum role);
}