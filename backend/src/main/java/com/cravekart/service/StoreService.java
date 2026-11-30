package com.cravekart.service;

import com.cravekart.dto.AdminDtos;
import com.cravekart.entity.MenuCategory;
import com.cravekart.entity.MenuItem;
import com.cravekart.entity.Store;
import com.cravekart.exception.BadRequestException;
import com.cravekart.exception.ResourceNotFoundException;
import com.cravekart.repository.MenuItemRepository;
import com.cravekart.repository.StoreRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@Service
public class StoreService {
    private final StoreRepository storeRepository;
    private final MenuItemRepository menuItemRepository;

    // ---- public storefront ----
    public List<Store> listStores(String search, String cuisine) {
        boolean hasSearch = search != null && !search.isBlank();
        boolean hasCuisine = cuisine != null && !cuisine.isBlank();
        if (!hasSearch && !hasCuisine) {
            return storeRepository.findAll();
        }
        return storeRepository.search(hasSearch ? search.trim() : null, hasCuisine ? cuisine.trim() : null);
    }

    public List<String> listCuisines() {
        return storeRepository.findAllCuisines();
    }

    public Store getStore(Long id) {
        return storeRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Store not found"));
    }

    /**
     * Menu items of a store grouped by category, in STARTER → MAIN → DESSERT → BEVERAGE order.
     */
    public Map<MenuCategory, List<MenuItem>> getMenuGrouped(Long storeId) {
        getStore(storeId); // 404 if missing
        List<MenuItem> items = menuItemRepository.findByStoreIdOrderByCategoryAscNameAsc(storeId);
        Map<MenuCategory, List<MenuItem>> grouped = new LinkedHashMap<>();
        for (MenuCategory cat : MenuCategory.values()) {
            grouped.put(cat, new java.util.ArrayList<>());
        }
        for (MenuItem item : items) {
            grouped.get(item.getCategory()).add(item);
        }
        grouped.values().removeIf(List::isEmpty);
        return grouped;
    }

    // ---- admin ----
    @Transactional
    public Store createStore(AdminDtos.StoreRequest request) {
        return storeRepository.save(Store.builder().name(request.name()).cuisine(request.cuisine()).description(request.description()).rating(request.rating()).deliveryTimeMins(request.deliveryTimeMins()).imageEmoji(request.imageEmoji()).build());
    }

    @Transactional
    public Store updateStore(Long id, AdminDtos.StoreRequest request) {
        Store store = getStore(id);
        store.setName(request.name());
        store.setCuisine(request.cuisine());
        store.setDescription(request.description());
        store.setRating(request.rating());
        store.setDeliveryTimeMins(request.deliveryTimeMins());
        store.setImageEmoji(request.imageEmoji());
        return storeRepository.save(store);
    }

    @Transactional
    public void deleteStore(Long id) {
        Store store = getStore(id);
        // Remove its menu first so no orphaned menu items remain.
        menuItemRepository.findByStoreIdOrderByCategoryAscNameAsc(id).forEach(menuItemRepository::delete);
        storeRepository.delete(store);
    }

    @Transactional
    public MenuItem createMenuItem(Long storeId, AdminDtos.MenuItemRequest request) {
        getStore(storeId);
        return menuItemRepository.save(MenuItem.builder().storeId(storeId).name(request.name()).description(request.description()).price(request.price()).category(request.category()).veg(request.veg()).available(request.available()).imageEmoji(request.imageEmoji()).build());
    }

    @Transactional
    public MenuItem updateMenuItem(Long storeId, Long itemId, AdminDtos.MenuItemRequest request) {
        MenuItem item = getMenuItem(storeId, itemId);
        item.setName(request.name());
        item.setDescription(request.description());
        item.setPrice(request.price());
        item.setCategory(request.category());
        item.setVeg(request.veg());
        item.setAvailable(request.available());
        item.setImageEmoji(request.imageEmoji());
        return menuItemRepository.save(item);
    }

    @Transactional
    public void deleteMenuItem(Long storeId, Long itemId) {
        menuItemRepository.delete(getMenuItem(storeId, itemId));
    }

    private MenuItem getMenuItem(Long storeId, Long itemId) {
        MenuItem item = menuItemRepository.findById(itemId).orElseThrow(() -> new ResourceNotFoundException("Menu item not found"));
        if (!item.getStoreId().equals(storeId)) {
            throw new BadRequestException("Menu item does not belong to this store");
        }
        return item;
    }

    @java.lang.SuppressWarnings("all")
    public StoreService(final StoreRepository storeRepository, final MenuItemRepository menuItemRepository) {
        this.storeRepository = storeRepository;
        this.menuItemRepository = menuItemRepository;
    }
}
