# CraveKart — Interview Demo Script

Keep it under 5 minutes live. Seeded demo logins are in the project README.

## The 60-second pitch

"CraveKart is a full-stack food-delivery e-commerce app I built with Spring
Boot and React. Customers browse stores with live search and cuisine filters,
build a persistent server-side cart, and check out with a delivery address
and a mock payment mode; orders then move through a tracked lifecycle with
an auto-refreshing tracking page, and admins manage stores, menus and all
orders. The two rules that matter most: the cart and the totals live on the
server — never in browser storage — and the order status is a server-enforced
state machine, so an invalid transition is rejected."

## Live demo flow (in this order)

1. **Browse as a guest** — store listing with live `?search=` and `?cuisine=`
   filters plus cuisine chips. Open a store: menu grouped by category
   (Starters / Mains / Desserts / Sips), veg/non-veg badges, sold-out
   states.
2. **Log in as customer** (seeded account) — add items to the cart. Point
   out the cart is persistent and server-side: it survives refresh because
   it lives in the database, not localStorage.
3. **Show the single-store rule** — try adding an item from a different
   store: the app offers the "clear & start fresh" flow instead of silently
   mixing two restaurants in one order.
4. **Checkout** — server-computed totals (subtotal + flat ₹29 delivery
   fee), delivery address, mock payment mode (UPI / Card / COD — recorded,
   no real gateway). Order lands as `PLACED`.
5. **Track the order** — live status timeline
   (`Placed → Preparing → On the way → Delivered`) on the auto-refreshing
   tracking page. Show customer cancellation is allowed from
   `Placed`/`Preparing` only.
6. **Log in as admin** — all-orders view with the status dropdown: advance
   an order, then try an invalid jump (e.g. `Placed → Delivered`) and show
   the 400. Finish with one admin CRUD action (e.g. edit a menu item's
   price or availability).

## 30-second architecture answer

"Spring Boot 3.2.5 backend on Java 21 with Spring Data JPA over H2 (MySQL
profile included), Spring Security with JWT and BCrypt, role-based access
(`CUSTOMER` / `ADMIN`) enforced at the API layer. Frontend is a React 18 SPA
built with Vite, with a vanilla-CSS design system — no UI kit — in a
deliberate plum/lime/cream brand identity. DTO records carry every request
and response, a global exception handler returns structured error JSON,
and the business rules live in services: `CartService` owns the cart and
single-store rule, `OrderService` owns checkout totals and the order state
machine."

## 5 questions interviewers will ask (and short answers)

1. **"Why keep the cart on the server instead of localStorage?"**
   Trust and continuity: a client-side cart can be edited to change prices
   or quantities, and it dies with the browser. A server-side cart is
   persistent per user, and checkout totals are computed from the
   database — so what the customer pays is always what the server
   calculated, never what the browser claimed.

2. **"Why enforce single-store carts?"**
   Because a real food order goes to one restaurant kitchen. Mixing stores
   in one order breaks fulfilment — different prep times, different
   delivery runs. The friendly fix is the "clear & start fresh" flow:
   the user confirms, the old cart clears, and the new store's item goes
   in. Simple rule, honest UX.

3. **"How is the order lifecycle enforced?"**
   Only `PLACED → PREPARING → ON_THE_WAY → DELIVERED` is allowed, plus
   `CANCELLED` from `PLACED`/`PREPARING` (customer or admin). Anything
   else returns 400 — the same state-machine discipline as the status
   pipeline in my ParcelX project. Admins advance status through the same
   validated endpoint the console uses.

4. **"How did you secure it?"**
   JWT auth, BCrypt passwords, role-based access enforced server-side:
   customers see only their own cart and orders, admin-only routes are
   guarded on both the frontend and the API. Bean validation on every
   input, structured error responses, CORS limited to the Vite dev
   server.

5. **"What would you do differently at scale?"**
   Replace the mock payment with a real gateway (order in `PENDING_PAYMENT`
   until the webhook confirms, idempotent checkout); add pagination and
   caching to store/menu reads; move the tracking page from polling to
   websockets/server-sent events; add real images via object storage
   instead of emoji placeholders; swap H2 for MySQL/Postgres in
   production (the profile is already in place).
