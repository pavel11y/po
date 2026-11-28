package org.example.pc.service;

import org.example.pc.model.ComponentType;
import org.example.pc.model.PcBuild;
import org.example.pc.model.UserModel;

import java.util.List;

public interface PcBuildService {
    PcBuild createForUser(UserModel user);
    PcBuild findById(Long id);
    void addComponent(Long buildId, Long productId, ComponentType type);
    void removeComponent(Long buildId, ComponentType type);
    PcBuild checkout(Long buildId);
    List<PcBuild> findByUser(UserModel user);
}