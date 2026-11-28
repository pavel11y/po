package org.example.pc.controller;

import org.example.pc.model.CartModel;
import org.example.pc.model.UserModel;
import org.example.pc.model.ProductModel;
import org.example.pc.service.CartService;
import org.example.pc.service.ProductService;
import org.example.pc.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.time.LocalDate;

@Controller
@PreAuthorize("hasAnyAuthority('USER','MANAGER','ADMIN')")
public class CartController {

    @Autowired private CartService cartService;
    @Autowired private ProductService productService;
    @Autowired private UserService userService;

    @GetMapping("/cart")
    public String allCartItems(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            Authentication auth,
            Model model) {

        var cartPage = cartService.findAll(PageRequest.of(page, size));

        model.addAttribute("cartItems", cartPage.getContent());
        model.addAttribute("currentPage", page);
        model.addAttribute("pageSize", size);
        model.addAttribute("totalPages", cartPage.getTotalPages());
        model.addAttribute("products", productService.findAll(PageRequest.of(0, 100)).getContent());
        model.addAttribute("users", userService.findAll(PageRequest.of(0, 100)).getContent());
        model.addAttribute("cart", new CartModel());
        model.addAttribute("currentUser", userService.findByUsername(auth.getName()).orElseThrow());
        return "cart";
    }

    @PostMapping("/cart/add")
    @PreAuthorize("hasAnyAuthority('USER','MANAGER','ADMIN')")
    public String addToCart(@RequestParam Long productId,
                            @RequestParam int quantity,
                            Authentication auth,
                            RedirectAttributes redirectAttributes) {

        UserModel user = userService.findByUsername(auth.getName()).orElseThrow();
        ProductModel product = productService.findById(productId);

        CartModel cart = new CartModel();
        cart.setUser(user);
        cart.setProduct(product);
        cart.setQuantity(quantity);
        cart.setAddedAt(LocalDate.now());

        cartService.save(cart);
        redirectAttributes.addFlashAttribute("successMessage", "Товар добавлен в корзину!");
        return "redirect:/cart";
    }

    @PostMapping("/cart/update")
    @PreAuthorize("hasAnyAuthority('MANAGER','ADMIN')")
    public String updateCartItem(@RequestParam Long id,
                                 @RequestParam Long userId,
                                 @RequestParam Long productId,
                                 @RequestParam int quantity,
                                 RedirectAttributes redirectAttributes) {

        UserModel user = userService.findById(userId);
        ProductModel product = productService.findById(productId);

        CartModel cart = cartService.findById(id);
        cart.setUser(user);
        cart.setProduct(product);
        cart.setQuantity(quantity);

        cartService.save(cart);
        redirectAttributes.addFlashAttribute("successMessage", "Корзина обновлена!");
        return "redirect:/cart";
    }

    @PostMapping("/cart/delete")
    @PreAuthorize("hasAnyAuthority('MANAGER','ADMIN')")
    public String deleteCartItem(@RequestParam Long id, RedirectAttributes redirectAttributes) {
        cartService.deleteById(id);
        redirectAttributes.addFlashAttribute("successMessage", "Товар удален из корзины!");
        return "redirect:/cart";
    }
}