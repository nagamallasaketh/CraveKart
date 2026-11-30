package com.cravekart.dto;

import com.cravekart.entity.OrderStatus;
import com.cravekart.entity.PaymentMode;

import java.time.LocalDateTime;
import java.util.List;

public final class OrderDtos {
    private OrderDtos() {
    }

    public record OrderItemDto(
            Long menuItemId,
            String itemName,
            String itemEmoji,
            boolean veg,
            int quantity,
            int priceAtOrder,
            int lineTotal) {
    }

    public record OrderResponse(
            Long id,
            Long storeId,
            String storeName,
            String storeEmoji,
            int totalAmount,
            OrderStatus status,
            String deliveryAddress,
            PaymentMode paymentMode,
            LocalDateTime createdAt,
            List<OrderItemDto> items,
            String customerName) {
    }

    public record StatusUpdateRequest(OrderStatus status) {
    }
}
