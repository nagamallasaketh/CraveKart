# 🛒 CraveKart — *Crave it. Kart it. Get it.*

A full-stack food-delivery e-commerce app built as a portfolio project: a Spring Boot 3.2 + React storefront with JWT auth, a server-side cart, order lifecycle tracking, and an admin console — wrapped in a bold, original brand identity (deep plum + electric lime + warm cream; deliberately *not* a Swiggy/Zomato lookalike).

## ✨ Features

**Storefront**
- Public store listing with live `?search=` and `?cuisine=` filters + cuisine chips
- Store detail pages with menus grouped by category (Starters / Mains / Desserts / Sips), veg/non-veg badges, sold-out states
- Hero section, scrolling marquee ticker, chunky store cards with a custom design system

**Cart & checkout**
- Persistent server-side cart per user (add / update quantity / remove / clear)
- Single-store cart enforcement with a friendly "clear & start fresh" flow
- Server-computed totals (subtotal + flat ₹29 delivery fee)
- Checkout with delivery address + mock payment mode (UPI / Card / COD — recorded, no real gateway)

**Orders**
- Order history with a live status timeline (Placed → Preparing → On the way → Delivered), auto-refreshing tracking page
- Customer cancellation (allowed from Placed/Preparing only)

**Auth & roles**
- JWT auth (register/login), BCrypt-hashed passwords, role-based access (`CUSTOMER` / `ADMIN`)
- Protected routes + an admin-only route guard on the frontend

**Admin console**
- Store CRUD, per-store menu-item CRUD (price, category, veg, availability, emoji)
- All-orders view with status dropdown; **invalid transitions rejected** (e.g. Placed → Delivered → 400)

**Backend niceties**: global exception handler with structured error JSON, bean validation, CORS for the Vite dev server, H2 (default) + MySQL profile, data seeder.

## 🧑‍🎨 Brand concept

*CraveKart* treats food delivery like a fun pantry raid, not a logistics app. Deep plum (`#2A1545`) gives it appetite and contrast, electric lime (`#C9F04B`) is reserved for actions and prices, warm cream (`#FAF5EC`) keeps it appetizing. Space Grotesk display type + chunky hard-shadow cards + rotated sticker badges = playful but tidy. Emoji serve as food/store imagery so the demo is fully self-contained.

## 🛠 Tech stack

| Layer | Tech |
|---|---|
| Backend | Java 21, Spring Boot 3.2.5, Spring Data JPA, Spring Security (JWT via jjwt 0.12.6), Hibernate Validator, H2 / MySQL, Lombok, Maven |
| Frontend | React 18, Vite 6, react-router-dom 7, vanilla CSS design system (no UI kit) |
| Auth | JWT (Bearer), BCrypt |

## 🚀 Run it

**Prereqs**: JDK 21, Maven 3.9, Node 24.

```bash
# every shell needs the toolchain on PATH:
export JAVA_HOME=$HOME/workspace/tools/jdk-21.0.12.1+1
export PATH=$JAVA_HOME/bin:$HOME/workspace/tools/apache-maven-3.9.9/bin:$PATH

# backend (port 8080) — NOTE: this sandbox has no internet for Java processes,
# so dependencies were pre-fetched; always build OFFLINE:
cd backend
mvn -o -q compile          # verify
mvn -o spring-boot:run      # start API (H2 console at /h2-console)

# frontend (port 5173, proxies /api → localhost:8080):
cd frontend
npm install
npm run dev                # dev server
npm run build              # production build → frontend/dist/
```

**MySQL profile** (optional): create DB `cravekart`, then
`SPRING_PROFILES_ACTIVE=mysql MYSQL_USER=root MYSQL_PASSWORD=secret mvn -o spring-boot:run`.

## 🔑 Demo credentials

| Role | Email | Password |
|---|---|---|
| Admin | `admin@demo.com` | `admin123` |
| Customer | `customer1@demo.com` | `cust123` |
| Customer | `customer2@demo.com` | `cust123` |

Seeded data: 4 stores (Biryani, Pizza, Desserts, South Indian) with 35 menu items, plus 2 past orders for `customer1@demo.com`.

## 🔌 API overview

| Method | Endpoint | Auth | Description |
|---|---|---|---|
| POST | `/api/auth/register` | public | Register as CUSTOMER |
| POST | `/api/auth/login` | public | Returns JWT |
| GET | `/api/auth/me` | user | Current profile |
| GET | `/api/stores?search=&cuisine=` | public | Store listing + filters |
| GET | `/api/stores/cuisines` | public | Distinct cuisines |
| GET | `/api/stores/{id}` | public | Store detail |
| GET | `/api/stores/{id}/menu` | public | Menu grouped by category |
| GET/POST | `/api/cart`, `/api/cart/items` | user | Cart CRUD (PUT/DELETE on `/items/{id}`) |
| DELETE | `/api/cart` | user | Clear cart |
| POST | `/api/orders/checkout` | user | Create order from cart (mock payment) |
| GET | `/api/orders`, `/api/orders/{id}` | user | Own order history / detail |
| POST | `/api/orders/{id}/cancel` | user | Cancel own order |
| POST/PUT/DELETE | `/api/admin/stores…` | ADMIN | Store CRUD |
| POST/PUT/DELETE | `/api/admin/stores/{s}/menu-items…` | ADMIN | Menu CRUD |
| GET | `/api/admin/orders` | ADMIN | All orders |
| PATCH | `/api/admin/orders/{id}/status` | ADMIN | Status transition (validated) |

Order lifecycle: `PLACED → PREPARING → ON_THE_WAY → DELIVERED`, with `CANCELLED` allowed from `PLACED`/`PREPARING`. Anything else → `400`.

## 📸 Screenshots

> Placeholders — capture from a running instance:
- `docs/screenshots/home.png` — hero + store grid
- `docs/screenshots/store.png` — menu page with category sections
- `docs/screenshots/cart.png` — cart drawer open
- `docs/screenshots/checkout.png` — address + payment selection
- `docs/screenshots/tracking.png` — order tracking timeline
- `docs/screenshots/admin.png` — admin orders console

## 📁 Project layout

```
ecommerce-app/
├── backend/                 # Spring Boot 3.2.5 (Java 21, Maven)
│   └── src/main/java/com/cravekart/
│       ├── entity/          # User, Store, MenuItem, CartItem, Order, OrderItem + enums
│       ├── repository/      # Spring Data JPA repositories
│       ├── dto/             # Request/response records
│       ├── service/         # AuthService, StoreService, CartService, OrderService
│       ├── controller/      # Auth, Store, Cart, Order, Admin controllers
│       ├── security/        # JWT util, filter, SecurityConfig
│       ├── config/          # DataSeeder (demo data)
│       └── exception/       # GlobalExceptionHandler
└── frontend/                # Vite + React 18 + react-router-dom 7
    └── src/
        ├── api/             # fetch client (JWT attach, error unwrap)
        ├── context/         # AuthContext, CartContext
        ├── components/      # Navbar, StoreCard, CartDrawer, OrderTimeline, ProtectedRoute
        └── pages/           # Home, StoreDetail, Checkout, Orders, OrderDetail, Login, Register, Admin
```
