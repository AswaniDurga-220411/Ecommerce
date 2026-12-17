
package com.store.controller;

import java.io.IOException;
import java.sql.SQLException;

import com.store.dao.impl.UserDAOImpl;
import com.store.model.User;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private UserDAOImpl userDAO;

    @Override
    public void init() throws ServletException {
        userDAO = new UserDAOImpl();
    }

    // Display login page
    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        if ("1".equals(request.getParameter("registered"))) {
            request.setAttribute(
                    "successMessage",
                    "Registration successful! Please login."
            );
        }

        request.getRequestDispatcher(
                "/WEB-INF/views/login.jsp"
        ).forward(request, response);
    }

    // Process login form
    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");

        String email = request.getParameter("email");
        String password = request.getParameter("password");

        // Validate empty fields
        if (email == null || password == null ||
            email.trim().isEmpty() || password.isEmpty()) {

            request.setAttribute(
                    "errorMessage",
                    "Please enter your email and password."
            );

            request.getRequestDispatcher(
                    "/WEB-INF/views/login.jsp"
            ).forward(request, response);

            return;
        }

        try {

            // Find customer using email
            User user = userDAO.getUserByEmail(email.trim());

            // Verify customer credentials
            if (user != null &&
                user.getPassword().equals(password)) {

                // Create session
                HttpSession session = request.getSession();

                // Store logged-in customer
                user.setPassword(null);

                session.setAttribute("loggedInUser", user);
                session.setAttribute("userId", user.getUserId());
                session.setAttribute("userName", user.getFullName());

                // Redirect to homepage
                response.sendRedirect(
                        request.getContextPath() + "/home"
                );

            } else {

                request.setAttribute(
                        "errorMessage",
                        "Invalid email or password."
                );

                request.getRequestDispatcher(
                        "/WEB-INF/views/login.jsp"
                ).forward(request, response);
            }

        } catch (SQLException e) {

            e.printStackTrace();

            request.setAttribute(
                    "errorMessage",
                    "Unable to process login. Please try again."
            );

            request.getRequestDispatcher(
                    "/WEB-INF/views/login.jsp"
            ).forward(request, response);
        }
    }
}
