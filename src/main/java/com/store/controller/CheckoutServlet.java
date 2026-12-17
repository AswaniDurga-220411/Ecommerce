
package com.store.controller;

import java.io.IOException;
import java.math.BigDecimal;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import com.store.dao.impl.AddressDAOImpl;
import com.store.dao.impl.CartDAOImpl;
import com.store.dao.impl.CartItemDAOImpl;
import com.store.dao.impl.ProductDAOImpl;

import com.store.model.Address;
import com.store.model.Cart;
import com.store.model.CartItem;
import com.store.model.Product;

@WebServlet("/checkout")
public class CheckoutServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private AddressDAOImpl addressDAO;
    private CartDAOImpl cartDAO;
    private CartItemDAOImpl cartItemDAO;
    private ProductDAOImpl productDAO;

    @Override
    public void init() throws ServletException {

        addressDAO = new AddressDAOImpl();
        cartDAO = new CartDAOImpl();
        cartItemDAO = new CartItemDAOImpl();
        productDAO = new ProductDAOImpl();
    }

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        if (session == null || session.getAttribute("userId") == null) {
            response.sendRedirect(request.getContextPath() + "/login");
            return;
        }

        int userId = (Integer) session.getAttribute("userId");

        try {

            // 1. Retrieve saved addresses
            List<Address> addresses =
                    addressDAO.getAddressesByUserId(userId);

            // 2. Retrieve user's cart
            Cart cart = cartDAO.getCartByUserId(userId);

            List<CartItem> cartItems = new ArrayList<>();

            Map<Integer, Product> productMap = new HashMap<>();

            BigDecimal totalAmount = BigDecimal.ZERO;

            // 3. Retrieve cart items and product details
            if (cart != null) {

                cartItems = cartItemDAO.getCartItems(cart.getCartId());

                for (CartItem item : cartItems) {

                    Product product =
                            productDAO.getProductById(item.getProductId());

                    if (product != null) {

                        productMap.put(item.getCartItemId(), product);

                        BigDecimal itemTotal =
                                product.getPrice().multiply(
                                    BigDecimal.valueOf(item.getQuantity())
                                );

                        totalAmount = totalAmount.add(itemTotal);
                    }
                }
            }

            // 4. Pass data to checkout JSP
            request.setAttribute("addresses", addresses);
            request.setAttribute("cart", cart);
            request.setAttribute("cartItems", cartItems);
            request.setAttribute("productMap", productMap);
            request.setAttribute("totalAmount", totalAmount);

            // Debug information
            System.out.println("Checkout user ID: " + userId);
            System.out.println("Addresses found: " + addresses.size());
            System.out.println("Cart items found: " + cartItems.size());

            // 5. Forward to checkout page
            request.getRequestDispatcher(
                    "/WEB-INF/views/checkout.jsp"
            ).forward(request, response);

        } catch (SQLException e) {

            throw new ServletException(
                    "Unable to load checkout details.", e
            );
        }
    }
}