
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="java.util.List" %>
<%@ page import="com.store.model.Order" %>

<%
    String contextPath = request.getContextPath();

    List<Order> orders =
        (List<Order>) request.getAttribute("orders");

    if (orders == null) {
        response.sendRedirect(contextPath + "/orders");
        return;
    }
%>

<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">

    <title>My Orders | FASHINE</title>

    <link rel="stylesheet"
          href="<%= contextPath %>/assets/css/orders.css">
</head>

<body>

<header class="header">
    <div class="logo">FASHINE</div>

    <nav>
        <a href="<%= contextPath %>/home">Home</a>
        <a href="<%= contextPath %>/products">Shop</a>
        <a href="<%= contextPath %>/profile">Profile</a>
        <a href="<%= contextPath %>/addresses">Addresses</a>
        <a href="<%= contextPath %>/cart">Cart</a>
    </nav>
</header>

<main class="orders-container">

    <div class="page-heading">
        <h1>My Orders</h1>
        <p>Track and manage your purchases at FASHINE.</p>
    </div>

    <% if (orders.isEmpty()) { %>

        <section class="empty-orders">

            <div class="empty-icon">&#128722;</div>

            <h2>No Orders Yet!</h2>

            <p>
                You haven't placed any orders yet.
                Explore our collection and find something you love.
            </p>

            <a href="<%= contextPath %>/products"
               class="shop-btn">
                Start Shopping
            </a>

        </section>

    <% } else { %>

        <div class="orders-list">

            <% for (Order order : orders) { %>

                <section class="order-card">

                    <div class="order-top">

                        <div>
                            <span class="order-label">Order ID</span>
                            <h3>#<%= order.getOrderId() %></h3>
                        </div>

                        <span class="status-badge">
                            <%= order.getOrderStatus() %>
                        </span>

                    </div>

                    <div class="order-information">

                        <div class="info-item">
                            <span>Order Date</span>
                            <strong>
                                <%= order.getOrderedAt() == null
                                    ? "Not available"
                                    : order.getOrderedAt() %>
                            </strong>
                        </div>

                        <div class="info-item">
                            <span>Total Amount</span>
                            <strong class="amount">
                                &#8377;<%= order.getTotalAmount() %>
                            </strong>
                        </div>

                        <div class="info-item">
                            <span>Order Status</span>
                            <strong>
                                <%= order.getOrderStatus() %>
                            </strong>
                        </div>

                    </div>

                    <div class="order-actions">

                        <a href="<%= contextPath %>/order-details?id=<%= order.getOrderId() %>"
                           class="details-btn">
                            View Order Details
                        </a>

                    </div>

                </section>

            <% } %>

        </div>

    <% } %>

</main>

<footer>
    <p>&copy; 2026 FASHINE. All rights reserved.</p>
</footer>

</body>
</html>
