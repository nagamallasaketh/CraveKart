package com.cravekart.controller;

import com.cravekart.entity.MenuCategory;
import com.cravekart.entity.MenuItem;
import com.cravekart.entity.Store;
import com.cravekart.service.StoreService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/stores")
public class StoreController {
    private final StoreService storeService;

    /**
     * Public storefront listing with optional ?search= and ?cuisine= filters.
     */
    @GetMapping
    public ResponseEntity<List<Store>> listStores(@RequestParam(required = false) String search, @RequestParam(required = false) String cuisine) {
        return ResponseEntity.ok(storeService.listStores(search, cuisine));
    }

    /**
     * Distinct cuisine list for the storefront filter chips.
     */
    @GetMapping("/cuisines")
    public ResponseEntity<List<String>> listCuisines() {
        return ResponseEntity.ok(storeService.listCuisines());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Store> getStore(@PathVariable Long id) {
        return ResponseEntity.ok(storeService.getStore(id));
    }

    /**
     * Menu of a store grouped by category (STARTER → MAIN → DESSERT → BEVERAGE).
     */
    @GetMapping("/{id}/menu")
    public ResponseEntity<Map<MenuCategory, List<MenuItem>>> getMenu(@PathVariable Long id) {
        return ResponseEntity.ok(storeService.getMenuGrouped(id));
    }

    @java.lang.SuppressWarnings("all")
    public StoreController(final StoreService storeService) {
        this.storeService = storeService;
    }
}
