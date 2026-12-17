
package com.store.controller;

import java.io.IOException;
import java.math.BigDecimal;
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

import com.store.dao.impl.AddressDAOImpl;
import com.store.dao.impl.CartDAOImpl;
import com.store.dao.impl.CartItemDAOImpl;
import com.store.dao.impl.OrderDAOImpl;
import com.store.dao.impl.OrderItemDAOImpl;
import com.store.dao.impl.PaymentDAOImpl;
import com.store.dao.impl.ProductDAOImpl;

import com.store.model.Address;
import com.store.model.Cart;
import com.store.model.CartItem;
import com.store.model.Order;
import com.store.model.OrderItem;
import com.store.model.Payment;
import com.store.model.Product;

@WebServlet("/place-order")
public class PlaceOrderServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private AddressDAOImpl addressDAO;
    private CartDAOImpl cartDAO;
    private CartItemDAOImpl cartItemDAO;
    private OrderDAOImpl orderDAO;
    private OrderItemDAOImpl orderItemDAO;
    private PaymentDAOImpl paymentDAO;
    private ProductDAOImpl productDAO;

    @Override
    public void init() throws ServletException {

        addressDAO = new AddressDAOImpl();
        cartDAO = new CartDAOImpl();
        cartItemDAO = new CartItemDAOImpl();
        orderDAO = new OrderDAOImpl();
        orderItemDAO = new OrderItemDAOImpl();
        paymentDAO = new PaymentDAOImpl();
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
                    request.getContextPath() + "/login");
            return;
        }

        try {

            int userId = (Integer) session.getAttribute("userId");

            // 1. Validate checkout inputs

            String addressParam = request.getParameter("addressId");
            String paymentMethod = request.getParameter("paymentMethod");

            if (addressParam == null || addressParam.trim().isEmpty()) {
                response.sendError(400, "Please select a delivery address.");
                return;
            }

            int addressId = Integer.parseInt(addressParam);

            if (addressId <= 0) {
                response.sendError(400, "Invalid delivery address.");
                return;
            }

            if (!"COD".equals(paymentMethod)
                    && !"UPI".equals(paymentMethod)
                    && !"CARD".equals(paymentMethod)) {

                response.sendError(400, "Invalid payment method.");
                return;
            }

            // 2. Verify address ownership

            List<Address> addresses =
                    addressDAO.getAddressesByUserId(userId);

            boolean validAddress = false;

            for (Address address : addresses) {

                if (address.getAddressId() == addressId) {
                    validAddress = true;
                    break;
                }
            }

            if (!validAddress) {
                response.sendError(403, "Invalid delivery address.");
                return;
            }

            // 3. Retrieve customer's cart

            Cart cart = cartDAO.getCartByUserId(userId);

            if (cart == null) {
                response.sendRedirect(
                        request.getContextPath() + "/cart");
                return;
            }

            List<CartItem> cartItems =
                    cartItemDAO.getCartItems(cart.getCartId());

            if (cartItems == null || cartItems.isEmpty()) {
                response.sendRedirect(
                        request.getContextPath() + "/cart");
                return;
            }

            // 4. Validate products and calculate total

            BigDecimal totalAmount = BigDecimal.ZERO;

            Map<Integer, Product> products = new HashMap<>();

            for (CartItem item : cartItems) {

                Product product =
                        productDAO.getProductById(item.getProductId());

                if (product == null) {
                    response.sendError(400, "A product in your cart is unavailable.");
                    return;
                }

                if (item.getQuantity() <= 0
                        || product.getStockQuantity() < item.getQuantity()) {

                    response.sendError(
                            400,
                            "Insufficient stock for " + product.getProductName()
                    );
                    return;
                }

                products.put(item.getProductId(), product);

                BigDecimal itemTotal =
                        product.getPrice().multiply(
                                BigDecimal.valueOf(item.getQuantity())
                        );

                totalAmount = totalAmount.add(itemTotal);
            }

            // 5. Create order

            Order order = new Order(
                    userId,
                    addressId,
                    totalAmount,
                    "PLACED"
            );

            boolean orderCreated = orderDAO.placeOrder(order);

            if (!orderCreated || order.getOrderId() <= 0) {

                throw new ServletException(
                        "Order could not be created. Check OrderDAOImpl."
                );
            }

            int orderId = order.getOrderId();

            System.out.println("Order created successfully. ID: " + orderId);

            // 6. Save order items

            for (CartItem item : cartItems) {

                Product product = products.get(item.getProductId());

                OrderItem orderItem = new OrderItem(
                        orderId,
                        item.getProductId(),
                        item.getQuantity(),
                        product.getPrice()
                );

                boolean itemSaved =
                        orderItemDAO.addOrderItem(orderItem);

                if (!itemSaved) {

                    throw new ServletException(
                            "Unable to save order items for order: " + orderId
                    );
                }
            }

            // 7. Save payment information

            Payment payment = new Payment(
                    orderId,
                    paymentMethod,
                    "PENDING",
                    null
            );

            boolean paymentSaved = paymentDAO.savePayment(payment);

            if (!paymentSaved) {

                throw new ServletException(
                        "Unable to save payment information for order: " + orderId
                );
            }

            // 8. Clear cart after successful order creation

            cartItemDAO.clearCart(cart.getCartId());

            // 9. Redirect to order success page

            response.sendRedirect(
                    request.getContextPath()
                    + "/order-success?id=" + orderId
            );

        } catch (NumberFormatException e) {

            response.sendError(
                    HttpServletResponse.SC_BAD_REQUEST,
                    "Invalid address ID."
            );

        } catch (SQLException e) {

            getServletContext().log(
                    "Database error while placing order.", e
            );

            throw new ServletException(
                    "Database error while placing your order.", e
            );
        }
    }
}