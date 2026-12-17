
package com.store.controller;

import java.io.IOException;
import java.sql.SQLException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import com.store.dao.impl.OrderDAOImpl;
import com.store.model.Order;

@WebServlet("/order-success")
public class OrderSuccessServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private OrderDAOImpl orderDAO;

    @Override
    public void init() throws ServletException {
        orderDAO = new OrderDAOImpl();
    }

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        // Check whether the user is logged in
        HttpSession session = request.getSession(false);

        if (session == null || session.getAttribute("userId") == null) {
            response.sendRedirect(request.getContextPath() + "/login");
            return;
        }

        try {

            int userId = (Integer) session.getAttribute("userId");

            // Get order ID from URL
            String orderIdParam = request.getParameter("id");

            if (orderIdParam == null || orderIdParam.trim().isEmpty()) {
                response.sendError(
                    HttpServletResponse.SC_BAD_REQUEST,
                    "Order ID is required."
                );
                return;
            }

            int orderId = Integer.parseInt(orderIdParam);

            if (orderId <= 0) {
                response.sendError(
                    HttpServletResponse.SC_BAD_REQUEST,
                    "Invalid order ID."
                );
                return;
            }

            // Retrieve order details
            Order order = orderDAO.getOrderById(orderId);

            // Verify that the order belongs to the logged-in user
            if (order == null || order.getUserId() != userId) {
                response.sendError(
                    HttpServletResponse.SC_NOT_FOUND,
                    "Order not found."
                );
                return;
            }

            // Send order details to JSP
            request.setAttribute("order", order);

            request.getRequestDispatcher(
                "/WEB-INF/views/order-success.jsp"
            ).forward(request, response);

        } catch (NumberFormatException e) {

            response.sendError(
                HttpServletResponse.SC_BAD_REQUEST,
                "Invalid order ID."
            );

        } catch (SQLException e) {

            throw new ServletException(
                "Unable to retrieve order details.", e
            );
        }
    }
}
