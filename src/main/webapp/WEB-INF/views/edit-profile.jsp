
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="com.store.model.User" %>

<%
    User user = (User) request.getAttribute("user");

    if (user == null) {
        response.sendRedirect(request.getContextPath() + "/profile");
        return;
    }

    String error = (String) request.getAttribute("error");
    String contextPath = request.getContextPath();
%>

<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">

    <title>Edit Profile | FASHINE</title>

    <link rel="stylesheet"
          href="<%= contextPath %>/assets/css/edit-profile.css">
</head>

<body>

<header class="header">
    <div class="logo">FASHINE</div>

    <nav>
        <a href="<%= contextPath %>/home">Home</a>
        <a href="<%= contextPath %>/products">Shop</a>
        <a href="<%= contextPath %>/profile">Profile</a>
        <a href="<%= contextPath %>/cart">Cart</a>
    </nav>
</header>

<main class="page-container">

    <div class="page-heading">
        <h1>Edit Your Profile</h1>
        <p>Update your personal information below.</p>
    </div>

    <section class="edit-card">

        <div class="avatar">
            <%= user.getFullName().substring(0, 1).toUpperCase() %>
        </div>

        <h2>Personal Information</h2>

        <% if (error != null) { %>
            <div class="error-message">
                <%= error %>
            </div>
        <% } %>

        <form action="<%= contextPath %>/edit-profile"
              method="post">

            <div class="form-group">
                <label for="fullName">Full Name</label>

                <input type="text"
                       id="fullName"
                       name="fullName"
                       value="<%= user.getFullName() %>"
                       maxlength="100"
                       required>
            </div>

            <div class="form-group">
                <label for="email">Email Address</label>

                <input type="email"
                       id="email"
                       name="email"
                       value="<%= user.getEmail() %>"
                       maxlength="150"
                       required>
            </div>

            <div class="form-group">
                <label for="phone">Phone Number</label>

                <input type="tel"
                       id="phone"
                       name="phone"
                       value="<%= user.getPhone() == null ? "" : user.getPhone() %>"
                       pattern="[0-9]{10}"
                       maxlength="10"
                       required>
            </div>

            <div class="form-actions">
                <button type="submit" class="save-btn">
                    Save Changes
                </button>

                <a href="<%= contextPath %>/profile"
                   class="cancel-btn">
                    Cancel
                </a>
            </div>

        </form>

    </section>

</main>

<footer>
    <p>&copy; 2026 FASHINE. All rights reserved.</p>
</footer>

</body>
</html>