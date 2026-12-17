
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<%@ page import="java.util.List" %>
<%@ page import="java.util.Map" %>
<%@ page import="java.math.BigDecimal" %>

<%@ page import="com.store.model.CartItem" %>
<%@ page import="com.store.model.Product" %>
<%@ page import="com.store.model.Address" %>

<%
    List<CartItem> cartItems =
        (List<CartItem>) request.getAttribute("cartItems");

    Map<Integer, Product> productMap =
        (Map<Integer, Product>) request.getAttribute("productMap");

    List<Address> addresses =
        (List<Address>) request.getAttribute("addresses");

    BigDecimal totalAmount =
        (BigDecimal) request.getAttribute("totalAmount");

    if (totalAmount == null) {
        totalAmount = BigDecimal.ZERO;
    }

    String contextPath = request.getContextPath();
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

<header class="checkout-header">
    <a href="<%= contextPath %>/home" class="logo">FASHINE</a>

    <nav>
        <a href="<%= contextPath %>/home">Home</a>
        <a href="<%= contextPath %>/products">Continue Shopping</a>
        <a href="<%= contextPath %>/cart">Back to Cart</a>
    </nav>
</header>

<main class="checkout-container">

    <h1>Checkout</h1>
    <p class="subtitle">Complete your order securely.</p>

    <form action="<%= contextPath %>/place-order"
          method="post">

        <section class="checkout-section">

            <h2>1. Delivery Address</h2>

            <% if (addresses != null && !addresses.isEmpty()) { %>

                <div class="address-list">

                    <% for (Address address : addresses) { %>

                        <label class="address-card">

                            <input type="radio"
                                   name="addressId"
                                   value="<%= address.getAddressId() %>"
                                   <%= address.isDefault() ? "checked" : "" %>
                                   required>

                            <div class="address-details">

                                <h3>
                                    <%= address.getFullName() %>
                                </h3>

                                <p>
                                    <%= address.getPhone() %>
                                </p>

                                <p>
                                    <%= address.getAddressLine() %>
                                </p>

                                <p>
                                    <%= address.getCity() %>,
                                    <%= address.getState() %> -
                                    <%= address.getPincode() %>
                                </p>

                                <% if (address.isDefault()) { %>
                                    <span class="default-label">
                                        Default Address
                                    </span>
                                <% } %>

                            </div>

                        </label>

                    <% } %>

                </div>

                <a href="<%= contextPath %>/addresses"
                   class="add-address-link">
                    + Manage Addresses
                </a>

            <% } else { %>

                <div class="empty-address">
                    <p>You haven't added any delivery address yet.</p>

                    <a href="<%= contextPath %>/addresses">
                        Add Delivery Address
                    </a>
                </div>

            <% } %>

        </section>


        <section class="checkout-section">

            <h2>2. Order Summary</h2>

            <div class="order-items">

                <% if (cartItems != null) {
                    for (CartItem item : cartItems) {

                        Product product =
                            productMap.get(item.getCartItemId());

                        if (product == null) {
                            continue;
                        }

                        BigDecimal itemTotal =
                            product.getPrice().multiply(
                                BigDecimal.valueOf(item.getQuantity())
                            );
                %>

                    <div class="order-item">

                        <img
                            src="<%= contextPath + "/" + product.getImageUrl() %>"
                            alt="<%= product.getProductName() %>">

                        <div class="item-details">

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

                        <strong>
                            ₹<%= itemTotal %>
                        </strong>

                    </div>

                <%  }
                   }
                %>

            </div>

        </section>


        <section class="checkout-section">

            <h2>3. Payment Method</h2>

            <div class="payment-options">

                <label>
                    <input type="radio"
                           name="paymentMethod"
                           value="COD"
                           checked
                           required>
                    Cash on Delivery
                </label>

                <label>
                    <input type="radio"
                           name="paymentMethod"
                           value="UPI"
                           required>
                    UPI
                </label>

                <label>
                    <input type="radio"
                           name="paymentMethod"
                           value="CARD"
                           required>
                    Credit / Debit Card
                </label>

            </div>

        </section>


        <section class="checkout-total">

            <h2>Order Total</h2>

            <div class="total-row">
                <span>Subtotal</span>
                <strong>₹<%= totalAmount %></strong>
            </div>

            <div class="total-row">
                <span>Delivery</span>
                <strong>Free</strong>
            </div>

            <div class="total-row grand-total">
                <span>Total Amount</span>
                <strong>₹<%= totalAmount %></strong>
            </div>

        </section>


        <% if (addresses != null && !addresses.isEmpty()) { %>

            <button type="submit" class="place-order-btn">
                Place Order
            </button>

        <% } else { %>

            <button type="button"
                    class="place-order-btn"
                    disabled>
                Add Address to Continue
            </button>

        <% } %>

    </form>

</main>

</body>
</html>
