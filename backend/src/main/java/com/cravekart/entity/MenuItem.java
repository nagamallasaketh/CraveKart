package com.cravekart.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "menu_items")
public class MenuItem {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false)
    private Long storeId;
    @Column(nullable = false)
    private String name;
    @Column(length = 500)
    private String description;
    /**
     * Price in INR (whole rupees).
     */
    @Column(nullable = false)
    private int price;
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private MenuCategory category;
    @Column(nullable = false)
    private boolean veg;
    @Column(nullable = false)
    private boolean available;
    private String imageEmoji;


    @java.lang.SuppressWarnings("all")
    public static class MenuItemBuilder {
        @java.lang.SuppressWarnings("all")
        private Long id;
        @java.lang.SuppressWarnings("all")
        private Long storeId;
        @java.lang.SuppressWarnings("all")
        private String name;
        @java.lang.SuppressWarnings("all")
        private String description;
        @java.lang.SuppressWarnings("all")
        private int price;
        @java.lang.SuppressWarnings("all")
        private MenuCategory category;
        @java.lang.SuppressWarnings("all")
        private boolean veg;
        @java.lang.SuppressWarnings("all")
        private boolean available;
        @java.lang.SuppressWarnings("all")
        private String imageEmoji;

        @java.lang.SuppressWarnings("all")
        MenuItemBuilder() {
        }

        /**
         * @return {@code this}.
         */
        @java.lang.SuppressWarnings("all")
        public MenuItem.MenuItemBuilder id(final Long id) {
            this.id = id;
            return this;
        }

        /**
         * @return {@code this}.
         */
        @java.lang.SuppressWarnings("all")
        public MenuItem.MenuItemBuilder storeId(final Long storeId) {
            this.storeId = storeId;
            return this;
        }

        /**
         * @return {@code this}.
         */
        @java.lang.SuppressWarnings("all")
        public MenuItem.MenuItemBuilder name(final String name) {
            this.name = name;
            return this;
        }

        /**
         * @return {@code this}.
         */
        @java.lang.SuppressWarnings("all")
        public MenuItem.MenuItemBuilder description(final String description) {
            this.description = description;
            return this;
        }

        /**
         * Price in INR (whole rupees).
         * @return {@code this}.
         */
        @java.lang.SuppressWarnings("all")
        public MenuItem.MenuItemBuilder price(final int price) {
            this.price = price;
            return this;
        }

        /**
         * @return {@code this}.
         */
        @java.lang.SuppressWarnings("all")
        public MenuItem.MenuItemBuilder category(final MenuCategory category) {
            this.category = category;
            return this;
        }

        /**
         * @return {@code this}.
         */
        @java.lang.SuppressWarnings("all")
        public MenuItem.MenuItemBuilder veg(final boolean veg) {
            this.veg = veg;
            return this;
        }

        /**
         * @return {@code this}.
         */
        @java.lang.SuppressWarnings("all")
        public MenuItem.MenuItemBuilder available(final boolean available) {
            this.available = available;
            return this;
        }

        /**
         * @return {@code this}.
         */
        @java.lang.SuppressWarnings("all")
        public MenuItem.MenuItemBuilder imageEmoji(final String imageEmoji) {
            this.imageEmoji = imageEmoji;
            return this;
        }

        @java.lang.SuppressWarnings("all")
        public MenuItem build() {
            return new MenuItem(this.id, this.storeId, this.name, this.description, this.price, this.category, this.veg, this.available, this.imageEmoji);
        }

        @java.lang.Override
        @java.lang.SuppressWarnings("all")
        public java.lang.String toString() {
            return "MenuItem.MenuItemBuilder(id=" + this.id + ", storeId=" + this.storeId + ", name=" + this.name + ", description=" + this.description + ", price=" + this.price + ", category=" + this.category + ", veg=" + this.veg + ", available=" + this.available + ", imageEmoji=" + this.imageEmoji + ")";
        }
    }

    @java.lang.SuppressWarnings("all")
    public static MenuItem.MenuItemBuilder builder() {
        return new MenuItem.MenuItemBuilder();
    }

    @java.lang.SuppressWarnings("all")
    public Long getId() {
        return this.id;
    }

    @java.lang.SuppressWarnings("all")
    public Long getStoreId() {
        return this.storeId;
    }

    @java.lang.SuppressWarnings("all")
    public String getName() {
        return this.name;
    }

    @java.lang.SuppressWarnings("all")
    public String getDescription() {
        return this.description;
    }

    /**
     * Price in INR (whole rupees).
     */
    @java.lang.SuppressWarnings("all")
    public int getPrice() {
        return this.price;
    }

    @java.lang.SuppressWarnings("all")
    public MenuCategory getCategory() {
        return this.category;
    }

    @java.lang.SuppressWarnings("all")
    public boolean isVeg() {
        return this.veg;
    }

    @java.lang.SuppressWarnings("all")
    public boolean isAvailable() {
        return this.available;
    }

    @java.lang.SuppressWarnings("all")
    public String getImageEmoji() {
        return this.imageEmoji;
    }

    @java.lang.SuppressWarnings("all")
    public void setId(final Long id) {
        this.id = id;
    }

    @java.lang.SuppressWarnings("all")
    public void setStoreId(final Long storeId) {
        this.storeId = storeId;
    }

    @java.lang.SuppressWarnings("all")
    public void setName(final String name) {
        this.name = name;
    }

    @java.lang.SuppressWarnings("all")
    public void setDescription(final String description) {
        this.description = description;
    }

    /**
     * Price in INR (whole rupees).
     */
    @java.lang.SuppressWarnings("all")
    public void setPrice(final int price) {
        this.price = price;
    }

    @java.lang.SuppressWarnings("all")
    public void setCategory(final MenuCategory category) {
        this.category = category;
    }

    @java.lang.SuppressWarnings("all")
    public void setVeg(final boolean veg) {
        this.veg = veg;
    }

    @java.lang.SuppressWarnings("all")
    public void setAvailable(final boolean available) {
        this.available = available;
    }

    @java.lang.SuppressWarnings("all")
    public void setImageEmoji(final String imageEmoji) {
        this.imageEmoji = imageEmoji;
    }

    @java.lang.SuppressWarnings("all")
    public MenuItem() {
    }

    @java.lang.SuppressWarnings("all")
    public MenuItem(final Long id, final Long storeId, final String name, final String description, final int price, final MenuCategory category, final boolean veg, final boolean available, final String imageEmoji) {
        this.id = id;
        this.storeId = storeId;
        this.name = name;
        this.description = description;
        this.price = price;
        this.category = category;
        this.veg = veg;
        this.available = available;
        this.imageEmoji = imageEmoji;
    }
}
