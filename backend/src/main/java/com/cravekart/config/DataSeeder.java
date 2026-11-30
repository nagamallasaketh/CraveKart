package com.cravekart.config;

import com.cravekart.entity.*;
import com.cravekart.repository.*;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDateTime;
import java.util.List;

/**
 * Seeds demo data on first boot: users, stores with menus, and a couple of
 * past orders for customer1. Skips entirely when users already exist.
 */
@Component
public class DataSeeder implements CommandLineRunner {
    private final UserRepository userRepository;
    private final StoreRepository storeRepository;
    private final MenuItemRepository menuItemRepository;
    private final OrderRepository orderRepository;
    private final OrderItemRepository orderItemRepository;
    private final PasswordEncoder passwordEncoder;
    /**
     * Must match CartService.DELIVERY_FEE.
     */
    private static final int DELIVERY_FEE = 29;

    @Override
    @Transactional
    public void run(String... args) {
        if (userRepository.count() > 0) {
            return;
        }
        User admin = user("Admin", "admin@demo.com", "admin123", Role.ADMIN, "+91-9000000001", "CraveKart HQ, Hyderabad");
        User cust1 = user("Aarav Sharma", "customer1@demo.com", "cust123", Role.CUSTOMER, "+91-9000000002", "3-5-12, Kothapet, Hyderabad");
        user("Diya Patel", "customer2@demo.com", "cust123", Role.CUSTOMER, "+91-9000000003", "8-2-101, Banjara Hills, Hyderabad");
        seedBiryaniStore();
        seedPizzaStore();
        seedDessertStore();
        seedSouthIndianStore();
        seedPastOrders(cust1);
    }

    private User user(String name, String email, String password, Role role, String phone, String address) {
        return userRepository.save(User.builder().name(name).email(email).passwordHash(passwordEncoder.encode(password)).role(role).phone(phone).address(address).build());
    }

    private Store store(String name, String cuisine, String description, double rating, int mins, String emoji) {
        return storeRepository.save(Store.builder().name(name).cuisine(cuisine).description(description).rating(rating).deliveryTimeMins(mins).imageEmoji(emoji).build());
    }

    private void item(Store s, String name, String desc, int price, MenuCategory cat, boolean veg, String emoji) {
        item(s, name, desc, price, cat, veg, true, emoji);
    }

    private void item(Store s, String name, String desc, int price, MenuCategory cat, boolean veg, boolean available, String emoji) {
        menuItemRepository.save(MenuItem.builder().storeId(s.getId()).name(name).description(desc).price(price).category(cat).veg(veg).available(available).imageEmoji(emoji).build());
    }

    private void seedBiryaniStore() {
        Store s = store("Dum & Dine", "Biryani", "Slow-cooked Hyderabadi dum biryanis sealed on coal fire, served with mirchi ka salan and raita.", 4.5, 35, "\ud83c\udf57");
        item(s, "Hyderabadi Chicken Dum Biryani", "Aged basmati layered with marinated chicken, saffron milk and fried onions.", 249, MenuCategory.MAIN, false, "\ud83c\udf5a");
        item(s, "Mutton Roghan Biryani", "Tender mutton pieces, hand-pounded garam masala, ghee finish.", 329, MenuCategory.MAIN, false, "\ud83c\udf56");
        item(s, "Subz Veg Dum Biryani", "Seasonal vegetables and paneer dum-cooked with saffron rice.", 189, MenuCategory.MAIN, true, "\ud83e\udd58");
        item(s, "Egg Biryani", "Masala-roasted eggs over fragrant dum rice.", 159, MenuCategory.MAIN, false, "\ud83e\udd5a");
        item(s, "Chicken 65", "Fiery curry-leaf tossed fried chicken, the classic starter.", 179, MenuCategory.STARTER, false, "\ud83c\udf57");
        item(s, "Paneer Tikka Angaar", "Smoky char-grilled paneer with mint chutney.", 199, MenuCategory.STARTER, true, "\ud83e\uddc0");
        item(s, "Mirchi ka Salan", "The essential biryani side — peanut-sesame curry.", 49, MenuCategory.MAIN, true, "\ud83e\uded5");
        item(s, "Double ka Meetha", "Hyderabadi bread pudding with rabri and nuts.", 99, MenuCategory.DESSERT, true, "\ud83c\udf6e");
        item(s, "Gulab Jamun (4 pc)", "Warm khoya dumplings in rose-cardamom syrup.", 79, MenuCategory.DESSERT, true, "\ud83d\udfe4");
        item(s, "Fresh Lime Soda", "Sweet, salted or masala — your call.", 59, MenuCategory.BEVERAGE, true, "\ud83c\udf4b");
    }

    private void seedPizzaStore() {
        Store s = store("Crust & Co.", "Pizza", "Wood-fired sourdough pizzas with a 48-hour ferment, plus all the cheesy sides.", 4.3, 30, "\ud83c\udf55");
        item(s, "Classic Margherita", "San Marzano tomato, fior di latte, basil, cold-pressed olive oil.", 199, MenuCategory.MAIN, true, "\ud83c\udf55");
        item(s, "Farmhouse Veggie Blast", "Bell peppers, mushrooms, onions, sweet corn, extra mozzarella.", 299, MenuCategory.MAIN, true, "\ud83e\uded1");
        item(s, "Peri Peri Chicken", "Flame-grilled peri peri chicken, red paprika, onion.", 349, MenuCategory.MAIN, false, "\ud83c\udf36️");
        item(s, "Cheesy Garlic Breadsticks", "Baked fresh, brushed with garlic butter.", 149, MenuCategory.STARTER, true, "\ud83e\udd56");
        item(s, "Stuffed Garlic Bread", "Molten cheese core with herbs.", 169, MenuCategory.STARTER, true, "\ud83e\uddc4");
        item(s, "Tossed Chicken Wings", "Choice of BBQ, peri peri or honey-chilli glaze.", 219, MenuCategory.STARTER, false, "\ud83c\udf57");
        item(s, "Choco Lava Cake", "Molten-centre chocolate cake, baked to order.", 109, MenuCategory.DESSERT, true, "\ud83c\udf6b");
        item(s, "Virgin Mint Mojito", "Muddled mint, lime and soda over crushed ice.", 99, MenuCategory.BEVERAGE, true, "\ud83c\udf3f");
    }

    private void seedDessertStore() {
        Store s = store("The Dessert Atelier", "Desserts", "Small-batch patisserie and Indian mithai with a modern twist.", 4.7, 25, "\ud83c\udf70");
        item(s, "Belgian Chocolate Truffle Pastry", "70% dark ganache, cocoa-nib crunch.", 129, MenuCategory.DESSERT, true, "\ud83c\udf6b");
        item(s, "Blueberry Cheesecake Slice", "Baked New York style with blueberry compote.", 149, MenuCategory.DESSERT, true, "\ud83e\uded0");
        item(s, "Tiramisu Cup", "Espresso-soaked savoiardi, mascarpone cloud.", 159, MenuCategory.DESSERT, true, false, "☕");
        item(s, "Sizzling Brownie with Ice Cream", "Served on a hot plate with vanilla scoop and chocolate sauce.", 179, MenuCategory.DESSERT, true, "\ud83c\udf68");
        item(s, "Rasmalai Tres Leches", "Milk-soaked sponge with saffron and pistachio.", 139, MenuCategory.DESSERT, true, "\ud83e\udd5b");
        item(s, "Kulfi Falooda", "Dense malai kulfi, vermicelli, rose syrup, basil seeds.", 119, MenuCategory.DESSERT, true, "\ud83c\udf67");
        item(s, "Cold Coffee Frappe", "Double-shot espresso blended thick with vanilla.", 129, MenuCategory.BEVERAGE, true, "\ud83e\uddcb");
        item(s, "Mango Lassi", "Alphonso pulp churned with creamy curd.", 89, MenuCategory.BEVERAGE, true, "\ud83e\udd6d");
    }

    private void seedSouthIndianStore() {
        Store s = store("Madras Tiffin Co.", "South Indian", "Stone-ground batter, ghee-roast dosas and honest filter coffee since 1998.", 4.4, 20, "\ud83e\udd58");
        item(s, "Ghee Roast Masala Dosa", "Crisp golden dosa, spiced potato palya, trio of chutneys and sambar.", 99, MenuCategory.MAIN, true, "\ud83e\udd5e");
        item(s, "Idli Sambar (4 pc)", "Pillow-soft idlis dunked in piping-hot sambar.", 69, MenuCategory.MAIN, true, "\ud83c\udf5a");
        item(s, "Medu Vada (3 pc)", "Crisp outside, fluffy inside, with coconut chutney.", 59, MenuCategory.STARTER, true, "\ud83c\udf69");
        item(s, "Onion Rava Dosa", "Lacy semolina crepe with onion, green chilli and pepper.", 119, MenuCategory.MAIN, true, "\ud83e\uddc5");
        item(s, "Ven Pongal", "Comfort rice-and-dal with ghee, pepper and cumin.", 89, MenuCategory.MAIN, true, "\ud83c\udf5b");
        item(s, "Mysore Bonda", "Golden urad-dal fritters with curry leaves.", 79, MenuCategory.STARTER, true, "\ud83d\udfe1");
        item(s, "Curd Rice", "Tempered curd rice with pomegranate and peanuts.", 79, MenuCategory.MAIN, true, "\ud83e\udd63");
        item(s, "Kumbakonam Filter Coffee", "Frothy degree coffee, served davara-tumbler style.", 39, MenuCategory.BEVERAGE, true, "☕");
        item(s, "Jigarthanda", "Madurai\'s famous milk-jigarthanda with nannari syrup.", 99, MenuCategory.BEVERAGE, true, "\ud83e\udd64");
    }

    private void seedPastOrders(User customer) {
        List<MenuItem> biryaniMenu = menuItemRepository.findByStoreIdAndAvailableTrue(storeRepository.findAll().stream().filter(s -> s.getName().equals("Dum & Dine")).findFirst().orElseThrow().getId());
        List<MenuItem> tiffinMenu = menuItemRepository.findByStoreIdAndAvailableTrue(storeRepository.findAll().stream().filter(s -> s.getName().equals("Madras Tiffin Co.")).findFirst().orElseThrow().getId());
        Order delivered = orderRepository.save(Order.builder().userId(customer.getId()).storeId(biryaniMenu.get(0).getStoreId()).totalAmount(2 * 249 + 49 + DELIVERY_FEE).status(OrderStatus.DELIVERED).deliveryAddress(customer.getAddress()).paymentMode(PaymentMode.UPI).build());
        // createdAt is set by @CreationTimestamp; backdate it for realism.
        delivered.setCreatedAt(LocalDateTime.now().minusDays(2));
        orderRepository.save(delivered);
        orderItem(biryaniMenu, delivered, "Hyderabadi Chicken Dum Biryani", 2, 249);
        orderItem(biryaniMenu, delivered, "Mirchi ka Salan", 1, 49);
        Order active = orderRepository.save(Order.builder().userId(customer.getId()).storeId(tiffinMenu.get(0).getStoreId()).totalAmount(2 * 99 + 2 * 39 + DELIVERY_FEE).status(OrderStatus.ON_THE_WAY).deliveryAddress(customer.getAddress()).paymentMode(PaymentMode.COD).build());
        active.setCreatedAt(LocalDateTime.now().minusMinutes(40));
        orderRepository.save(active);
        orderItem(tiffinMenu, active, "Ghee Roast Masala Dosa", 2, 99);
        orderItem(tiffinMenu, active, "Kumbakonam Filter Coffee", 2, 39);
    }

    private void orderItem(List<MenuItem> menu, Order order, String name, int qty, int price) {
        MenuItem mi = menu.stream().filter(m -> m.getName().equals(name)).findFirst().orElseThrow();
        orderItemRepository.save(OrderItem.builder().orderId(order.getId()).menuItem(mi).quantity(qty).priceAtOrder(price).build());
    }

    @java.lang.SuppressWarnings("all")
    public DataSeeder(final UserRepository userRepository, final StoreRepository storeRepository, final MenuItemRepository menuItemRepository, final OrderRepository orderRepository, final OrderItemRepository orderItemRepository, final PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.storeRepository = storeRepository;
        this.menuItemRepository = menuItemRepository;
        this.orderRepository = orderRepository;
        this.orderItemRepository = orderItemRepository;
        this.passwordEncoder = passwordEncoder;
    }
}
