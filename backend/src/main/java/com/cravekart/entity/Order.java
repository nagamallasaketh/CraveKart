package com.cravekart.entity;

import jakarta.persistence.*;
import org.hibernate.annotations.CreationTimestamp;
import java.time.LocalDateTime;

@Entity
@Table(name = "orders")
public class Order {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false)
    private Long userId;
    @Column(nullable = false)
    private Long storeId;
    /**
     * Total in INR (whole rupees), computed server-side at checkout.
     */
    @Column(nullable = false)
    private int totalAmount;
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private OrderStatus status;
    @Column(nullable = false, length = 500)
    private String deliveryAddress;
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private PaymentMode paymentMode;
    @CreationTimestamp
    @Column(nullable = false, updatable = false)
    private LocalDateTime createdAt;


    @java.lang.SuppressWarnings("all")
    public static class OrderBuilder {
        @java.lang.SuppressWarnings("all")
        private Long id;
        @java.lang.SuppressWarnings("all")
        private Long userId;
        @java.lang.SuppressWarnings("all")
        private Long storeId;
        @java.lang.SuppressWarnings("all")
        private int totalAmount;
        @java.lang.SuppressWarnings("all")
        private OrderStatus status;
        @java.lang.SuppressWarnings("all")
        private String deliveryAddress;
        @java.lang.SuppressWarnings("all")
        private PaymentMode paymentMode;
        @java.lang.SuppressWarnings("all")
        private LocalDateTime createdAt;

        @java.lang.SuppressWarnings("all")
        OrderBuilder() {
        }

        /**
         * @return {@code this}.
         */
        @java.lang.SuppressWarnings("all")
        public Order.OrderBuilder id(final Long id) {
            this.id = id;
            return this;
        }

        /**
         * @return {@code this}.
         */
        @java.lang.SuppressWarnings("all")
        public Order.OrderBuilder userId(final Long userId) {
            this.userId = userId;
            return this;
        }

        /**
         * @return {@code this}.
         */
        @java.lang.SuppressWarnings("all")
        public Order.OrderBuilder storeId(final Long storeId) {
            this.storeId = storeId;
            return this;
        }

        /**
         * Total in INR (whole rupees), computed server-side at checkout.
         * @return {@code this}.
         */
        @java.lang.SuppressWarnings("all")
        public Order.OrderBuilder totalAmount(final int totalAmount) {
            this.totalAmount = totalAmount;
            return this;
        }

        /**
         * @return {@code this}.
         */
        @java.lang.SuppressWarnings("all")
        public Order.OrderBuilder status(final OrderStatus status) {
            this.status = status;
            return this;
        }

        /**
         * @return {@code this}.
         */
        @java.lang.SuppressWarnings("all")
        public Order.OrderBuilder deliveryAddress(final String deliveryAddress) {
            this.deliveryAddress = deliveryAddress;
            return this;
        }

        /**
         * @return {@code this}.
         */
        @java.lang.SuppressWarnings("all")
        public Order.OrderBuilder paymentMode(final PaymentMode paymentMode) {
            this.paymentMode = paymentMode;
            return this;
        }

        /**
         * @return {@code this}.
         */
        @java.lang.SuppressWarnings("all")
        public Order.OrderBuilder createdAt(final LocalDateTime createdAt) {
            this.createdAt = createdAt;
            return this;
        }

        @java.lang.SuppressWarnings("all")
        public Order build() {
            return new Order(this.id, this.userId, this.storeId, this.totalAmount, this.status, this.deliveryAddress, this.paymentMode, this.createdAt);
        }

        @java.lang.Override
        @java.lang.SuppressWarnings("all")
        public java.lang.String toString() {
            return "Order.OrderBuilder(id=" + this.id + ", userId=" + this.userId + ", storeId=" + this.storeId + ", totalAmount=" + this.totalAmount + ", status=" + this.status + ", deliveryAddress=" + this.deliveryAddress + ", paymentMode=" + this.paymentMode + ", createdAt=" + this.createdAt + ")";
        }
    }

    @java.lang.SuppressWarnings("all")
    public static Order.OrderBuilder builder() {
        return new Order.OrderBuilder();
    }

    @java.lang.SuppressWarnings("all")
    public Long getId() {
        return this.id;
    }

    @java.lang.SuppressWarnings("all")
    public Long getUserId() {
        return this.userId;
    }

    @java.lang.SuppressWarnings("all")
    public Long getStoreId() {
        return this.storeId;
    }

    /**
     * Total in INR (whole rupees), computed server-side at checkout.
     */
    @java.lang.SuppressWarnings("all")
    public int getTotalAmount() {
        return this.totalAmount;
    }

    @java.lang.SuppressWarnings("all")
    public OrderStatus getStatus() {
        return this.status;
    }

    @java.lang.SuppressWarnings("all")
    public String getDeliveryAddress() {
        return this.deliveryAddress;
    }

    @java.lang.SuppressWarnings("all")
    public PaymentMode getPaymentMode() {
        return this.paymentMode;
    }

    @java.lang.SuppressWarnings("all")
    public LocalDateTime getCreatedAt() {
        return this.createdAt;
    }

    @java.lang.SuppressWarnings("all")
    public void setId(final Long id) {
        this.id = id;
    }

    @java.lang.SuppressWarnings("all")
    public void setUserId(final Long userId) {
        this.userId = userId;
    }

    @java.lang.SuppressWarnings("all")
    public void setStoreId(final Long storeId) {
        this.storeId = storeId;
    }

    /**
     * Total in INR (whole rupees), computed server-side at checkout.
     */
    @java.lang.SuppressWarnings("all")
    public void setTotalAmount(final int totalAmount) {
        this.totalAmount = totalAmount;
    }

    @java.lang.SuppressWarnings("all")
    public void setStatus(final OrderStatus status) {
        this.status = status;
    }

    @java.lang.SuppressWarnings("all")
    public void setDeliveryAddress(final String deliveryAddress) {
        this.deliveryAddress = deliveryAddress;
    }

    @java.lang.SuppressWarnings("all")
    public void setPaymentMode(final PaymentMode paymentMode) {
        this.paymentMode = paymentMode;
    }

    @java.lang.SuppressWarnings("all")
    public void setCreatedAt(final LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    @java.lang.SuppressWarnings("all")
    public Order() {
    }

    @java.lang.SuppressWarnings("all")
    public Order(final Long id, final Long userId, final Long storeId, final int totalAmount, final OrderStatus status, final String deliveryAddress, final PaymentMode paymentMode, final LocalDateTime createdAt) {
        this.id = id;
        this.userId = userId;
        this.storeId = storeId;
        this.totalAmount = totalAmount;
        this.status = status;
        this.deliveryAddress = deliveryAddress;
        this.paymentMode = paymentMode;
        this.createdAt = createdAt;
    }
}
