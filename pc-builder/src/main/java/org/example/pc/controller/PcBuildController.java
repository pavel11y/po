package org.example.pc.controller;

import org.example.pc.dto.CompatibilityResult;
import org.example.pc.model.ComponentType;
import org.example.pc.model.PcBuild;
import org.example.pc.model.PcBuildItem;
import org.example.pc.model.ProductModel;
import org.example.pc.model.UserModel;
import org.example.pc.service.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@Controller
@RequestMapping("/build")
@PreAuthorize("hasAnyAuthority('USER','MANAGER','ADMIN')")
public class PcBuildController {

    @Autowired private PcBuildService buildService;
    @Autowired private ProductService productService;
    @Autowired private CompatibilityService compatibilityService;
    @Autowired private UserService userService;

    @GetMapping("/new")
    public String startBuild(Authentication auth) {
        UserModel user = userService.findByUsername(auth.getName()).orElseThrow();
        PcBuild build = buildService.createForUser(user);
        return "redirect:/build/" + build.getId();
    }

    @GetMapping("/{id}")
    public String view(@PathVariable Long id, Model model) {
        PcBuild build = buildService.findById(id);
        List<ProductModel> products = build.getItems().stream()
                .map(PcBuildItem::getProduct).toList();
        CompatibilityResult result = compatibilityService.check(products);

        model.addAttribute("build", build);
        model.addAttribute("components", productService.findAllGroupedByType());
        model.addAttribute("types", ComponentType.values());
        model.addAttribute("compatibility", result);
        return "build/view";
    }

    @PostMapping("/{id}/add")
    public String addComponent(@PathVariable Long id,
                               @RequestParam Long productId,
                               @RequestParam ComponentType type,
                               RedirectAttributes ra) {
        buildService.addComponent(id, productId, type);
        ra.addFlashAttribute("successMessage", "Компонент добавлен");
        return "redirect:/build/" + id;
    }

    @PostMapping("/{id}/remove")
    public String removeComponent(@PathVariable Long id,
                                  @RequestParam ComponentType type) {
        buildService.removeComponent(id, type);
        return "redirect:/build/" + id;
    }

    @PostMapping("/{id}/checkout")
    public String checkout(@PathVariable Long id, RedirectAttributes ra) {
        PcBuild build = buildService.findById(id);
        CompatibilityResult result = compatibilityService.check(
                build.getItems().stream().map(PcBuildItem::getProduct).toList());

        if (!result.isCompatible()) {
            ra.addFlashAttribute("errorMessage", "Сборка несовместима, исправьте ошибки");
            return "redirect:/build/" + id;
        }
        buildService.checkout(id);
        ra.addFlashAttribute("successMessage", "Заказ оформлен!");
        return "redirect:/";
    }
}