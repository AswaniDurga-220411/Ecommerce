
package com.store.controller;

import java.io.IOException;
import java.sql.SQLException;

import com.store.dao.impl.ProductDAOImpl;
import com.store.model.Product;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/product-details")
public class ProductDetailsServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private ProductDAOImpl productDAO;

    @Override
    public void init() throws ServletException {
        productDAO = new ProductDAOImpl();
    }

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        String idParameter = request.getParameter("id");

        if (idParameter == null || idParameter.trim().isEmpty()) {
            response.sendError(
                HttpServletResponse.SC_BAD_REQUEST,
                "Product ID is required."
            );
            return;
        }

        try {
            int productId = Integer.parseInt(idParameter);

            if (productId <= 0) {
                response.sendError(
                    HttpServletResponse.SC_BAD_REQUEST,
                    "Invalid product ID."
                );
                return;
            }

            Product product = productDAO.getProductById(productId);

            if (product == null) {
                response.sendError(
                    HttpServletResponse.SC_NOT_FOUND,
                    "Product not found."
                );
                return;
            }

            request.setAttribute("product", product);

            request.getRequestDispatcher(
                "/WEB-INF/views/product-details.jsp"
            ).forward(request, response);

        } catch (NumberFormatException e) {

            response.sendError(
                HttpServletResponse.SC_BAD_REQUEST,
                "Product ID must be a number."
            );

        } catch (SQLException e) {

            throw new ServletException(
                "Unable to retrieve product details.", e
            );
        }
    }
}