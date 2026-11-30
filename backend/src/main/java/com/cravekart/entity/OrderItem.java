package com.cravekart.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "order_items")
public class OrderItem {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false)
    private Long orderId;
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "menu_item_id", nullable = false)
    private MenuItem menuItem;
    @Column(nullable = false)
    private int quantity;
    /**
     * Snapshot of the unit price (INR) at checkout time.
     */
    @Column(nullable = false)
    private int priceAtOrder;


    @java.lang.SuppressWarnings("all")
    public static class OrderItemBuilder {
        @java.lang.SuppressWarnings("all")
        private Long id;
        @java.lang.SuppressWarnings("all")
        private Long orderId;
        @java.lang.SuppressWarnings("all")
        private MenuItem menuItem;
        @java.lang.SuppressWarnings("all")
        private int quantity;
        @java.lang.SuppressWarnings("all")
        private int priceAtOrder;

        @java.lang.SuppressWarnings("all")
        OrderItemBuilder() {
        }

        /**
         * @return {@code this}.
         */
        @java.lang.SuppressWarnings("all")
        public OrderItem.OrderItemBuilder id(final Long id) {
            this.id = id;
            return this;
        }

        /**
         * @return {@code this}.
         */
        @java.lang.SuppressWarnings("all")
        public OrderItem.OrderItemBuilder orderId(final Long orderId) {
            this.orderId = orderId;
            return this;
        }

        /**
         * @return {@code this}.
         */
        @java.lang.SuppressWarnings("all")
        public OrderItem.OrderItemBuilder menuItem(final MenuItem menuItem) {
            this.menuItem = menuItem;
            return this;
        }

        /**
         * @return {@code this}.
         */
        @java.lang.SuppressWarnings("all")
        public OrderItem.OrderItemBuilder quantity(final int quantity) {
            this.quantity = quantity;
            return this;
        }

        /**
         * Snapshot of the unit price (INR) at checkout time.
         * @return {@code this}.
         */
        @java.lang.SuppressWarnings("all")
        public OrderItem.OrderItemBuilder priceAtOrder(final int priceAtOrder) {
            this.priceAtOrder = priceAtOrder;
            return this;
        }

        @java.lang.SuppressWarnings("all")
        public OrderItem build() {
            return new OrderItem(this.id, this.orderId, this.menuItem, this.quantity, this.priceAtOrder);
        }

        @java.lang.Override
        @java.lang.SuppressWarnings("all")
        public java.lang.String toString() {
            return "OrderItem.OrderItemBuilder(id=" + this.id + ", orderId=" + this.orderId + ", menuItem=" + this.menuItem + ", quantity=" + this.quantity + ", priceAtOrder=" + this.priceAtOrder + ")";
        }
    }

    @java.lang.SuppressWarnings("all")
    public static OrderItem.OrderItemBuilder builder() {
        return new OrderItem.OrderItemBuilder();
    }

    @java.lang.SuppressWarnings("all")
    public Long getId() {
        return this.id;
    }

    @java.lang.SuppressWarnings("all")
    public Long getOrderId() {
        return this.orderId;
    }

    @java.lang.SuppressWarnings("all")
    public MenuItem getMenuItem() {
        return this.menuItem;
    }

    @java.lang.SuppressWarnings("all")
    public int getQuantity() {
        return this.quantity;
    }

    /**
     * Snapshot of the unit price (INR) at checkout time.
     */
    @java.lang.SuppressWarnings("all")
    public int getPriceAtOrder() {
        return this.priceAtOrder;
    }

    @java.lang.SuppressWarnings("all")
    public void setId(final Long id) {
        this.id = id;
    }

    @java.lang.SuppressWarnings("all")
    public void setOrderId(final Long orderId) {
        this.orderId = orderId;
    }

    @java.lang.SuppressWarnings("all")
    public void setMenuItem(final MenuItem menuItem) {
        this.menuItem = menuItem;
    }

    @java.lang.SuppressWarnings("all")
    public void setQuantity(final int quantity) {
        this.quantity = quantity;
    }

    /**
     * Snapshot of the unit price (INR) at checkout time.
     */
    @java.lang.SuppressWarnings("all")
    public void setPriceAtOrder(final int priceAtOrder) {
        this.priceAtOrder = priceAtOrder;
    }

    @java.lang.SuppressWarnings("all")
    public OrderItem() {
    }

    @java.lang.SuppressWarnings("all")
    public OrderItem(final Long id, final Long orderId, final MenuItem menuItem, final int quantity, final int priceAtOrder) {
        this.id = id;
        this.orderId = orderId;
        this.menuItem = menuItem;
        this.quantity = quantity;
        this.priceAtOrder = priceAtOrder;
    }
}
