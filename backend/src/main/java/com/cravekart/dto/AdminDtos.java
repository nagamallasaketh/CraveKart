package com.cravekart.dto;

import com.cravekart.entity.MenuCategory;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public final class AdminDtos {
    private AdminDtos() {
    }

    public record StoreRequest(
            @NotBlank(message = "Store name is required") String name,
            @NotBlank(message = "Cuisine is required") String cuisine,
            String description,
            @Min(value = 0, message = "Rating cannot be negative") double rating,
            @Min(value = 1, message = "Delivery time must be positive") int deliveryTimeMins,
            String imageEmoji) {
    }

    public record MenuItemRequest(
            @NotBlank(message = "Item name is required") String name,
            String description,
            @Min(value = 1, message = "Price must be positive") int price,
            @NotNull(message = "Category is required") MenuCategory category,
            boolean veg,
            boolean available,
            String imageEmoji) {
    }
}
