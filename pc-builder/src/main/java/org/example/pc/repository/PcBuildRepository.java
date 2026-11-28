package org.example.pc.repository;

import org.example.pc.model.PcBuild;
import org.example.pc.model.UserModel;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PcBuildRepository extends JpaRepository<PcBuild, Long> {
    List<PcBuild> findByUser(UserModel user);
}