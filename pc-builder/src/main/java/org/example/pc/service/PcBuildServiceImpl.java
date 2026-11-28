package org.example.pc.service;

import org.example.pc.exception.ResourceNotFoundException;
import org.example.pc.model.*;
import org.example.pc.repository.PcBuildRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
@Transactional
public class PcBuildServiceImpl implements PcBuildService {

    @Autowired private PcBuildRepository buildRepository;
    @Autowired private ProductService productService;

    @Override
    public PcBuild createForUser(UserModel user) {
        PcBuild build = new PcBuild();
        build.setUser(user);
        build.setName("Сборка " + LocalDateTime.now().toLocalDate());
        build.setCreatedAt(LocalDateTime.now());
        build.setStatus(BuildStatus.DRAFT);
        build.setTotalPrice(0);
        return buildRepository.save(build);
    }

    @Override
    public PcBuild findById(Long id) {
        return buildRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Сборка не найдена"));
    }

    @Override
    public void addComponent(Long buildId, Long productId, ComponentType type) {
        PcBuild build = findById(buildId);
        ProductModel product = productService.findById(productId);

        build.getItems().removeIf(i -> i.getComponentType() == type);

        PcBuildItem item = new PcBuildItem();
        item.setBuild(build);
        item.setProduct(product);
        item.setComponentType(type);
        build.getItems().add(item);

        recalc(build);
        buildRepository.save(build);
    }

    @Override
    public void removeComponent(Long buildId, ComponentType type) {
        PcBuild build = findById(buildId);
        build.getItems().removeIf(i -> i.getComponentType() == type);
        recalc(build);
        buildRepository.save(build);
    }

    @Override
    public PcBuild checkout(Long buildId) {
        PcBuild build = findById(buildId);
        build.setStatus(BuildStatus.ORDERED);
        return buildRepository.save(build);
    }

    @Override
    public List<PcBuild> findByUser(UserModel user) {
        return buildRepository.findByUser(user);
    }

    private void recalc(PcBuild build) {
        double total = build.getItems().stream()
                .mapToDouble(i -> i.getProduct().getPrice())
                .sum();
        build.setTotalPrice(total);
    }
}