package org.example.pc.controller;

import org.example.pc.model.OrderItemModel;
import org.example.pc.model.ProductModel;
import org.example.pc.service.OrderItemService;
import org.example.pc.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import org.springframework.security.access.prepost.PreAuthorize;

@Controller
@PreAuthorize("hasAnyAuthority('ADMIN', 'MANAGER')")
public class OrderItemController {

    @Autowired
    private OrderItemService orderItemService;

    @Autowired
    private ProductService productService;

    @GetMapping("/order-items")
    public String allOrderItems(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            Model model) {

        var orderItemPage = orderItemService.findAll(PageRequest.of(page, size));

        model.addAttribute("orderItems", orderItemPage.getContent());
        model.addAttribute("currentPage", page);
        model.addAttribute("pageSize", size);
        model.addAttribute("totalPages", orderItemPage.getTotalPages());
        model.addAttribute("products", productService.findAll(PageRequest.of(0, 100)).getContent());
        model.addAttribute("orderItem", new OrderItemModel());
        return "orderItem";
    }

    @PostMapping("/order-items/add")
    public String addOrderItem(@RequestParam Long orderId,
                               @RequestParam Long productId,
                               @RequestParam int quantity,
                               @RequestParam double purchasePrice,
                               @RequestParam double discountPercent,
                               @RequestParam String status,
                               RedirectAttributes redirectAttributes) {

        ProductModel product = productService.findById(productId);

        OrderItemModel orderItem = new OrderItemModel();
        orderItem.setOrderId(orderId);
        orderItem.setProduct(product);
        orderItem.setQuantity(quantity);
        orderItem.setPurchasePrice(purchasePrice);
        orderItem.setDiscountPercent(discountPercent);
        orderItem.setStatus(status);

        orderItemService.save(orderItem);
        redirectAttributes.addFlashAttribute("successMessage", "Заказ успешно добавлен!");
        return "redirect:/order-items";
    }

    @PostMapping("/order-items/update")
    public String updateOrderItem(@RequestParam Long id,
                                  @RequestParam Long orderId,
                                  @RequestParam Long productId,
                                  @RequestParam int quantity,
                                  @RequestParam double purchasePrice,
                                  @RequestParam double discountPercent,
                                  @RequestParam String status,
                                  RedirectAttributes redirectAttributes) {

        ProductModel product = productService.findById(productId);

        OrderItemModel orderItem = orderItemService.findById(id);
        orderItem.setOrderId(orderId);
        orderItem.setProduct(product);
        orderItem.setQuantity(quantity);
        orderItem.setPurchasePrice(purchasePrice);
        orderItem.setDiscountPercent(discountPercent);
        orderItem.setStatus(status);

        orderItemService.save(orderItem);
        redirectAttributes.addFlashAttribute("successMessage", "Заказ успешно обновлен!");
        return "redirect:/order-items";
    }

    @PostMapping("/order-items/delete")
    public String deleteOrderItem(@RequestParam Long id, RedirectAttributes redirectAttributes) {
        orderItemService.deleteById(id);
        redirectAttributes.addFlashAttribute("successMessage", "Заказ успешно удален!");
        return "redirect:/order-items";
    }
}