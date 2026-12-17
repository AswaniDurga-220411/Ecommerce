<%@ page import="java.util.List" %>
<%@ page import="com.store.model.Address" %>

<%
    String contextPath = request.getContextPath();

    List<Address> addresses =
        (List<Address>) request.getAttribute("addresses");

    if (addresses == null) {
        addresses = new java.util.ArrayList<>();
    }

    String error = request.getParameter("error");
%>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">

    <title>My Addresses | FASHINE</title>

    <link rel="stylesheet"
          href="<%= contextPath %>/assets/css/addresses.css">
</head>

<body>

<header class="header">
    <a href="<%= contextPath %>/home" class="logo">FASHINE</a>

    <nav>
        <a href="<%= contextPath %>/home">Home</a>
        <a href="<%= contextPath %>/products">Shop</a>
        <a href="<%= contextPath %>/cart">Cart</a>
        <a href="<%= contextPath %>/profile">My Account</a>
    </nav>
</header>

<main class="container">

    <div class="page-heading">
        <div>
            <h1>My Addresses</h1>
            <p>Manage your delivery addresses</p>
        </div>

        <a href="<%= contextPath %>/home" class="back-link">
            Continue Shopping
        </a>
    </div>

    <% if ("empty".equals(error)) { %>
        <div class="alert error">
            Please fill in all address fields.
        </div>
    <% } else if ("invalid".equals(error)) { %>
        <div class="alert error">
            Enter a valid 10-digit phone number and 6-digit pincode.
        </div>
    <% } %>

    <section class="address-section">

        <h2>Saved Addresses</h2>

        <% if (addresses.isEmpty()) { %>

            <div class="empty-state">
                <h3>No addresses saved yet</h3>
                <p>Add your delivery address below.</p>
            </div>

        <% } else { %>

            <div class="address-grid">

                <% for (Address address : addresses) { %>

                    <div class="address-card">

                        <div class="address-top">
                            <h3><%= address.getFullName() %></h3>

                            <% if (address.isDefault()) { %>
                                <span class="default-badge">
                                    Default
                                </span>
                            <% } %>
                        </div>

                        <p><%= address.getPhone() %></p>

                        <p>
                            <%= address.getAddressLine() %><br>
                            <%= address.getCity() %>,
                            <%= address.getState() %><br>
                            PIN: <%= address.getPincode() %>
                        </p>

                        <div class="address-actions">

                            <% if (!address.isDefault()) { %>

                                <form method="post"
                                      action="<%= contextPath %>/addresses">

                                    <input type="hidden"
                                           name="action"
                                           value="default">

                                    <input type="hidden"
                                           name="addressId"
                                           value="<%= address.getAddressId() %>">

                                    <button type="submit"
                                            class="default-btn">
                                        Set as Default
                                    </button>
                                </form>

                            <% } %>

                            <form method="post"
                                  action="<%= contextPath %>/addresses"
                                  onsubmit="return confirm('Are you sure you want to delete this address?');">

                                <input type="hidden"
                                       name="action"
                                       value="delete">

                                <input type="hidden"
                                       name="addressId"
                                       value="<%= address.getAddressId() %>">

                                <button type="submit"
                                        class="delete-btn">
                                    Delete
                                </button>
                            </form>

                        </div>

                    </div>

                <% } %>

            </div>

        <% } %>

    </section>

    <section class="add-address-section">

        <h2>Add New Address</h2>

        <form action="<%= contextPath %>/addresses"
              method="post"
              class="address-form">

            <input type="hidden" name="action" value="add">

            <div class="form-group">
                <label>Full Name</label>
                <input type="text"
                       name="fullName"
                       placeholder="Enter full name"
                       maxlength="100"
                       required>
            </div>

            <div class="form-group">
                <label>Phone Number</label>
                <input type="tel"
                       name="phone"
                       placeholder="10-digit phone number"
                       pattern="[0-9]{10}"
                       maxlength="10"
                       required>
            </div>

            <div class="form-group full-width">
                <label>Address</label>
                <textarea name="addressLine"
                          placeholder="House number, street, area"
                          maxlength="500"
                          required></textarea>
            </div>

            <div class="form-group">
                <label>City</label>
                <input type="text"
                       name="city"
                       placeholder="Enter city"
                       maxlength="100"
                       required>
            </div>

            <div class="form-group">
                <label>State</label>
                <input type="text"
                       name="state"
                       placeholder="Enter state"
                       maxlength="100"
                       required>
            </div>

            <div class="form-group">
                <label>Pincode</label>
                <input type="text"
                       name="pincode"
                       placeholder="6-digit pincode"
                       pattern="[0-9]{6}"
                       maxlength="6"
                       required>
            </div>

            <button type="submit" class="save-btn">
                Save Address
            </button>

        </form>

    </section>

</main>

<footer class="footer">
    <p>© 2026 FASHINE. All rights reserved.</p>
</footer>

</body>
</html>