package com.cravekart.dto;

import com.cravekart.entity.PaymentMode;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record CheckoutRequest(
        @NotBlank(message = "Delivery address is required") String deliveryAddress,
        @NotNull(message = "Payment mode is required") PaymentMode paymentMode) {
}
