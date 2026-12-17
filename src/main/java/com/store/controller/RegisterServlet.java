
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

@WebServlet("/register")
public class RegisterServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private UserDAOImpl userDAO;

    @Override
    public void init() throws ServletException {
        userDAO = new UserDAOImpl();
    }

    // Display registration page
    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        request.getRequestDispatcher(
                "/WEB-INF/views/register.jsp"
        ).forward(request, response);
    }

    // Process registration form
    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");

        String fullName = request.getParameter("fullName");
        String email = request.getParameter("email");
        String password = request.getParameter("password");
        String phone = request.getParameter("phone");
        String confirmPassword =
                request.getParameter("confirmPassword");

        // Validate empty fields
        if (fullName == null || email == null ||
            password == null || phone == null ||
            confirmPassword == null ||
            fullName.trim().isEmpty() ||
            email.trim().isEmpty() ||
            password.isEmpty() ||
            phone.trim().isEmpty() ||
            confirmPassword.isEmpty()) {

            request.setAttribute(
                    "errorMessage",
                    "Please fill in all the fields."
            );

            doGet(request, response);
            return;
        }

        // Check password confirmation
        if (!password.equals(confirmPassword)) {

            request.setAttribute(
                    "errorMessage",
                    "Passwords do not match."
            );

            doGet(request, response);
            return;
        }

        try {

            // Create User object
            User user = new User(
                    fullName.trim(),
                    email.trim(),
                    password,
                    phone.trim()
            );

            // Save user in database
            boolean registered = userDAO.registerUser(user);

            if (registered) {

                response.sendRedirect(
                        request.getContextPath()
                        + "/login?registered=1"
                );

            } else {

                request.setAttribute(
                        "errorMessage",
                        "Registration failed. Please try again."
                );

                doGet(request, response);
            }

        } catch (SQLException e) {

            e.printStackTrace();

            request.setAttribute(
                    "errorMessage",
                    "Unable to register. This email may already be registered."
            );

            doGet(request, response);
        }
    }
}