package org.example.pc.controller;

import org.example.pc.model.ProductModel;
import org.example.pc.model.CategoryModel;
import org.example.pc.model.SupplierModel;
import org.example.pc.service.ProductService;
import org.example.pc.service.CategoryService;
import org.example.pc.service.SupplierService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@PreAuthorize("hasAnyAuthority('ADMIN', 'MANAGER', 'STOCK_KEEPER', 'USER')")  // просмотр доступен всем
public class ProductController {

    @Autowired
    private ProductService productService;

    @Autowired
    private CategoryService categoryService;

    @Autowired
    private SupplierService supplierService;

    @GetMapping("/products")
    public String allProducts(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            Model model) {

        var productPage = productService.findAll(PageRequest.of(page, size));

        model.addAttribute("products", productPage.getContent());
        model.addAttribute("currentPage", page);
        model.addAttribute("pageSize", size);
        model.addAttribute("totalPages", productPage.getTotalPages());
        model.addAttribute("categories", categoryService.findAll(PageRequest.of(0, 100)).getContent());
        model.addAttribute("suppliers", supplierService.findAll(PageRequest.of(0, 100)).getContent());
        model.addAttribute("product", new ProductModel());
        return "product";
    }

    @PostMapping("/products/add")
    @PreAuthorize("hasAnyAuthority('ADMIN','MANAGER')")
    public String addProduct(@RequestParam String name,
                             @RequestParam String description,
                             @RequestParam double price,
                             @RequestParam String imageUrl,
                             @RequestParam Long categoryId,
                             @RequestParam Long supplierId,
                             RedirectAttributes redirectAttributes) {

        CategoryModel category = categoryService.findById(categoryId);
        SupplierModel supplier = supplierService.findById(supplierId);

        ProductModel product = new ProductModel();
        product.setName(name);
        product.setDescription(description);
        product.setPrice(price);
        product.setImageUrl(imageUrl);
        product.setCategory(category);
        product.setSupplier(supplier);

        productService.save(product);
        redirectAttributes.addFlashAttribute("successMessage", "Товар успешно добавлен!");
        return "redirect:/products";
    }

    @PostMapping("/products/update")
    @PreAuthorize("hasAnyAuthority('ADMIN','MANAGER')")
    public String updateProduct(@RequestParam Long id,
                                @RequestParam String name,
                                @RequestParam String description,
                                @RequestParam double price,
                                @RequestParam String imageUrl,
                                @RequestParam Long categoryId,
                                @RequestParam Long supplierId,
                                RedirectAttributes redirectAttributes) {

        CategoryModel category = categoryService.findById(categoryId);
        SupplierModel supplier = supplierService.findById(supplierId);

        ProductModel product = productService.findById(id);
        product.setName(name);
        product.setDescription(description);
        product.setPrice(price);
        product.setImageUrl(imageUrl);
        product.setCategory(category);
        product.setSupplier(supplier);

        productService.save(product);
        redirectAttributes.addFlashAttribute("successMessage", "Товар успешно обновлен!");
        return "redirect:/products";
    }

    @PostMapping("/products/delete")
    @PreAuthorize("hasAuthority('ADMIN')")
    public String deleteProduct(@RequestParam Long id, RedirectAttributes redirectAttributes) {
        productService.deleteById(id);
        redirectAttributes.addFlashAttribute("successMessage", "Товар успешно удален!");
        return "redirect:/products";
    }
}