package com.cravekart.controller;

import com.cravekart.dto.CheckoutRequest;
import com.cravekart.dto.OrderDtos;
import com.cravekart.entity.User;
import com.cravekart.service.OrderService;
import com.cravekart.service.SecurityUtils;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/orders")
public class OrderController {
    private final OrderService orderService;
    private final SecurityUtils securityUtils;

    private User me() {
        return securityUtils.currentUser();
    }

    /**
     * Checkout: converts the cart into an order (mock payment) and clears the cart.
     */
    @PostMapping("/checkout")
    public ResponseEntity<OrderDtos.OrderResponse> checkout(@Valid @RequestBody CheckoutRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(orderService.checkout(me(), request));
    }

    /**
     * The customer's own order history, newest first.
     */
    @GetMapping
    public ResponseEntity<List<OrderDtos.OrderResponse>> myOrders() {
        return ResponseEntity.ok(orderService.myOrders(me()));
    }

    @GetMapping("/{id}")
    public ResponseEntity<OrderDtos.OrderResponse> getOrder(@PathVariable Long id) {
        return ResponseEntity.ok(orderService.getOrder(me(), id));
    }

    /**
     * Customer-initiated cancellation (PLACED / PREPARING only).
     */
    @PostMapping("/{id}/cancel")
    public ResponseEntity<OrderDtos.OrderResponse> cancelOrder(@PathVariable Long id) {
        return ResponseEntity.ok(orderService.cancelOrder(me(), id));
    }

    @java.lang.SuppressWarnings("all")
    public OrderController(final OrderService orderService, final SecurityUtils securityUtils) {
        this.orderService = orderService;
        this.securityUtils = securityUtils;
    }
}
