
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="com.store.model.Product" %>

<%
    Product product = (Product) request.getAttribute("product");

    if (product == null) {
        response.sendError(HttpServletResponse.SC_NOT_FOUND);
        return;
    }

    String contextPath = request.getContextPath();
%>

<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">

    <title><%= product.getProductName() %> | FASHINE</title>

    <link rel="stylesheet"
          href="<%= contextPath %>/assets/css/product-details.css">
</head>

<body>

<header class="navbar">
    <div class="logo">FASHINE</div>

    <nav>
        <a href="<%= contextPath %>/home">Home</a>
        <a href="<%= contextPath %>/products">Products</a>
        <a href="<%= contextPath %>/login">Login</a>
    </nav>
</header>

<main class="product-details-container">

    <div class="breadcrumb">
        <a href="<%= contextPath %>/home">Home</a>
        <span>/</span>
        <a href="<%= contextPath %>/products">Products</a>
        <span>/</span>
        <span><%= product.getProductName() %></span>
    </div>

    <section class="product-details">

        <div class="product-image">
            <img
                src="<%= contextPath %>/<%= product.getImageUrl() %>"
                alt="<%= product.getProductName() %>">
        </div>

        <div class="product-info">

            <p class="brand-name">FASHINE COLLECTION</p>

            <h1><%= product.getProductName() %></h1>

            <p class="product-price">
                ₹<%= product.getPrice() %>
            </p>

            <div class="description">
                <h3>Product Description</h3>
                <p><%= product.getDescription() %></p>
            </div>

            <div class="stock-info">
                <% if (product.getStockQuantity() > 0) { %>
                    <span class="in-stock">In Stock</span>
                    <p>
                        Available quantity:
                        <%= product.getStockQuantity() %>
                    </p>
                <% } else { %>
                    <span class="out-of-stock">Out of Stock</span>
                <% } %>
            </div>

            <% if (product.getStockQuantity() > 0) { %>

                <form action="<%= contextPath %>/cart/add"
                      method="post"
                      class="cart-form">

                    <input type="hidden"
                           name="productId"
                           value="<%= product.getProductId() %>">

                    <label for="quantity">Quantity</label>

                    <input type="number"
                           id="quantity"
                           name="quantity"
                           value="1"
                           min="1"
                           max="<%= product.getStockQuantity() %>"
                           required>

                    <button type="submit" class="add-cart-btn">
                        Add to Cart
                    </button>

                </form>

            <% } %>

            <a href="<%= contextPath %>/products"
               class="back-link">
                ← Continue Shopping
            </a>

        </div>

    </section>

</main>

</body>
</html>