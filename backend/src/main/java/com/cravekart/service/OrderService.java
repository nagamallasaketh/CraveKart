package com.cravekart.service;

import com.cravekart.dto.CheckoutRequest;
import com.cravekart.dto.OrderDtos;
import com.cravekart.entity.*;
import com.cravekart.exception.BadRequestException;
import com.cravekart.exception.ResourceNotFoundException;
import com.cravekart.repository.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
public class OrderService {
    private final OrderRepository orderRepository;
    private final OrderItemRepository orderItemRepository;
    private final CartItemRepository cartItemRepository;
    private final MenuItemRepository menuItemRepository;
    private final StoreRepository storeRepository;
    private final UserRepository userRepository;

    /**
     * Checkout: builds an order from the user's cart with server-side totals,
     * snapshots item prices, then clears the cart. Payment is recorded as the
     * chosen mode (mock payment — no real gateway).
     */
    @Transactional
    public OrderDtos.OrderResponse checkout(User user, CheckoutRequest request) {
        List<CartItem> cartItems = cartItemRepository.findByUserId(user.getId());
        if (cartItems.isEmpty()) {
            throw new BadRequestException("Your cart is empty");
        }
        Long storeId = cartItems.get(0).getMenuItem().getStoreId();
        if (cartItems.stream().anyMatch(ci -> !ci.getMenuItem().getStoreId().equals(storeId))) {
            throw new BadRequestException("Cart contains items from multiple stores");
        }
        int subtotal = 0;
        for (CartItem ci : cartItems) {
            MenuItem fresh = menuItemRepository.findById(ci.getMenuItem().getId()).orElseThrow(() -> new ResourceNotFoundException("Menu item no longer exists"));
            if (!fresh.isAvailable()) {
                throw new BadRequestException("\'" + fresh.getName() + "\' is no longer available");
            }
            subtotal += fresh.getPrice() * ci.getQuantity();
        }
        int total = subtotal + CartService.DELIVERY_FEE;
        Order order = orderRepository.save(Order.builder().userId(user.getId()).storeId(storeId).totalAmount(total).status(OrderStatus.PLACED).deliveryAddress(request.deliveryAddress().trim()).paymentMode(request.paymentMode()).build());
        for (CartItem ci : cartItems) {
            MenuItem fresh = menuItemRepository.findById(ci.getMenuItem().getId()).orElseThrow();
            orderItemRepository.save(OrderItem.builder().orderId(order.getId()).menuItem(fresh).quantity(ci.getQuantity()).priceAtOrder(fresh.getPrice()).build());
        }
        cartItemRepository.deleteByUserId(user.getId());
        return toResponse(order);
    }

    @Transactional(readOnly = true)
    public List<OrderDtos.OrderResponse> myOrders(User user) {
        return orderRepository.findByUserIdOrderByCreatedAtDesc(user.getId()).stream().map(this::toResponse).toList();
    }

    @Transactional(readOnly = true)
    public OrderDtos.OrderResponse getOrder(User user, Long orderId) {
        Order order = orderRepository.findById(orderId).orElseThrow(() -> new ResourceNotFoundException("Order not found"));
        if (user.getRole() != Role.ADMIN && !order.getUserId().equals(user.getId())) {
            throw new ResourceNotFoundException("Order not found");
        }
        return toResponse(order);
    }

    @Transactional(readOnly = true)
    public List<OrderDtos.OrderResponse> allOrders() {
        return orderRepository.findAll().stream().sorted((a, b) -> b.getCreatedAt().compareTo(a.getCreatedAt())).map(this::toResponse).toList();
    }

    @Transactional
    public OrderDtos.OrderResponse updateStatus(Long orderId, OrderDtos.StatusUpdateRequest request) {
        if (request.status() == null) {
            throw new BadRequestException("Status is required");
        }
        Order order = orderRepository.findById(orderId).orElseThrow(() -> new ResourceNotFoundException("Order not found"));
        if (!order.getStatus().canTransitionTo(request.status())) {
            throw new BadRequestException("Cannot move order from " + order.getStatus() + " to " + request.status());
        }
        order.setStatus(request.status());
        return toResponse(orderRepository.save(order));
    }

    /**
     * Customer-initiated cancellation (allowed from PLACED or PREPARING).
     */
    @Transactional
    public OrderDtos.OrderResponse cancelOrder(User user, Long orderId) {
        Order order = orderRepository.findById(orderId).orElseThrow(() -> new ResourceNotFoundException("Order not found"));
        if (!order.getUserId().equals(user.getId())) {
            throw new ResourceNotFoundException("Order not found");
        }
        if (!order.getStatus().canTransitionTo(OrderStatus.CANCELLED)) {
            throw new BadRequestException("This order can no longer be cancelled");
        }
        order.setStatus(OrderStatus.CANCELLED);
        return toResponse(orderRepository.save(order));
    }

    private OrderDtos.OrderResponse toResponse(Order order) {
        Store store = storeRepository.findById(order.getStoreId()).orElse(null);
        String customerName = userRepository.findById(order.getUserId()).map(User::getName).orElse("—");
        List<OrderDtos.OrderItemDto> items = orderItemRepository.findByOrderId(order.getId()).stream().map(oi -> new OrderDtos.OrderItemDto(oi.getMenuItem().getId(), oi.getMenuItem().getName(), oi.getMenuItem().getImageEmoji(), oi.getMenuItem().isVeg(), oi.getQuantity(), oi.getPriceAtOrder(), oi.getPriceAtOrder() * oi.getQuantity())).toList();
        return new OrderDtos.OrderResponse(order.getId(), order.getStoreId(), store != null ? store.getName() : "Unknown store", store != null ? store.getImageEmoji() : null, order.getTotalAmount(), order.getStatus(), order.getDeliveryAddress(), order.getPaymentMode(), order.getCreatedAt(), items, customerName);
    }

    @java.lang.SuppressWarnings("all")
    public OrderService(final OrderRepository orderRepository, final OrderItemRepository orderItemRepository, final CartItemRepository cartItemRepository, final MenuItemRepository menuItemRepository, final StoreRepository storeRepository, final UserRepository userRepository) {
        this.orderRepository = orderRepository;
        this.orderItemRepository = orderItemRepository;
        this.cartItemRepository = cartItemRepository;
        this.menuItemRepository = menuItemRepository;
        this.storeRepository = storeRepository;
        this.userRepository = userRepository;
    }
}
