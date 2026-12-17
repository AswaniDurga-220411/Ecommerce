
package com.store.controller;

import java.io.IOException;
import java.sql.SQLException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import com.store.dao.impl.CartDAOImpl;
import com.store.dao.impl.CartItemDAOImpl;
import com.store.dao.impl.ProductDAOImpl;

import com.store.model.Cart;
import com.store.model.CartItem;
import com.store.model.Product;

@WebServlet("/cart")
public class CartServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private CartDAOImpl cartDAO;
    private CartItemDAOImpl cartItemDAO;
    private ProductDAOImpl productDAO;

    @Override
    public void init() throws ServletException {

        cartDAO = new CartDAOImpl();
        cartItemDAO = new CartItemDAOImpl();
        productDAO = new ProductDAOImpl();
    }

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        // Check whether customer is logged in
        if (session == null || session.getAttribute("userId") == null) {

            response.sendRedirect(
                request.getContextPath() + "/login"
            );

            return;
        }

        try {

            int userId = (Integer) session.getAttribute("userId");

            // Get customer's cart
            Cart cart = cartDAO.getCartByUserId(userId);

            // Create cart if it does not exist
            if (cart == null) {

                Cart newCart = new Cart();
                newCart.setUserId(userId);

                cartDAO.createCart(newCart);

                cart = cartDAO.getCartByUserId(userId);
            }

            if (cart == null) {
                throw new ServletException(
                    "Unable to retrieve customer cart."
                );
            }

            // Get cart items
            List<CartItem> cartItems =
                cartItemDAO.getCartItems(cart.getCartId());

            // Retrieve product details separately
            Map<Integer, Product> productMap = new HashMap<>();

            for (CartItem item : cartItems) {

                int productId = item.getProductId();

                Product product =
                    productDAO.getProductById(productId);

                if (product != null) {
                    productMap.put(
                        item.getCartItemId(), product
                    );
                }
            }

            // Get cart item count
            int cartItemCount =
                cartItemDAO.getCartItemCount(cart.getCartId());

            // Pass data to JSP
            request.setAttribute("cart", cart);
            request.setAttribute("cartItems", cartItems);
            request.setAttribute("productMap", productMap);
            request.setAttribute("cartItemCount", cartItemCount);

            // Forward to cart page
            request.getRequestDispatcher(
                "/WEB-INF/views/cart.jsp"
            ).forward(request, response);

        } catch (SQLException e) {

            throw new ServletException(
                "Error retrieving customer cart.", e
            );
        }
    }
}