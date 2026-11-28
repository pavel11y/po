package org.example.pc.controller.rest;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.example.pc.model.CartModel;
import org.example.pc.model.ProductModel;
import org.example.pc.model.UserModel;
import org.example.pc.service.CartService;
import org.example.pc.service.ProductService;
import org.example.pc.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/cart")
@Tag(name = "Корзина", description = "API управления корзиной")
@SecurityRequirement(name = "bearerAuth")
public class CartRestController {

    @Autowired private CartService cartService;
    @Autowired private UserService userService;
    @Autowired private ProductService productService;

    @GetMapping
    @PreAuthorize("hasAnyAuthority('USER','MANAGER','ADMIN')")
    @Operation(summary = "Корзина текущего пользователя")
    public List<CartModel> myCart(Authentication auth) {
        UserModel user = userService.findByUsername(auth.getName()).orElseThrow();
        return cartService.findByUser(user);
    }

    @PostMapping("/add")
    @PreAuthorize("hasAnyAuthority('USER','MANAGER','ADMIN')")
    @Operation(summary = "Добавить товар в корзину")
    public ResponseEntity<CartModel> add(Authentication auth,
                                         @RequestParam Long productId,
                                         @RequestParam(defaultValue = "1") int quantity) {
        UserModel user = userService.findByUsername(auth.getName()).orElseThrow();
        ProductModel product = productService.findById(productId);

        CartModel cart = new CartModel();
        cart.setUser(user);
        cart.setProduct(product);
        cart.setQuantity(quantity);

        return ResponseEntity.status(HttpStatus.CREATED).body(cartService.save(cart));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyAuthority('MANAGER','ADMIN')")
    @Operation(summary = "Удалить позицию из корзины")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        cartService.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("/clear")
    @PreAuthorize("hasAnyAuthority('MANAGER','ADMIN')")
    @Operation(summary = "Очистить корзину")
    public ResponseEntity<Void> clear(Authentication auth) {
        UserModel user = userService.findByUsername(auth.getName()).orElseThrow();
        cartService.clearByUser(user);
        return ResponseEntity.noContent().build();
    }
}