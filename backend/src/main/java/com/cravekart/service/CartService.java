package com.cravekart.service;

import com.cravekart.dto.CartDtos;
import com.cravekart.entity.CartItem;
import com.cravekart.entity.MenuItem;
import com.cravekart.entity.User;
import com.cravekart.exception.BadRequestException;
import com.cravekart.exception.ResourceNotFoundException;
import com.cravekart.repository.CartItemRepository;
import com.cravekart.repository.MenuItemRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
public class CartService {
    /**
     * Flat delivery fee in INR added to every order.
     */
    public static final int DELIVERY_FEE = 29;
    private final CartItemRepository cartItemRepository;
    private final MenuItemRepository menuItemRepository;

    @Transactional(readOnly = true)
    public CartDtos.CartResponse getCart(User user) {
        List<CartItem> items = cartItemRepository.findByUserId(user.getId());
        return toResponse(items);
    }

    /**
     * Adds an item to the cart. The cart is single-store: adding an item from a
     * different store is rejected with a 400 so the client can confirm clearing.
     */
    @Transactional
    public CartDtos.CartResponse addItem(User user, CartDtos.AddItemRequest request) {
        MenuItem menuItem = menuItemRepository.findById(request.menuItemId()).orElseThrow(() -> new ResourceNotFoundException("Menu item not found"));
        if (!menuItem.isAvailable()) {
            throw new BadRequestException("This item is currently unavailable");
        }
        List<CartItem> existing = cartItemRepository.findByUserId(user.getId());
        boolean otherStore = existing.stream().anyMatch(ci -> !ci.getMenuItem().getStoreId().equals(menuItem.getStoreId()));
        if (otherStore) {
            throw new BadRequestException("Your cart has items from another store. Clear the cart first to order from this store.");
        }
        CartItem cartItem = cartItemRepository.findByUserIdAndMenuItemId(user.getId(), menuItem.getId()).orElse(null);
        if (cartItem == null) {
            cartItem = cartItemRepository.save(CartItem.builder().userId(user.getId()).menuItem(menuItem).quantity(request.quantity()).build());
        } else {
            cartItem.setQuantity(Math.min(cartItem.getQuantity() + request.quantity(), 20));
            cartItemRepository.save(cartItem);
        }
        return toResponse(cartItemRepository.findByUserId(user.getId()));
    }

    @Transactional
    public CartDtos.CartResponse updateQuantity(User user, Long cartItemId, CartDtos.UpdateItemRequest request) {
        CartItem cartItem = ownedItem(user, cartItemId);
        cartItem.setQuantity(Math.min(request.quantity(), 20));
        cartItemRepository.save(cartItem);
        return toResponse(cartItemRepository.findByUserId(user.getId()));
    }

    @Transactional
    public CartDtos.CartResponse removeItem(User user, Long cartItemId) {
        cartItemRepository.delete(ownedItem(user, cartItemId));
        return toResponse(cartItemRepository.findByUserId(user.getId()));
    }

    @Transactional
    public void clearCart(User user) {
        cartItemRepository.deleteByUserId(user.getId());
    }

    private CartItem ownedItem(User user, Long cartItemId) {
        CartItem cartItem = cartItemRepository.findById(cartItemId).orElseThrow(() -> new ResourceNotFoundException("Cart item not found"));
        if (!cartItem.getUserId().equals(user.getId())) {
            throw new ResourceNotFoundException("Cart item not found");
        }
        return cartItem;
    }

    private CartDtos.CartResponse toResponse(List<CartItem> items) {
        List<CartDtos.CartItemDto> dtos = items.stream().map(ci -> new CartDtos.CartItemDto(ci.getId(), ci.getMenuItem().getId(), ci.getMenuItem().getName(), ci.getMenuItem().getImageEmoji(), ci.getMenuItem().isVeg(), ci.getMenuItem().getPrice(), ci.getQuantity(), ci.getMenuItem().getPrice() * ci.getQuantity(), ci.getMenuItem().getStoreId(), null)).toList();
        int itemCount = items.stream().mapToInt(CartItem::getQuantity).sum();
        int subtotal = dtos.stream().mapToInt(CartDtos.CartItemDto::lineTotal).sum();
        int deliveryFee = subtotal > 0 ? DELIVERY_FEE : 0;
        return new CartDtos.CartResponse(dtos, itemCount, subtotal, deliveryFee, subtotal + deliveryFee);
    }

    @java.lang.SuppressWarnings("all")
    public CartService(final CartItemRepository cartItemRepository, final MenuItemRepository menuItemRepository) {
        this.cartItemRepository = cartItemRepository;
        this.menuItemRepository = menuItemRepository;
    }
}
