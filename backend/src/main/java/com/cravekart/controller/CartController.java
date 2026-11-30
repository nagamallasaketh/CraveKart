package com.cravekart.controller;

import com.cravekart.dto.CartDtos;
import com.cravekart.entity.User;
import com.cravekart.service.CartService;
import com.cravekart.service.SecurityUtils;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/cart")
public class CartController {
    private final CartService cartService;
    private final SecurityUtils securityUtils;

    private User me() {
        return securityUtils.currentUser();
    }

    @GetMapping
    public ResponseEntity<CartDtos.CartResponse> getCart() {
        return ResponseEntity.ok(cartService.getCart(me()));
    }

    @PostMapping("/items")
    public ResponseEntity<CartDtos.CartResponse> addItem(@Valid @RequestBody CartDtos.AddItemRequest request) {
        return ResponseEntity.ok(cartService.addItem(me(), request));
    }

    @PutMapping("/items/{id}")
    public ResponseEntity<CartDtos.CartResponse> updateQuantity(@PathVariable Long id, @Valid @RequestBody CartDtos.UpdateItemRequest request) {
        return ResponseEntity.ok(cartService.updateQuantity(me(), id, request));
    }

    @DeleteMapping("/items/{id}")
    public ResponseEntity<CartDtos.CartResponse> removeItem(@PathVariable Long id) {
        return ResponseEntity.ok(cartService.removeItem(me(), id));
    }

    @DeleteMapping
    public ResponseEntity<Void> clearCart() {
        cartService.clearCart(me());
        return ResponseEntity.noContent().build();
    }

    @java.lang.SuppressWarnings("all")
    public CartController(final CartService cartService, final SecurityUtils securityUtils) {
        this.cartService = cartService;
        this.securityUtils = securityUtils;
    }
}
