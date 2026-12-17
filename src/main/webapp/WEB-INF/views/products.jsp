
<%@ page import="java.util.List" %>
<%@ page import="com.store.model.Product" %>

<%
    List<Product> products =
        (List<Product>) request.getAttribute("products");
%>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">

    <title>Our Products | Fashine</title>

    <link rel="stylesheet"
          href="<%= request.getContextPath() %>/assets/css/products.css">
</head>

<body>

    <header class="navbar">
        <div class="logo">FASHINE</div>

        <nav>
            <a href="<%= request.getContextPath() %>/home">Home</a>
            <a href="<%= request.getContextPath() %>/products">Products</a>
            <a href="<%= request.getContextPath() %>/login">Login</a>
        </nav>
    </header>

    <section class="products-section">

        <div class="section-heading">
            <h1>Explore Our Collection</h1>
            <p>Discover styles that match your personality.</p>
        </div>

        <div class="products-container">

            <% if (products != null && !products.isEmpty()) { %>

                <% for (Product product : products) { %>

                    <div class="product-card">

                        <div class="product-image">
                            <img
                                src="<%= request.getContextPath() + "/" + product.getImageUrl() %>"
                                alt="<%= product.getProductName() %>">
                        </div>

                        <div class="product-info">

                            <h3><%= product.getProductName() %></h3>

                            <p class="description">
                                <%= product.getDescription() %>
                            </p>

                            <p class="price">
                                ₹<%= product.getPrice() %>
                            </p>

                            <% if (product.getStockQuantity() > 0) { %>
                                <p class="stock available">
                                    In Stock
                                </p>
                            <% } else { %>
                                <p class="stock unavailable">
                                    Out of Stock
                                </p>
                            <% } %>

                            <a class="view-button"
                               href="<%= request.getContextPath() %>/product-details?id=<%= product.getProductId() %>">
                                View Details
                            </a>

                        </div>
                    </div>

                <% } %>

            <% } else { %>

                <div class="empty-message">
                    <h2>No Products Available</h2>
                    <p>Please check back later.</p>
                </div>

            <% } %>

        </div>
    </section>

</body>
</html>
