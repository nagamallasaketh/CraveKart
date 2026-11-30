package com.cravekart.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

import java.util.List;

public final class CartDtos {
    private CartDtos() {
    }

    public record AddItemRequest(
            @NotNull(message = "menuItemId is required") Long menuItemId,
            @Min(value = 1, message = "Quantity must be at least 1") int quantity) {
    }

    public record UpdateItemRequest(
            @Min(value = 1, message = "Quantity must be at least 1") int quantity) {
    }

    public record CartItemDto(
            Long id,
            Long menuItemId,
            String itemName,
            String itemEmoji,
            boolean veg,
            int unitPrice,
            int quantity,
            int lineTotal,
            Long storeId,
            String storeName) {
    }

    public record CartResponse(
            List<CartItemDto> items,
            int itemCount,
            int subtotal,
            int deliveryFee,
            int total) {
    }
}
