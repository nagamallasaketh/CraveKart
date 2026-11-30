package com.cravekart.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "stores")
public class Store {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false)
    private String name;
    /**
     * Cuisine / category, e.g. "Biryani", "Pizza", "Desserts", "South Indian"
     */
    @Column(nullable = false)
    private String cuisine;
    @Column(length = 1000)
    private String description;
    private double rating;
    private int deliveryTimeMins;
    /**
     * Emoji used as the store's visual mark on the storefront.
     */
    private String imageEmoji;


    @java.lang.SuppressWarnings("all")
    public static class StoreBuilder {
        @java.lang.SuppressWarnings("all")
        private Long id;
        @java.lang.SuppressWarnings("all")
        private String name;
        @java.lang.SuppressWarnings("all")
        private String cuisine;
        @java.lang.SuppressWarnings("all")
        private String description;
        @java.lang.SuppressWarnings("all")
        private double rating;
        @java.lang.SuppressWarnings("all")
        private int deliveryTimeMins;
        @java.lang.SuppressWarnings("all")
        private String imageEmoji;

        @java.lang.SuppressWarnings("all")
        StoreBuilder() {
        }

        /**
         * @return {@code this}.
         */
        @java.lang.SuppressWarnings("all")
        public Store.StoreBuilder id(final Long id) {
            this.id = id;
            return this;
        }

        /**
         * @return {@code this}.
         */
        @java.lang.SuppressWarnings("all")
        public Store.StoreBuilder name(final String name) {
            this.name = name;
            return this;
        }

        /**
         * Cuisine / category, e.g. "Biryani", "Pizza", "Desserts", "South Indian"
         * @return {@code this}.
         */
        @java.lang.SuppressWarnings("all")
        public Store.StoreBuilder cuisine(final String cuisine) {
            this.cuisine = cuisine;
            return this;
        }

        /**
         * @return {@code this}.
         */
        @java.lang.SuppressWarnings("all")
        public Store.StoreBuilder description(final String description) {
            this.description = description;
            return this;
        }

        /**
         * @return {@code this}.
         */
        @java.lang.SuppressWarnings("all")
        public Store.StoreBuilder rating(final double rating) {
            this.rating = rating;
            return this;
        }

        /**
         * @return {@code this}.
         */
        @java.lang.SuppressWarnings("all")
        public Store.StoreBuilder deliveryTimeMins(final int deliveryTimeMins) {
            this.deliveryTimeMins = deliveryTimeMins;
            return this;
        }

        /**
         * Emoji used as the store's visual mark on the storefront.
         * @return {@code this}.
         */
        @java.lang.SuppressWarnings("all")
        public Store.StoreBuilder imageEmoji(final String imageEmoji) {
            this.imageEmoji = imageEmoji;
            return this;
        }

        @java.lang.SuppressWarnings("all")
        public Store build() {
            return new Store(this.id, this.name, this.cuisine, this.description, this.rating, this.deliveryTimeMins, this.imageEmoji);
        }

        @java.lang.Override
        @java.lang.SuppressWarnings("all")
        public java.lang.String toString() {
            return "Store.StoreBuilder(id=" + this.id + ", name=" + this.name + ", cuisine=" + this.cuisine + ", description=" + this.description + ", rating=" + this.rating + ", deliveryTimeMins=" + this.deliveryTimeMins + ", imageEmoji=" + this.imageEmoji + ")";
        }
    }

    @java.lang.SuppressWarnings("all")
    public static Store.StoreBuilder builder() {
        return new Store.StoreBuilder();
    }

    @java.lang.SuppressWarnings("all")
    public Long getId() {
        return this.id;
    }

    @java.lang.SuppressWarnings("all")
    public String getName() {
        return this.name;
    }

    /**
     * Cuisine / category, e.g. "Biryani", "Pizza", "Desserts", "South Indian"
     */
    @java.lang.SuppressWarnings("all")
    public String getCuisine() {
        return this.cuisine;
    }

    @java.lang.SuppressWarnings("all")
    public String getDescription() {
        return this.description;
    }

    @java.lang.SuppressWarnings("all")
    public double getRating() {
        return this.rating;
    }

    @java.lang.SuppressWarnings("all")
    public int getDeliveryTimeMins() {
        return this.deliveryTimeMins;
    }

    /**
     * Emoji used as the store's visual mark on the storefront.
     */
    @java.lang.SuppressWarnings("all")
    public String getImageEmoji() {
        return this.imageEmoji;
    }

    @java.lang.SuppressWarnings("all")
    public void setId(final Long id) {
        this.id = id;
    }

    @java.lang.SuppressWarnings("all")
    public void setName(final String name) {
        this.name = name;
    }

    /**
     * Cuisine / category, e.g. "Biryani", "Pizza", "Desserts", "South Indian"
     */
    @java.lang.SuppressWarnings("all")
    public void setCuisine(final String cuisine) {
        this.cuisine = cuisine;
    }

    @java.lang.SuppressWarnings("all")
    public void setDescription(final String description) {
        this.description = description;
    }

    @java.lang.SuppressWarnings("all")
    public void setRating(final double rating) {
        this.rating = rating;
    }

    @java.lang.SuppressWarnings("all")
    public void setDeliveryTimeMins(final int deliveryTimeMins) {
        this.deliveryTimeMins = deliveryTimeMins;
    }

    /**
     * Emoji used as the store's visual mark on the storefront.
     */
    @java.lang.SuppressWarnings("all")
    public void setImageEmoji(final String imageEmoji) {
        this.imageEmoji = imageEmoji;
    }

    @java.lang.SuppressWarnings("all")
    public Store() {
    }

    @java.lang.SuppressWarnings("all")
    public Store(final Long id, final String name, final String cuisine, final String description, final double rating, final int deliveryTimeMins, final String imageEmoji) {
        this.id = id;
        this.name = name;
        this.cuisine = cuisine;
        this.description = description;
        this.rating = rating;
        this.deliveryTimeMins = deliveryTimeMins;
        this.imageEmoji = imageEmoji;
    }
}
