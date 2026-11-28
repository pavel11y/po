package org.example.pc.repository;
import org.example.pc.model.PcBuildItem;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PcBuildItemRepository extends JpaRepository<PcBuildItem, Long> {
}