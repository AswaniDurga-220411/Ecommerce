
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

import com.store.dao.impl.OrderDAOImpl;
import com.store.dao.impl.OrderItemDAOImpl;
import com.store.dao.impl.PaymentDAOImpl;
import com.store.dao.impl.AddressDAOImpl;
import com.store.dao.impl.ProductDAOImpl;

import com.store.model.Order;
import com.store.model.OrderItem;
import com.store.model.Payment;
import com.store.model.Address;
import com.store.model.Product;

@WebServlet("/order-details")
public class OrderDetailsServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private OrderDAOImpl orderDAO;
    private OrderItemDAOImpl orderItemDAO;
    private PaymentDAOImpl paymentDAO;
    private AddressDAOImpl addressDAO;
    private ProductDAOImpl productDAO;

    @Override
    public void init() {

        orderDAO = new OrderDAOImpl();
        orderItemDAO = new OrderItemDAOImpl();
        paymentDAO = new PaymentDAOImpl();
        addressDAO = new AddressDAOImpl();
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

        try {

            int userId = (Integer) session.getAttribute("userId");

            String orderIdValue = request.getParameter("id");

            if (orderIdValue == null || orderIdValue.trim().isEmpty()) {
                response.sendError(HttpServletResponse.SC_BAD_REQUEST,
                        "Order ID is required.");
                return;
            }

            int orderId = Integer.parseInt(orderIdValue);

            // Get the selected order
            Order order = orderDAO.getOrderById(orderId);

            // Verify that this order belongs to the logged-in customer
            if (order == null || order.getUserId() != userId) {
                response.sendError(HttpServletResponse.SC_NOT_FOUND,
                        "Order not found.");
                return;
            }

            // Get all products in this order
            List<OrderItem> orderItems =
                    orderItemDAO.getOrderItemsByOrderId(orderId);

            // Get product details for each order item
            Map<Integer, Product> productMap = new HashMap<>();

            for (OrderItem item : orderItems) {

                Product product =
                        productDAO.getProductById(item.getProductId());

                if (product != null) {
                    productMap.put(item.getProductId(), product);
                }
            }

            // Get delivery address
            Address address =
                    addressDAO.getAddressById(order.getAddressId());

            if (address == null || address.getUserId() != userId) {
                response.sendError(HttpServletResponse.SC_NOT_FOUND,
                        "Delivery address not found.");
                return;
            }

            // Get payment information
            Payment payment =
                    paymentDAO.getPaymentByOrderId(orderId);

            request.setAttribute("order", order);
            request.setAttribute("orderItems", orderItems);
            request.setAttribute("productMap", productMap);
            request.setAttribute("address", address);
            request.setAttribute("payment", payment);

            // Display Order Details page
            request.getRequestDispatcher(
                    "/WEB-INF/views/order-details.jsp"
            ).forward(request, response);

        } catch (NumberFormatException e) {

            response.sendError(HttpServletResponse.SC_BAD_REQUEST,
                    "Invalid Order ID.");

        } catch (SQLException e) {

            throw new ServletException(
                    "Unable to retrieve order details.", e);
        }
    }
}
