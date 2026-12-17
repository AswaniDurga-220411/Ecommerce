
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.List" %>
<%@ page import="java.util.Map" %>
<%@ page import="java.math.BigDecimal" %>
<%@ page import="com.store.model.CartItem" %>
<%@ page import="com.store.model.Product" %>

<%
    List<CartItem> cartItems =
        (List<CartItem>) request.getAttribute("cartItems");

    Map<Integer, Product> productMap =
        (Map<Integer, Product>) request.getAttribute("productMap");

    Integer cartItemCount =
        (Integer) request.getAttribute("cartItemCount");

    String contextPath = request.getContextPath();

    BigDecimal grandTotal = BigDecimal.ZERO;
%>

<!DOCTYPE html>
<html lang="en">

<head>

    <meta charset="UTF-8">

    <meta name="viewport"
          content="width=device-width, initial-scale=1.0">

    <title>Shopping Cart | FASHINE</title>

    <link rel="stylesheet"
          href="<%= contextPath %>/assets/css/cart.css">

</head>

<body>

<!-- NAVBAR -->
<header class="navbar">

    <a href="<%= contextPath %>/home" class="logo">
        FASHINE
    </a>

    <nav>
        <a href="<%= contextPath %>/home">Home</a>
        <a href="<%= contextPath %>/products">Products</a>
        <a href="<%= contextPath %>/cart" class="active">Cart</a>
    </nav>

</header>

<!-- MAIN CONTENT -->
<main class="cart-container">

    <div class="page-heading">

        <h1>Shopping Cart</h1>

        <p>
            You have
            <%= cartItemCount != null ? cartItemCount : 0 %>
            item(s) in your cart.
        </p>

    </div>

    <% if (cartItems == null || cartItems.isEmpty()) { %>

        <!-- EMPTY CART -->
        <section class="empty-cart">

            <div class="empty-icon">🛍️</div>

            <h2>Your cart is empty!</h2>

            <p>
                Looks like you haven't added anything
                to your cart yet.
            </p>

            <a href="<%= contextPath %>/products"
               class="shop-btn">
                Continue Shopping
            </a>

        </section>

    <% } else { %>

        <section class="cart-layout">

            <!-- CART ITEMS -->
            <div class="cart-items">

                <% for (CartItem item : cartItems) {

                    Product product = productMap.get(
                        item.getCartItemId()
                    );

                    if (product == null) {
                        continue;
                    }

                    BigDecimal itemPrice = product.getPrice();

                    BigDecimal itemTotal =
                        itemPrice.multiply(
                            BigDecimal.valueOf(item.getQuantity())
                        );

                    grandTotal = grandTotal.add(itemTotal);
                %>

                    <div class="cart-item">

                        <div class="item-image">

                            <img
                                src="<%= contextPath %>/<%= product.getImageUrl() %>"
                                alt="<%= product.getProductName() %>">

                        </div>

                        <div class="item-details">

                            <h3>
                                <%= product.getProductName() %>
                            </h3>

                            <p class="item-price">
                                ₹<%= itemPrice %>
                            </p>

                            <p class="item-quantity">
                                Quantity: <%= item.getQuantity() %>
                            </p>

                            <p class="item-total">
                                Subtotal: ₹<%= itemTotal %>
                            </p>

                            <!-- UPDATE QUANTITY -->
                            <div class="item-actions">

                                <form
                                    action="<%= contextPath %>/cart/update"
                                    method="post">

                                    <input
                                        type="hidden"
                                        name="cartItemId"
                                        value="<%= item.getCartItemId() %>">

                                    <label>Quantity</label>

                                    <input
                                        type="number"
                                        name="quantity"
                                        value="<%= item.getQuantity() %>"
                                        min="1"
                                        max="<%= product.getStockQuantity() %>"
                                        required>

                                    <button
                                        type="submit"
                                        class="update-btn">

                                        Update

                                    </button>

                                </form>

                                <!-- REMOVE ITEM -->
                                <form
                                    action="<%= contextPath %>/cart/remove"
                                    method="post">

                                    <input
                                        type="hidden"
                                        name="cartItemId"
                                        value="<%= item.getCartItemId() %>">

                                    <button
                                        type="submit"
                                        class="remove-btn">

                                        Remove

                                    </button>

                                </form>

                            </div>

                        </div>

                    </div>

                <% } %>

            </div>

            <!-- ORDER SUMMARY -->
            <aside class="cart-summary">

                <h2>Order Summary</h2>

                <div class="summary-row">

                    <span>Items</span>

                    <span>
                        <%= cartItemCount != null ? cartItemCount : 0 %>
                    </span>

                </div>

                <div class="summary-row">

                    <span>Subtotal</span>

                    <span>
                        ₹<%= grandTotal %>
                    </span>

                </div>

                <div class="summary-row">

                    <span>Shipping</span>

                    <span>Calculated at checkout</span>

                </div>

                <div class="summary-total">

                    <span>Total</span>

                    <span>
                        ₹<%= grandTotal %>
                    </span>

                </div>

                <a href="<%= contextPath %>/checkout"
                   class="checkout-btn">

                    Proceed to Checkout

                </a>

                <a href="<%= contextPath %>/products"
                   class="continue-link">

                    Continue Shopping

                </a>

            </aside>

        </section>

    <% } %>

</main>

<!-- FOOTER -->
<footer class="footer">

    <h2>FASHINE</h2>

    <p>Your style, your identity.</p>

    <p>© 2026 FASHINE. All Rights Reserved.</p>

</footer>

</body>
</html>