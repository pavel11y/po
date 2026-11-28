package org.example.pc.controller;

import org.example.pc.model.WarehouseModel;
import org.example.pc.service.WarehouseService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import java.util.List;
import org.springframework.security.access.prepost.PreAuthorize;

@Controller
@PreAuthorize("hasAnyAuthority('ADMIN', 'MANAGER', 'STOCK_KEEPER', 'USER')")
public class WarehouseController {

    @Autowired
    private WarehouseService warehouseService;

    @GetMapping("/warehouses")
    public String allWarehouses(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            Model model) {

        Page<WarehouseModel> warehousePage = warehouseService.findAll(PageRequest.of(page, size));

        model.addAttribute("warehouses", warehousePage.getContent());
        model.addAttribute("currentPage", page);
        model.addAttribute("pageSize", size);
        model.addAttribute("totalPages", warehousePage.getTotalPages());
        model.addAttribute("searchId", "");
        model.addAttribute("searchName", "");
        model.addAttribute("warehouse", new WarehouseModel());
        model.addAttribute("hasErrors", false);
        return "warehouse";
    }

    @GetMapping("/warehouses/search")
    public String searchWarehouses(
            @RequestParam(required = false) Long id,
            @RequestParam(required = false) String name,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            Model model) {

        if (id != null && id > 0) {
            WarehouseModel warehouse = warehouseService.findById(id);
            List<WarehouseModel> warehouses = warehouse != null ? List.of(warehouse) : List.of();
            model.addAttribute("warehouses", warehouses);
            model.addAttribute("totalPages", 1);
            model.addAttribute("currentPage", 0);
            model.addAttribute("searchId", id);
            model.addAttribute("searchName", "");
        }
        else if (name != null && !name.trim().isEmpty()) {
            Page<WarehouseModel> warehousePage = warehouseService.searchByName(name, PageRequest.of(page, size));
            model.addAttribute("warehouses", warehousePage.getContent());
            model.addAttribute("totalPages", warehousePage.getTotalPages());
            model.addAttribute("currentPage", page);
            model.addAttribute("searchName", name);
            model.addAttribute("searchId", "");
        }
        else {
            Page<WarehouseModel> warehousePage = warehouseService.findAll(PageRequest.of(page, size));
            model.addAttribute("warehouses", warehousePage.getContent());
            model.addAttribute("totalPages", warehousePage.getTotalPages());
            model.addAttribute("currentPage", page);
            model.addAttribute("searchName", "");
            model.addAttribute("searchId", "");
        }

        model.addAttribute("pageSize", size);
        model.addAttribute("warehouse", new WarehouseModel());
        model.addAttribute("hasErrors", false);
        return "warehouse";
    }

    @PostMapping("/warehouses/add")
    public String addWarehouse(@Valid @ModelAttribute("warehouse") WarehouseModel warehouse,
                               BindingResult result,
                               RedirectAttributes redirectAttributes,
                               Model model) {

        if (result.hasErrors()) {
            Page<WarehouseModel> warehousePage = warehouseService.findAll(PageRequest.of(0, 10));
            model.addAttribute("warehouses", warehousePage.getContent());
            model.addAttribute("currentPage", 0);
            model.addAttribute("pageSize", 10);
            model.addAttribute("totalPages", warehousePage.getTotalPages());
            model.addAttribute("hasErrors", true);
            model.addAttribute("searchId", "");
            model.addAttribute("searchName", "");
            return "warehouse";
        }

        if (warehouseService.existsByName(warehouse.getName())) {
            Page<WarehouseModel> warehousePage = warehouseService.findAll(PageRequest.of(0, 10));
            model.addAttribute("warehouses", warehousePage.getContent());
            model.addAttribute("currentPage", 0);
            model.addAttribute("pageSize", 10);
            model.addAttribute("totalPages", warehousePage.getTotalPages());
            model.addAttribute("hasErrors", true);
            model.addAttribute("errorMessage", "Склад с таким названием уже существует!");
            model.addAttribute("warehouse", warehouse);
            return "warehouse";
        }

        warehouseService.save(warehouse);
        redirectAttributes.addFlashAttribute("successMessage", "Склад успешно добавлен!");
        return "redirect:/warehouses";
    }

    @PostMapping("/warehouses/update")
    public String updateWarehouse(@RequestParam Long id,
                                  @RequestParam String name,
                                  @RequestParam String address,
                                  RedirectAttributes redirectAttributes) {

        WarehouseModel existingWarehouse = warehouseService.findById(id);
        if (existingWarehouse == null) {
            redirectAttributes.addFlashAttribute("errorMessage", "Склад не найден!");
            return "redirect:/warehouses";
        }

        if (name == null || name.trim().isEmpty()) {
            redirectAttributes.addFlashAttribute("errorMessage", "Название не может быть пустым!");
            return "redirect:/warehouses";
        }

        if (address == null || address.trim().isEmpty()) {
            redirectAttributes.addFlashAttribute("errorMessage", "Адрес не может быть пустым!");
            return "redirect:/warehouses";
        }

        if (!existingWarehouse.getName().equals(name) && warehouseService.existsByName(name)) {
            redirectAttributes.addFlashAttribute("errorMessage", "Склад с таким названием уже существует!");
            return "redirect:/warehouses";
        }

        WarehouseModel warehouse = new WarehouseModel(id, name, address);
        warehouseService.save(warehouse);
        redirectAttributes.addFlashAttribute("successMessage", "Склад успешно обновлен!");
        return "redirect:/warehouses";
    }

    @PostMapping("/warehouses/delete")
    public String deleteWarehouse(@RequestParam Long id, RedirectAttributes redirectAttributes) {

        WarehouseModel warehouse = warehouseService.findById(id);
        if (warehouse == null) {
            redirectAttributes.addFlashAttribute("errorMessage", "Склад не найден!");
            return "redirect:/warehouses";
        }

        warehouseService.deleteById(id);
        redirectAttributes.addFlashAttribute("successMessage", "Склад успешно удален!");
        return "redirect:/warehouses";
    }
}