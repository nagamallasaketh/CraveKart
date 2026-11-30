package com.cravekart.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "cart_items", uniqueConstraints = @UniqueConstraint(columnNames = {"user_id", "menu_item_id"}))
public class CartItem {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(name = "user_id", nullable = false)
    private Long userId;
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "menu_item_id", nullable = false)
    private MenuItem menuItem;
    @Column(nullable = false)
    private int quantity;


    @java.lang.SuppressWarnings("all")
    public static class CartItemBuilder {
        @java.lang.SuppressWarnings("all")
        private Long id;
        @java.lang.SuppressWarnings("all")
        private Long userId;
        @java.lang.SuppressWarnings("all")
        private MenuItem menuItem;
        @java.lang.SuppressWarnings("all")
        private int quantity;

        @java.lang.SuppressWarnings("all")
        CartItemBuilder() {
        }

        /**
         * @return {@code this}.
         */
        @java.lang.SuppressWarnings("all")
        public CartItem.CartItemBuilder id(final Long id) {
            this.id = id;
            return this;
        }

        /**
         * @return {@code this}.
         */
        @java.lang.SuppressWarnings("all")
        public CartItem.CartItemBuilder userId(final Long userId) {
            this.userId = userId;
            return this;
        }

        /**
         * @return {@code this}.
         */
        @java.lang.SuppressWarnings("all")
        public CartItem.CartItemBuilder menuItem(final MenuItem menuItem) {
            this.menuItem = menuItem;
            return this;
        }

        /**
         * @return {@code this}.
         */
        @java.lang.SuppressWarnings("all")
        public CartItem.CartItemBuilder quantity(final int quantity) {
            this.quantity = quantity;
            return this;
        }

        @java.lang.SuppressWarnings("all")
        public CartItem build() {
            return new CartItem(this.id, this.userId, this.menuItem, this.quantity);
        }

        @java.lang.Override
        @java.lang.SuppressWarnings("all")
        public java.lang.String toString() {
            return "CartItem.CartItemBuilder(id=" + this.id + ", userId=" + this.userId + ", menuItem=" + this.menuItem + ", quantity=" + this.quantity + ")";
        }
    }

    @java.lang.SuppressWarnings("all")
    public static CartItem.CartItemBuilder builder() {
        return new CartItem.CartItemBuilder();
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
    public MenuItem getMenuItem() {
        return this.menuItem;
    }

    @java.lang.SuppressWarnings("all")
    public int getQuantity() {
        return this.quantity;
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
    public void setMenuItem(final MenuItem menuItem) {
        this.menuItem = menuItem;
    }

    @java.lang.SuppressWarnings("all")
    public void setQuantity(final int quantity) {
        this.quantity = quantity;
    }

    @java.lang.SuppressWarnings("all")
    public CartItem() {
    }

    @java.lang.SuppressWarnings("all")
    public CartItem(final Long id, final Long userId, final MenuItem menuItem, final int quantity) {
        this.id = id;
        this.userId = userId;
        this.menuItem = menuItem;
        this.quantity = quantity;
    }
}
