<%@ page import="java.util.List" %>
<%@ page import="java.util.Map" %>
<%@ page import="java.math.BigDecimal" %>
<%@ page import="com.store.model.Address" %>
<%@ page import="com.store.model.CartItem" %>
<%@ page import="com.store.model.Product" %>

<%
    String contextPath = request.getContextPath();

    List<Address> addresses =
        (List<Address>) request.getAttribute("addresses");

    List<CartItem> cartItems =
        (List<CartItem>) request.getAttribute("cartItems");

    Map<Integer, Product> productMap =
        (Map<Integer, Product>) request.getAttribute("productMap");

    BigDecimal totalAmount =
        (BigDecimal) request.getAttribute("totalAmount");

    if (addresses == null) {
        addresses = new java.util.ArrayList<>();
    }

    if (cartItems == null) {
        cartItems = new java.util.ArrayList<>();
    }

    if (productMap == null) {
        productMap = new java.util.HashMap<>();
    }

    if (totalAmount == null) {
        totalAmount = BigDecimal.ZERO;
    }

    boolean canPlaceOrder =
        !addresses.isEmpty() && !cartItems.isEmpty();
%>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">

    <title>Checkout | FASHINE</title>

    <link rel="stylesheet"
          href="<%= contextPath %>/assets/css/checkout.css">
</head>

<body>

<header class="site-header">
    <div class="header-inner">

        <a href="<%= contextPath %>/home" class="logo">
            FASHINE
        </a>

        <nav class="navigation">
            <a href="<%= contextPath %>/home">Home</a>
            <a href="<%= contextPath %>/products">Shop</a>
            <a href="<%= contextPath %>/cart">Cart</a>
            <a href="<%= contextPath %>/profile">My Account</a>
        </nav>

    </div>
</header>

<main class="checkout-container">

    <div class="checkout-heading">
        <div>
            <p class="eyebrow">ALMOST YOURS</p>
            <h1>Checkout</h1>
            <p class="heading-description">
                Complete your purchase securely.
            </p>
        </div>

        <a href="<%= contextPath %>/cart" class="back-link">
            ← Back to Cart
        </a>
    </div>

    <% if (cartItems.isEmpty()) { %>

        <section class="empty-checkout">
            <h2>Your cart is empty</h2>
            <p>Add some products before proceeding to checkout.</p>

            <a href="<%= contextPath %>/products"
               class="primary-link">
                Explore Products
            </a>
        </section>

    <% } else { %>

    <form action="<%= contextPath %>/place-order"
          method="post"
          class="checkout-layout">

        <div class="checkout-left">

            <!-- DELIVERY ADDRESS -->

            <section class="checkout-card">

                <div class="section-heading">
                    <span class="step-number">01</span>
                    <div>
                        <h2>Delivery Address</h2>
                        <p>Where should we deliver your order?</p>
                    </div>
                </div>

                <% if (addresses.isEmpty()) { %>

                    <div class="no-address">
                        <div class="no-address-icon">⌖</div>

                        <h3>No delivery address found</h3>

                        <p>
                            Add a delivery address to continue
                            with your purchase.
                        </p>

                        <a href="<%= contextPath %>/addresses"
                           class="primary-link">
                            + Add Delivery Address
                        </a>
                    </div>

                <% } else { %>

                    <div class="address-list">

                        <% for (Address address : addresses) { %>

                            <label class="address-option">

                                <input type="radio"
                                       name="addressId"
                                       value="<%= address.getAddressId() %>"
                                       <%= address.isDefault() ? "checked" : "" %>
                                       required>

                                <span class="radio-design"></span>

                                <span class="address-content">

                                    <span class="address-name">
                                        <%= address.getFullName() %>

                                        <% if (address.isDefault()) { %>
                                            <span class="default-label">
                                                DEFAULT
                                            </span>
                                        <% } %>
                                    </span>

                                    <span class="address-details">
                                        <%= address.getPhone() %><br>
                                        <%= address.getAddressLine() %><br>
                                        <%= address.getCity() %>,
                                        <%= address.getState() %> -
                                        <%= address.getPincode() %>
                                    </span>

                                </span>

                            </label>

                        <% } %>

                    </div>

                    <a href="<%= contextPath %>/addresses"
                       class="manage-address-link">
                        + Manage or add addresses
                    </a>

                <% } %>

            </section>

            <!-- PAYMENT METHOD -->

            <section class="checkout-card">

                <div class="section-heading">
                    <span class="step-number">02</span>

                    <div>
                        <h2>Payment Method</h2>
                        <p>Choose how you want to pay.</p>
                    </div>
                </div>

                <div class="payment-options">

                    <label class="payment-option">
                        <input type="radio"
                               name="paymentMethod"
                               value="COD"
                               checked>

                        <span class="payment-symbol">₹</span>

                        <span class="payment-text">
                            <strong>Cash on Delivery</strong>
                            <small>Pay when your order arrives</small>
                        </span>
                    </label>

                    <label class="payment-option">
                        <input type="radio"
                               name="paymentMethod"
                               value="UPI">

                        <span class="payment-symbol">↗</span>

                        <span class="payment-text">
                            <strong>UPI</strong>
                            <small>Online UPI payment</small>
                        </span>
                    </label>

                    <label class="payment-option">
                        <input type="radio"
                               name="paymentMethod"
                               value="CARD">

                        <span class="payment-symbol">▣</span>

                        <span class="payment-text">
                            <strong>Credit / Debit Card</strong>
                            <small>Pay using your bank card</small>
                        </span>
                    </label>

                </div>

                <p class="payment-note">
                    UPI and card payments are currently recorded as
                    pending. No actual online transaction is processed.
                </p>

            </section>

        </div>

        <!-- ORDER SUMMARY -->

        <aside class="checkout-right">

            <section class="summary-card">

                <h2>Order Summary</h2>

                <p class="items-count">
                    <%= cartItems.size() %> item(s) in your order
                </p>

                <div class="summary-products">

                    <% for (CartItem item : cartItems) {

                        Product product =
                            productMap.get(item.getCartItemId());

                        if (product == null) {
                            continue;
                        }

                        String imageUrl = product.getImageUrl();

                    %>

                        <div class="summary-product">

                            <div class="product-image">

                                <% if (imageUrl != null
                                      && !imageUrl.trim().isEmpty()) { %>

                                    <img
                                        src="<%= imageUrl %>"
                                        alt="<%= product.getProductName() %>"
                                        onerror="this.style.display='none'; this.nextElementSibling.style.display='flex';">

                                <% } %>

                                <div class="image-fallback">
                                    F
                                </div>

                            </div>

                            <div class="product-information">

                                <h3>
                                    <%= product.getProductName() %>
                                </h3>

                                <p>
                                    Quantity: <%= item.getQuantity() %>
                                </p>

                                <p>
                                    Price: ₹<%= product.getPrice() %>
                                </p>

                            </div>

                        </div>

                    <% } %>

                </div>

                <div class="price-breakdown">

                    <div class="price-row">
                        <span>Subtotal</span>
                        <span>₹<%= totalAmount %></span>
                    </div>

                    <div class="price-row">
                        <span>Delivery</span>
                        <span class="free-delivery">FREE</span>
                    </div>

                </div>

                <div class="total-row">
                    <span>Total Amount</span>
                    <strong>₹<%= totalAmount %></strong>
                </div>

                <button type="submit"
                        class="place-order-btn"
                        <%= canPlaceOrder ? "" : "disabled" %>>

                    Place Order
                    <span>→</span>

                </button>

                <% if (addresses.isEmpty()) { %>
                    <p class="button-help">
                        Add a delivery address to place your order.
                    </p>
                <% } %>

                <div class="secure-message">
                    <span>🔒</span>
                    Your order details are securely submitted.
                </div>

                <a href="<%= contextPath %>/cart"
                   class="edit-cart-link">
                    Edit Cart
                </a>

            </section>

        </aside>

    </form>

    <% } %>

</main>

<footer class="site-footer">
    <p>© 2026 FASHINE. All Rights Reserved.</p>
</footer>

</body>
</html>