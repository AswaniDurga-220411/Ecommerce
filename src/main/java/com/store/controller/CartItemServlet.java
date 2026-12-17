
package com.store.controller;

import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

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

@WebServlet(urlPatterns = {
    "/cart/add",
    "/cart/update",
    "/cart/remove"
})
public class CartItemServlet extends HttpServlet {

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
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        // Check login
        if (session == null || session.getAttribute("userId") == null) {

            response.sendRedirect(
                request.getContextPath() + "/login"
            );

            return;
        }

        int userId = (Integer) session.getAttribute("userId");

        String action = request.getServletPath();

        try {

            Cart cart = cartDAO.getCartByUserId(userId);

            if (cart == null) {

                if ("/cart/add".equals(action)) {

                    Cart newCart = new Cart();
                    newCart.setUserId(userId);

                    cartDAO.createCart(newCart);

                    cart = cartDAO.getCartByUserId(userId);
                } else {

                    response.sendRedirect(
                        request.getContextPath() + "/cart"
                    );

                    return;
                }
            }

            if (cart == null) {
                throw new ServletException("Unable to retrieve customer cart.");
            }

            if ("/cart/add".equals(action)) {

                addProductToCart(request, cart);

            } else if ("/cart/update".equals(action)) {

                updateCartItem(request, cart);

            } else if ("/cart/remove".equals(action)) {

                removeCartItem(request, cart);
            }

            response.sendRedirect(
                request.getContextPath() + "/cart"
            );

        } catch (NumberFormatException e) {

            response.sendError(
                HttpServletResponse.SC_BAD_REQUEST,
                "Invalid product or cart item information."
            );

        } catch (SQLException e) {

            throw new ServletException(
                "Cart operation failed.", e
            );
        }
    }

    // ADD PRODUCT TO CART
    private void addProductToCart(HttpServletRequest request,
                                  Cart cart)
            throws SQLException, ServletException {

        int productId = Integer.parseInt(
            request.getParameter("productId")
        );

        int quantity = Integer.parseInt(
            request.getParameter("quantity")
        );

        if (quantity <= 0) {
            throw new ServletException("Invalid quantity.");
        }

        Product product = productDAO.getProductById(productId);

        if (product == null) {
            throw new ServletException("Product not found.");
        }

        if (product.getStockQuantity() < quantity) {
            throw new ServletException("Insufficient product stock.");
        }

        // Check existing quantity of this product
        List<CartItem> existingItems =
            cartItemDAO.getCartItems(cart.getCartId());

        int existingQuantity = 0;

        for (CartItem item : existingItems) {

            if (item.getProductId() == productId) {

                existingQuantity = item.getQuantity();
                break;
            }
        }

        if (existingQuantity + quantity > product.getStockQuantity()) {
            throw new ServletException(
                "Requested quantity exceeds available stock."
            );
        }

        CartItem cartItem = new CartItem();

        cartItem.setCartId(cart.getCartId());
        cartItem.setProductId(productId);
        cartItem.setQuantity(quantity);

        cartItemDAO.addCartItem(cartItem);
    }

    // UPDATE CART ITEM QUANTITY
    private void updateCartItem(HttpServletRequest request,
                                Cart cart)
            throws SQLException, ServletException {

        int cartItemId = Integer.parseInt(
            request.getParameter("cartItemId")
        );

        int quantity = Integer.parseInt(
            request.getParameter("quantity")
        );

        if (quantity <= 0) {
            throw new ServletException("Invalid quantity.");
        }

        List<CartItem> items =
            cartItemDAO.getCartItems(cart.getCartId());

        CartItem selectedItem = null;

        for (CartItem item : items) {

            if (item.getCartItemId() == cartItemId) {
                selectedItem = item;
                break;
            }
        }

        if (selectedItem == null) {
            throw new ServletException("Cart item not found.");
        }

        Product product =
            productDAO.getProductById(selectedItem.getProductId());

        if (product == null ||
            quantity > product.getStockQuantity()) {

            throw new ServletException(
                "Requested quantity exceeds available stock."
            );
        }

        cartItemDAO.updateCartItemQuantity(
            cartItemId, quantity
        );
    }

    // REMOVE CART ITEM
    private void removeCartItem(HttpServletRequest request,
                                Cart cart)
            throws SQLException, ServletException {

        int cartItemId = Integer.parseInt(
            request.getParameter("cartItemId")
        );

        List<CartItem> items =
            cartItemDAO.getCartItems(cart.getCartId());

        boolean belongsToCart = false;

        for (CartItem item : items) {

            if (item.getCartItemId() == cartItemId) {
                belongsToCart = true;
                break;
            }
        }

        if (!belongsToCart) {
            throw new ServletException("Cart item not found.");
        }

        cartItemDAO.removeCartItem(cartItemId);
    }
}