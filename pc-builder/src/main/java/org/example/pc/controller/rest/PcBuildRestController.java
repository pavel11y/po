package org.example.pc.controller.rest;

import org.example.pc.dto.CompatibilityResult;
import org.example.pc.model.ComponentType;
import org.example.pc.model.PcBuild;
import org.example.pc.model.PcBuildItem;
import org.example.pc.model.UserModel;
import org.example.pc.service.*;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/build")
@Tag(name = "Сборка ПК")
@SecurityRequirement(name = "bearerAuth")
public class PcBuildRestController {

    @Autowired private PcBuildService buildService;
    @Autowired private CompatibilityService compatibilityService;
    @Autowired private UserService userService;

    @PostMapping("/new")
    @PreAuthorize("hasAnyAuthority('USER','MANAGER','ADMIN')")
    public PcBuild create(Authentication auth) {
        UserModel user = userService.findByUsername(auth.getName()).orElseThrow();
        return buildService.createForUser(user);
    }

    @GetMapping("/{id}")
    public PcBuild get(@PathVariable Long id) { return buildService.findById(id); }

    @PostMapping("/{id}/add")
    @PreAuthorize("hasAnyAuthority('USER','MANAGER','ADMIN')")
    public PcBuild add(@PathVariable Long id,
                       @RequestParam Long productId,
                       @RequestParam ComponentType type) {
        buildService.addComponent(id, productId, type);
        return buildService.findById(id);
    }

    @PostMapping("/{id}/check")
    public CompatibilityResult check(@PathVariable Long id) {
        PcBuild build = buildService.findById(id);
        return compatibilityService.check(
                build.getItems().stream().map(PcBuildItem::getProduct).toList());
    }

    @PostMapping("/{id}/checkout")
    @PreAuthorize("hasAnyAuthority('USER','MANAGER','ADMIN')")
    public PcBuild checkout(@PathVariable Long id) {
        return buildService.checkout(id);
    }
}