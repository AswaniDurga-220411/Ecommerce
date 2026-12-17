
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8" %>

<!DOCTYPE html>
<html lang="en">

<head>

    <meta charset="UTF-8">

    <meta name="viewport"
        content="width=device-width, initial-scale=1.0">

    <title>Fashion Store | Home</title>

    <link rel="stylesheet"
        href="${pageContext.request.contextPath}/assets/css/home.css">

</head>

<body>

    <!-- HEADER -->

    <header class="header">

        <div class="logo">
            Fashion<span>Store</span>
        </div>

        <form class="search-box"
            action="${pageContext.request.contextPath}/products"
            method="get">

            <input type="text"
                name="keyword"
                placeholder="Search dresses, shoes, accessories..."
                aria-label="Search products">

            <button type="submit">Search</button>

        </form>

        <nav class="header-nav">

            <a href="${pageContext.request.contextPath}/home">
                Home
            </a>

            <a href="${pageContext.request.contextPath}/orders">
                My Orders
            </a>

            <a href="${pageContext.request.contextPath}/cart">
                Cart
            </a>

            <a href="${pageContext.request.contextPath}/login">
                Login
            </a>

            <a href="${pageContext.request.contextPath}/register"
                class="register-btn">
                Register
            </a>

        </nav>

    </header>

    <!-- HERO SECTION -->

    <section class="hero">

        <div class="hero-content">

            <p class="hero-label">NEW COLLECTION</p>

            <h1>
                Discover Your
                <br>
                Perfect Style
            </h1>

            <p>
                Explore the latest fashion trends and find
                something that matches your style.
            </p>

            <a href="#products" class="shop-btn">
                Explore Collection
            </a>

        </div>

        <div class="hero-image">

            <img
                src="${pageContext.request.contextPath}/assets/images/hero-fashion.jpg"
                alt="Fashion collection">

        </div>

    </section>

    <!-- CATEGORY SECTION -->

    <section class="category-section">

        <div class="section-heading">

            <p class="section-label">EXPLORE</p>

            <h2>Shop by Category</h2>

        </div>

        <div class="category-list">

            <div class="category-card">
                <span>Dresses</span>
                <span class="category-arrow">↗</span>
            </div>

            <div class="category-card">
                <span>Shoes</span>
                <span class="category-arrow">↗</span>
            </div>

            <div class="category-card">
                <span>Accessories</span>
                <span class="category-arrow">↗</span>
            </div>

        </div>

    </section>

    <!-- MAIN SHOPPING SECTION -->

    <main class="shopping-section" id="products">

        <!-- FILTER SIDEBAR -->

        <aside class="filter-sidebar">

            <h3>Filters</h3>

            <form action="${pageContext.request.contextPath}/products"
                method="get">

                <div class="filter-group">

                    <h4>Price Range</h4>

                    <label for="minPrice">
                        Minimum Price
                    </label>

                    <input type="number"
                        id="minPrice"
                        name="minPrice"
                        min="0"
                        placeholder="0">

                    <label for="maxPrice">
                        Maximum Price
                    </label>

                    <input type="number"
                        id="maxPrice"
                        name="maxPrice"
                        min="0"
                        placeholder="5000">

                </div>

                <button type="submit" class="filter-btn">
                    Apply Filters
                </button>

            </form>

        </aside>

        <!-- PRODUCT SECTION -->

        <section class="product-section">

            <div class="product-heading">

                <div>

                    <p class="section-label">
                        OUR COLLECTION
                    </p>

                    <h2>Featured Products</h2>

                </div>

            </div>

            <!-- TEMPORARY PRODUCT CARDS -->

            <div class="product-grid">

                <article class="product-card">

                    <div class="product-image">

                        <img
                            src="${pageContext.request.contextPath}/assets/images/product1.jpg"
                            alt="Floral Dress">

                    </div>

                    <div class="product-info">

                        <h3>Floral Dress</h3>

                        <p class="product-price">₹899</p>

                        <p class="stock-status">In Stock</p>

                        <a href="${pageContext.request.contextPath}/product-details?id=1"
                            class="view-product-btn">
                            View Product
                        </a>

                    </div>

                </article>

                <article class="product-card">

                    <div class="product-image">

                        <img
                            src="${pageContext.request.contextPath}/assets/images/product2.jpg"
                            alt="Casual Dress">

                    </div>

                    <div class="product-info">

                        <h3>Casual Dress</h3>

                        <p class="product-price">₹699</p>

                        <p class="stock-status">In Stock</p>

                        <a href="${pageContext.request.contextPath}/product-details?id=2"
                            class="view-product-btn">
                            View Product
                        </a>

                    </div>

                </article>

                <article class="product-card">

                    <div class="product-image">

                        <img
                            src="${pageContext.request.contextPath}/assets/images/product3.jpg"
                            alt="Sneakers">

                    </div>

                    <div class="product-info">

                        <h3>Sneakers</h3>

                        <p class="product-price">₹1499</p>

                        <p class="stock-status">In Stock</p>

                        <a href="${pageContext.request.contextPath}/product-details?id=3"
                            class="view-product-btn">
                            View Product
                        </a>

                    </div>

                </article>

                <article class="product-card">

                    <div class="product-image">

                        <img
                            src="${pageContext.request.contextPath}/assets/images/product4.jpg"
                            alt="Handbag">

                    </div>

                    <div class="product-info">

                        <h3>Handbag</h3>

                        <p class="product-price">₹1199</p>

                        <p class="stock-status">In Stock</p>

                        <a href="${pageContext.request.contextPath}/product-details?id=4"
                            class="view-product-btn">
                            View Product
                        </a>

                    </div>

                </article>

            </div>

        </section>

    </main>

    <!-- FOOTER -->

    <footer class="footer">

        <div class="footer-logo">
            Fashion<span>Store</span>
        </div>

        <p>Your style, your choice, your fashion.</p>

        <div class="footer-links">

            <a href="${pageContext.request.contextPath}/home">
                Home
            </a>

            <a href="${pageContext.request.contextPath}/contact">
                Contact Us
            </a>

        </div>

        <p class="copyright">
            &copy; 2026 Fashion Store. All rights reserved.
        </p>

    </footer>

</body>

</html>