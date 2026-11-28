package org.example.pc.controller;

import org.example.pc.model.SupplierModel;
import org.example.pc.service.SupplierService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import org.springframework.security.access.prepost.PreAuthorize;

@Controller
@PreAuthorize("hasAnyAuthority('ADMIN', 'MANAGER', 'STOCK_KEEPER', 'USER')")
public class SupplierController {

    @Autowired
    private SupplierService supplierService;

    @GetMapping("/suppliers")
    public String allSuppliers(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            Model model) {

        var supplierPage = supplierService.findAll(PageRequest.of(page, size));

        model.addAttribute("suppliers", supplierPage.getContent());
        model.addAttribute("currentPage", page);
        model.addAttribute("pageSize", size);
        model.addAttribute("totalPages", supplierPage.getTotalPages());
        model.addAttribute("searchId", "");
        model.addAttribute("searchName", "");
        model.addAttribute("searchContactPerson", "");
        model.addAttribute("supplier", new SupplierModel());
        return "supplier";
    }

    @GetMapping("/suppliers/search")
    public String searchSuppliers(
            @RequestParam(required = false) Long id,
            @RequestParam(required = false) String name,
            @RequestParam(required = false) String contactPerson,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            Model model) {

        var supplierPage = supplierService.findAll(PageRequest.of(page, size));

        if (id != null && id > 0) {
            var supplier = supplierService.findById(id);
            model.addAttribute("suppliers", supplier != null ? java.util.List.of(supplier) : java.util.List.of());
            model.addAttribute("totalPages", 1);
            model.addAttribute("searchId", id);
        } else if (name != null && !name.isEmpty()) {
            supplierPage = supplierService.searchByName(name, PageRequest.of(page, size));
            model.addAttribute("searchName", name);
        } else if (contactPerson != null && !contactPerson.isEmpty()) {
            supplierPage = supplierService.searchByContactPerson(contactPerson, PageRequest.of(page, size));
            model.addAttribute("searchContactPerson", contactPerson);
        }

        model.addAttribute("suppliers", supplierPage.getContent());
        model.addAttribute("currentPage", page);
        model.addAttribute("pageSize", size);
        model.addAttribute("totalPages", supplierPage.getTotalPages());
        model.addAttribute("supplier", new SupplierModel());
        return "supplier";
    }

    @PostMapping("/suppliers/add")
    public String addSupplier(@Valid @ModelAttribute("supplier") SupplierModel supplier,
                              BindingResult result,
                              RedirectAttributes redirectAttributes,
                              Model model) {

        if (result.hasErrors()) {
            var supplierPage = supplierService.findAll(PageRequest.of(0, 10));
            model.addAttribute("suppliers", supplierPage.getContent());
            model.addAttribute("currentPage", 0);
            model.addAttribute("pageSize", 10);
            model.addAttribute("totalPages", supplierPage.getTotalPages());
            model.addAttribute("hasErrors", true);
            return "supplier";
        }

        supplierService.save(supplier);
        redirectAttributes.addFlashAttribute("successMessage", "Поставщик успешно добавлен!");
        return "redirect:/suppliers";
    }

    @PostMapping("/suppliers/update")
    public String updateSupplier(@RequestParam Long id,
                                 @RequestParam String name,
                                 @RequestParam String contactPerson,
                                 @RequestParam String phone,
                                 @RequestParam String email,
                                 @RequestParam String address,
                                 RedirectAttributes redirectAttributes) {

        SupplierModel supplier = new SupplierModel(id, name, contactPerson, phone, email, address);
        supplierService.save(supplier);
        redirectAttributes.addFlashAttribute("successMessage", "Поставщик успешно обновлен!");
        return "redirect:/suppliers";
    }

    @PostMapping("/suppliers/delete")
    public String deleteSupplier(@RequestParam Long id, RedirectAttributes redirectAttributes) {
        supplierService.deleteById(id);
        redirectAttributes.addFlashAttribute("successMessage", "Поставщик успешно удален!");
        return "redirect:/suppliers";
    }
}