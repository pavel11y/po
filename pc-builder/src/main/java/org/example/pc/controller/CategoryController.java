package org.example.pc.controller;

import org.example.pc.model.CategoryModel;
import org.example.pc.service.CategoryService;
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
public class CategoryController {

    @Autowired
    private CategoryService categoryService;

    @GetMapping("/categories")
    public String allCategories(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            Model model) {

        var categoryPage = categoryService.findAll(PageRequest.of(page, size));

        model.addAttribute("categories", categoryPage.getContent());
        model.addAttribute("currentPage", page);
        model.addAttribute("pageSize", size);
        model.addAttribute("totalPages", categoryPage.getTotalPages());
        model.addAttribute("searchName", "");
        model.addAttribute("category", new CategoryModel());
        return "category";
    }

    @GetMapping("/categories/search")
    public String searchCategories(
            @RequestParam(required = false) String name,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            Model model) {

        var categoryPage = categoryService.searchByName(name, PageRequest.of(page, size));

        model.addAttribute("categories", categoryPage.getContent());
        model.addAttribute("currentPage", page);
        model.addAttribute("pageSize", size);
        model.addAttribute("totalPages", categoryPage.getTotalPages());
        model.addAttribute("searchName", name != null ? name : "");
        model.addAttribute("category", new CategoryModel());
        return "category";
    }

    @PostMapping("/categories/add")
    public String addCategory(@Valid @ModelAttribute("category") CategoryModel category,
                              BindingResult result,
                              RedirectAttributes redirectAttributes,
                              Model model) {

        if (result.hasErrors()) {
            redirectAttributes.addFlashAttribute("errorMessage", "Ошибка валидации");
            return "redirect:/categories";
        }

        if (categoryService.existsByName(category.getName())) {
            redirectAttributes.addFlashAttribute("errorMessage", "Категория с таким названием уже существует!");
            return "redirect:/categories";
        }

        categoryService.save(category);
        redirectAttributes.addFlashAttribute("successMessage", "Категория успешно добавлена!");
        return "redirect:/categories";
    }

    @PostMapping("/categories/update")
    public String updateCategory(@RequestParam Long id,
                                 @RequestParam String name,
                                 @RequestParam String description,
                                 RedirectAttributes redirectAttributes) {

        if (name == null || name.trim().isEmpty()) {
            redirectAttributes.addFlashAttribute("errorMessage", "Название не может быть пустым");
            return "redirect:/categories";
        }

        CategoryModel existingCategory = categoryService.findById(id);
        if (existingCategory == null) {
            redirectAttributes.addFlashAttribute("errorMessage", "Категория не найдена!");
            return "redirect:/categories";
        }

        if (!existingCategory.getName().equals(name) && categoryService.existsByName(name)) {
            redirectAttributes.addFlashAttribute("errorMessage", "Категория с таким названием уже существует!");
            return "redirect:/categories";
        }

        CategoryModel category = new CategoryModel(id, name, description);
        categoryService.save(category);
        redirectAttributes.addFlashAttribute("successMessage", "Категория успешно обновлена!");
        return "redirect:/categories";
    }

    @PostMapping("/categories/delete")
    public String deleteCategory(@RequestParam Long id, RedirectAttributes redirectAttributes) {

        CategoryModel category = categoryService.findById(id);
        if (category == null) {
            redirectAttributes.addFlashAttribute("errorMessage", "Категория не найдена!");
            return "redirect:/categories";
        }

        if (categoryService.hasProductsAssigned(id)) {
            redirectAttributes.addFlashAttribute("errorMessage", "Нельзя удалить категорию, в которой есть товары!");
            return "redirect:/categories";
        }

        categoryService.deleteById(id);
        redirectAttributes.addFlashAttribute("successMessage", "Категория успешно удалена!");
        return "redirect:/categories";
    }
}