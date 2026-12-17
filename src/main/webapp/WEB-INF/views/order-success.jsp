
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ page import="com.store.model.Order" %>

<%
    Order order = (Order) request.getAttribute("order");

    if (order == null) {
        response.sendRedirect(request.getContextPath() + "/home");
        return;
    }
%>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Order Successful | FASHINE</title>

    <link rel="stylesheet"
        href="<%= request.getContextPath() %>/assets/css/order-success.css">
</head>

<body>

    <main class="success-page">

        <section class="success-card">

            <div class="success-icon">
                &#10003;
            </div>

            <h1>Order Placed Successfully!</h1>

            <p class="success-message">
                Thank you for shopping with FASHINE.
                Your order has been received successfully.
            </p>

            <div class="status-label">
                <span class="status-dot"></span>
                Order Confirmed
            </div>

            <div class="order-details">

                <h2>Order Summary</h2>

                <div class="detail-row">
                    <span>Order ID</span>
                    <strong>#<%= order.getOrderId() %></strong>
                </div>

                <div class="detail-row">
                    <span>Order Status</span>
                    <strong class="order-status">
                        <%= order.getOrderStatus() %>
                    </strong>
                </div>

                <div class="detail-row">
                    <span>Total Amount</span>
                    <strong class="amount">
                        &#8377;<%= order.getTotalAmount() %>
                    </strong>
                </div>

                <div class="detail-row">
                    <span>Order Date</span>
                    <strong><%= order.getOrderedAt() != null
                        ? order.getOrderedAt() : "Just now" %></strong>
                </div>

            </div>

            <div class="success-actions">

                <a class="primary-btn"
                    href="<%= request.getContextPath() %>/orders">
                    View My Orders
                </a>

                <a class="secondary-btn"
                    href="<%= request.getContextPath() %>/products">
                    Continue Shopping
                </a>

            </div>

            <p class="footer-note">
                Thank you for choosing FASHINE!
            </p>

        </section>

    </main>

</body>
</html>