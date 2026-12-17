
package com.store.controller;

import java.io.IOException;
import java.sql.SQLException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import com.store.dao.ProductDAO;
import com.store.dao.CategoryDAO;

import com.store.dao.impl.ProductDAOImpl;
import com.store.dao.impl.CategoryDAOImpl;

@WebServlet("/home")
public class HomeServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private ProductDAO productDAO;
    private CategoryDAO categoryDAO;

    @Override
    public void init() throws ServletException {

        productDAO = new ProductDAOImpl();
        categoryDAO = new CategoryDAOImpl();

    }

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
                         throws ServletException, IOException {

        try {

            // Retrieve all products from database
            request.setAttribute(
                "products",
                productDAO.getAllProducts()
            );

            // Retrieve all categories from database
            request.setAttribute(
                "categories",
                categoryDAO.getAllCategories()
            );

            // Temporary cart count
            request.setAttribute("cartItemCount", 0);

            // Forward request to homepage JSP
            request.getRequestDispatcher(
                "/WEB-INF/views/home.jsp"
            ).forward(request, response);

        } catch (SQLException e) {

            throw new ServletException(
                "Unable to load homepage data.",
                e
            );

        }

    }

}