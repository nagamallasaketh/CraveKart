package com.cravekart.controller;

import com.cravekart.dto.AdminDtos;
import com.cravekart.dto.OrderDtos;
import com.cravekart.entity.MenuItem;
import com.cravekart.entity.Store;
import com.cravekart.service.OrderService;
import com.cravekart.service.StoreService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

/**
 * Admin-only endpoints (ROLE_ADMIN enforced by SecurityConfig).
 * Store & menu management plus full order oversight with guarded status transitions.
 */
@RestController
@RequestMapping("/api/admin")
public class AdminController {
    private final StoreService storeService;
    private final OrderService orderService;

    // ---- stores ----
    @PostMapping("/stores")
    public ResponseEntity<Store> createStore(@Valid @RequestBody AdminDtos.StoreRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(storeService.createStore(request));
    }

    @PutMapping("/stores/{id}")
    public ResponseEntity<Store> updateStore(@PathVariable Long id, @Valid @RequestBody AdminDtos.StoreRequest request) {
        return ResponseEntity.ok(storeService.updateStore(id, request));
    }

    @DeleteMapping("/stores/{id}")
    public ResponseEntity<Void> deleteStore(@PathVariable Long id) {
        storeService.deleteStore(id);
        return ResponseEntity.noContent().build();
    }

    // ---- menu items ----
    @PostMapping("/stores/{storeId}/menu-items")
    public ResponseEntity<MenuItem> createMenuItem(@PathVariable Long storeId, @Valid @RequestBody AdminDtos.MenuItemRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(storeService.createMenuItem(storeId, request));
    }

    @PutMapping("/stores/{storeId}/menu-items/{itemId}")
    public ResponseEntity<MenuItem> updateMenuItem(@PathVariable Long storeId, @PathVariable Long itemId, @Valid @RequestBody AdminDtos.MenuItemRequest request) {
        return ResponseEntity.ok(storeService.updateMenuItem(storeId, itemId, request));
    }

    @DeleteMapping("/stores/{storeId}/menu-items/{itemId}")
    public ResponseEntity<Void> deleteMenuItem(@PathVariable Long storeId, @PathVariable Long itemId) {
        storeService.deleteMenuItem(storeId, itemId);
        return ResponseEntity.noContent().build();
    }

    // ---- orders ----
    @GetMapping("/orders")
    public ResponseEntity<List<OrderDtos.OrderResponse>> allOrders() {
        return ResponseEntity.ok(orderService.allOrders());
    }

    @PatchMapping("/orders/{id}/status")
    public ResponseEntity<OrderDtos.OrderResponse> updateStatus(@PathVariable Long id, @RequestBody OrderDtos.StatusUpdateRequest request) {
        return ResponseEntity.ok(orderService.updateStatus(id, request));
    }

    @java.lang.SuppressWarnings("all")
    public AdminController(final StoreService storeService, final OrderService orderService) {
        this.storeService = storeService;
        this.orderService = orderService;
    }
}
