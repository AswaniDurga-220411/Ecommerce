
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="java.util.List" %>
<%@ page import="java.util.Map" %>
<%@ page import="com.store.model.Order" %>
<%@ page import="com.store.model.OrderItem" %>
<%@ page import="com.store.model.Product" %>
<%@ page import="com.store.model.Address" %>
<%@ page import="com.store.model.Payment" %>

<%
    String contextPath = request.getContextPath();

    Order order = (Order) request.getAttribute("order");
    List<OrderItem> orderItems =
        (List<OrderItem>) request.getAttribute("orderItems");

    Map<Integer, Product> productMap =
        (Map<Integer, Product>) request.getAttribute("productMap");

    Address address = (Address) request.getAttribute("address");
    Payment payment = (Payment) request.getAttribute("payment");

    if (order == null || address == null || orderItems == null) {
        response.sendRedirect(contextPath + "/orders");
        return;
    }
%>

<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">

    <title>Order Details | FASHINE</title>

    <link rel="stylesheet"
          href="<%= contextPath %>/assets/css/order-details.css">
</head>

<body>

<header class="header">
    <div class="logo">FASHINE</div>

    <nav>
        <a href="<%= contextPath %>/home">Home</a>
        <a href="<%= contextPath %>/products">Shop</a>
        <a href="<%= contextPath %>/profile">Profile</a>
        <a href="<%= contextPath %>/orders">My Orders</a>
        <a href="<%= contextPath %>/cart">Cart</a>
    </nav>
</header>

<main class="details-container">

    <div class="page-heading">
        <h1>Order Details</h1>
        <p>Here is the complete information about your purchase.</p>
    </div>

    <!-- Order summary -->
    <section class="details-card">

        <div class="card-heading">
            <h2>Order Information</h2>

            <span class="status-badge">
                <%= order.getOrderStatus() %>
            </span>
        </div>

        <div class="information-grid">

            <div class="info-item">
                <span>Order ID</span>
                <strong>#<%= order.getOrderId() %></strong>
            </div>

            <div class="info-item">
                <span>Order Date</span>
                <strong>
                    <%= order.getOrderedAt() == null
                        ? "Not available" : order.getOrderedAt() %>
                </strong>
            </div>

            <div class="info-item">
                <span>Total Amount</span>
                <strong class="amount">
                    &#8377;<%= order.getTotalAmount() %>
                </strong>
            </div>

        </div>

    </section>

    <!-- Ordered products -->
    <section class="details-card">

        <h2>Ordered Products</h2>

        <% if (orderItems.isEmpty()) { %>

            <p class="empty-message">
                No products found for this order.
            </p>

        <% } else { %>

            <div class="products-list">

                <% for (OrderItem item : orderItems) {

                    Product product =
                        productMap.get(item.getProductId());
                %>

                    <div class="product-item">

                        <div class="product-image">

                            <% if (product != null
                                    && product.getImageUrl() != null
                                    && !product.getImageUrl().trim().isEmpty()) { %>

                                <img src="<%= contextPath %>/<%= product.getImageUrl() %>"
                                     alt="Product">

                            <% } else { %>

                                <div class="image-placeholder">
                                    F
                                </div>

                            <% } %>

                        </div>

                        <div class="product-info">

                            <h3>
                                <%= product != null
                                    ? product.getProductName()
                                    : "Product no longer available" %>
                            </h3>

                            <p>
                                Quantity:
                                <%= item.getQuantity() %>
                            </p>

                            <p>
                                Price per item:
                                &#8377;<%= item.getPrice() %>
                            </p>

                        </div>

                        <div class="product-total">

                            <span>Subtotal</span>

                            <strong>
                                &#8377;<%= item.getPrice()
                                    .multiply(
                                        java.math.BigDecimal.valueOf(
                                            item.getQuantity()
                                        )
                                    ) %>
                            </strong>

                        </div>

                    </div>

                <% } %>

            </div>

        <% } %>

    </section>

    <!-- Delivery address -->
    <section class="details-card">

        <h2>Delivery Address</h2>

        <div class="address-content">

            <h3><%= address.getFullName() %></h3>

            <p><%= address.getPhone() %></p>

            <p><%= address.getAddressLine() %></p>

            <p>
                <%= address.getCity() %>,
                <%= address.getState() %> -
                <%= address.getPincode() %>
            </p>

        </div>

    </section>

    <!-- Payment information -->
    <section class="details-card">

        <h2>Payment Information</h2>

        <% if (payment != null) { %>

            <div class="information-grid">

                <div class="info-item">
                    <span>Payment Method</span>
                    <strong><%= payment.getPaymentMethod() %></strong>
                </div>

                <div class="info-item">
                    <span>Payment Status</span>
                    <strong><%= payment.getPaymentStatus() %></strong>
                </div>

                <div class="info-item">
                    <span>Transaction ID</span>
                    <strong>
                        <%= payment.getTransactionId() == null
                            || payment.getTransactionId().trim().isEmpty()
                            ? "Not available"
                            : payment.getTransactionId() %>
                    </strong>
                </div>

                <div class="info-item">
                    <span>Paid At</span>
                    <strong>
                        <%= payment.getPaidAt() == null
                            ? "Not paid yet"
                            : payment.getPaidAt() %>
                    </strong>
                </div>

            </div>

        <% } else { %>

            <p class="empty-message">
                Payment information is not available.
            </p>

        <% } %>

    </section>

    <div class="back-action">
        <a href="<%= contextPath %>/orders" class="back-btn">
            Back to My Orders
        </a>
    </div>

</main>

<footer>
    <p>&copy; 2026 FASHINE. All rights reserved.</p>
</footer>

</body>
</html>
