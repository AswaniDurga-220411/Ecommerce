
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ page import="com.store.model.User" %>

<%
    User user = (User) request.getAttribute("user");

    if (user == null) {
        response.sendRedirect(request.getContextPath() + "/login");
        return;
    }
%>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">

    <title>My Profile | FASHINE</title>

    <link rel="stylesheet"
        href="<%= request.getContextPath() %>/assets/css/profile.css">
</head>

<body>

    <header class="profile-header">
        <a href="<%= request.getContextPath() %>/home"
           class="brand">FASHINE</a>

        <nav>
            <a href="<%= request.getContextPath() %>/home">Home</a>
            <a href="<%= request.getContextPath() %>/products">Shop</a>
            <a href="<%= request.getContextPath() %>/cart">Cart</a>
            <a href="<%= request.getContextPath() %>/orders">My Orders</a>
        </nav>
    </header>

    <main class="profile-container">

        <div class="profile-heading">
            <h1>My Account</h1>
            <p>Manage your personal information and account details.</p>
        </div>

        <section class="profile-card">

            <div class="profile-banner">
                <div class="profile-avatar">
                    <%= user.getFullName() != null
                        && !user.getFullName().trim().isEmpty()
                        ? user.getFullName().trim().substring(0, 1).toUpperCase()
                        : "U" %>
                </div>

                <div class="profile-user">
                    <h2><%= user.getFullName() %></h2>
                    <p><%= user.getEmail() %></p>
                </div>
            </div>

            <div class="profile-content">

                <div class="section-heading">
                    <h3>Personal Information</h3>

                    <a href="<%= request.getContextPath() %>/edit-profile"
                       class="edit-btn">
                        Edit Profile
                    </a>
                </div>

                <div class="profile-info">

                    <div class="info-item">
                        <span>Full Name</span>
                        <strong><%= user.getFullName() %></strong>
                    </div>

                    <div class="info-item">
                        <span>Email Address</span>
                        <strong><%= user.getEmail() %></strong>
                    </div>

                    <div class="info-item">
                        <span>Phone Number</span>
                        <strong>
                            <%= user.getPhone() != null
                                && !user.getPhone().trim().isEmpty()
                                ? user.getPhone() : "Not provided" %>
                        </strong>
                    </div>

                    <div class="info-item">
                        <span>Customer ID</span>
                        <strong>#<%= user.getUserId() %></strong>
                    </div>

                    <div class="info-item">
                        <span>Account Created</span>
                        <strong>
                            <%= user.getCreatedAt() != null
                                ? user.getCreatedAt() : "Not available" %>
                        </strong>
                    </div>

                </div>

            </div>

        </section>

        <section class="account-links">

            <a href="<%= request.getContextPath() %>/orders"
               class="account-link">
                <span class="link-icon">&#128230;</span>
                <span>
                    <strong>My Orders</strong>
                    <small>View your previous and current orders</small>
                </span>
                <span class="arrow">&#8250;</span>
            </a>

            <a href="<%= request.getContextPath() %>/addresses"
               class="account-link">
                <span class="link-icon">&#128205;</span>
                <span>
                    <strong>My Addresses</strong>
                    <small>Manage your delivery addresses</small>
                </span>
                <span class="arrow">&#8250;</span>
            </a>

        </section>

    </main>

</body>
</html>