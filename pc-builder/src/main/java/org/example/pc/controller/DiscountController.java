package org.example.pc.controller;

import org.example.pc.model.DiscountModel;
import org.example.pc.model.ProductModel;
import org.example.pc.service.DiscountService;
import org.example.pc.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import java.time.LocalDate;
import org.springframework.security.access.prepost.PreAuthorize;

@Controller
@PreAuthorize("hasAnyAuthority('ADMIN', 'MANAGER')")
public class DiscountController {

    @Autowired
    private DiscountService discountService;

    @Autowired
    private ProductService productService;

    @GetMapping("/discounts")
    public String allDiscounts(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            Model model) {

        var discountPage = discountService.findAll(PageRequest.of(page, size));

        model.addAttribute("discounts", discountPage.getContent());
        model.addAttribute("currentPage", page);
        model.addAttribute("pageSize", size);
        model.addAttribute("totalPages", discountPage.getTotalPages());
        model.addAttribute("products", productService.findAll(PageRequest.of(0, 100)).getContent());
        model.addAttribute("discount", new DiscountModel());
        return "discount";
    }

    @PostMapping("/discounts/add")
    public String addDiscount(@RequestParam String name,
                              @RequestParam String type,
                              @RequestParam double amount,
                              @RequestParam String startDate,
                              @RequestParam String endDate,
                              @RequestParam Long productId,
                              RedirectAttributes redirectAttributes) {

        ProductModel product = productService.findById(productId);

        DiscountModel discount = new DiscountModel();
        discount.setName(name);
        discount.setType(type);
        discount.setAmount(amount);
        discount.setStartDate(LocalDate.parse(startDate));
        discount.setEndDate(LocalDate.parse(endDate));
        discount.setProduct(product);

        discountService.save(discount);
        redirectAttributes.addFlashAttribute("successMessage", "Скидка успешно добавлена!");
        return "redirect:/discounts";
    }

    @PostMapping("/discounts/update")
    public String updateDiscount(@RequestParam Long id,
                                 @RequestParam String name,
                                 @RequestParam String type,
                                 @RequestParam double amount,
                                 @RequestParam String startDate,
                                 @RequestParam String endDate,
                                 @RequestParam Long productId,
                                 RedirectAttributes redirectAttributes) {

        ProductModel product = productService.findById(productId);

        DiscountModel discount = discountService.findById(id);
        discount.setName(name);
        discount.setType(type);
        discount.setAmount(amount);
        discount.setStartDate(LocalDate.parse(startDate));
        discount.setEndDate(LocalDate.parse(endDate));
        discount.setProduct(product);

        discountService.save(discount);
        redirectAttributes.addFlashAttribute("successMessage", "Скидка успешно обновлена!");
        return "redirect:/discounts";
    }

    @PostMapping("/discounts/delete")
    public String deleteDiscount(@RequestParam Long id, RedirectAttributes redirectAttributes) {
        discountService.deleteById(id);
        redirectAttributes.addFlashAttribute("successMessage", "Скидка успешно удалена!");
        return "redirect:/discounts";
    }
}