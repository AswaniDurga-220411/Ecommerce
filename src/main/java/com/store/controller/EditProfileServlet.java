
package com.store.controller;

import java.io.IOException;
import java.sql.SQLException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import com.store.dao.impl.UserDAOImpl;
import com.store.model.User;

@WebServlet("/edit-profile")
public class EditProfileServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private UserDAOImpl userDAO;

    @Override
    public void init() {
        userDAO = new UserDAOImpl();
    }

    // Display Edit Profile page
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

            User user = userDAO.getUserById(userId);

            if (user == null) {
                response.sendRedirect(request.getContextPath() + "/login");
                return;
            }

            request.setAttribute("user", user);

            request.getRequestDispatcher(
                "/WEB-INF/views/edit-profile.jsp"
            ).forward(request, response);

        } catch (SQLException e) {
            throw new ServletException("Unable to load profile details", e);
        }
    }

    // Update profile details
    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        if (session == null || session.getAttribute("userId") == null) {
            response.sendRedirect(request.getContextPath() + "/login");
            return;
        }

        try {
            int userId = (Integer) session.getAttribute("userId");

            String fullName = request.getParameter("fullName");
            String email = request.getParameter("email");
            String phone = request.getParameter("phone");

            if (fullName == null || email == null || phone == null
                    || fullName.trim().isEmpty()
                    || email.trim().isEmpty()
                    || phone.trim().isEmpty()) {

                request.setAttribute("error", "All fields are required.");
                request.setAttribute("user", userDAO.getUserById(userId));

                request.getRequestDispatcher(
                    "/WEB-INF/views/edit-profile.jsp"
                ).forward(request, response);

                return;
            }

            fullName = fullName.trim();
            email = email.trim();
            phone = phone.trim();

            if (!email.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$")) {
                request.setAttribute("error", "Enter a valid email address.");
                request.setAttribute("user", userDAO.getUserById(userId));

                request.getRequestDispatcher(
                    "/WEB-INF/views/edit-profile.jsp"
                ).forward(request, response);

                return;
            }

            if (!phone.matches("[0-9]{10}")) {
                request.setAttribute("error", "Enter a valid 10-digit phone number.");
                request.setAttribute("user", userDAO.getUserById(userId));

                request.getRequestDispatcher(
                    "/WEB-INF/views/edit-profile.jsp"
                ).forward(request, response);

                return;
            }

            // Check whether the email belongs to another user
            User existingUser = userDAO.getUserByEmail(email);

            if (existingUser != null && existingUser.getUserId() != userId) {
                request.setAttribute("error", "This email is already registered.");
                request.setAttribute("user", userDAO.getUserById(userId));

                request.getRequestDispatcher(
                    "/WEB-INF/views/edit-profile.jsp"
                ).forward(request, response);

                return;
            }

            User user = userDAO.getUserById(userId);

            if (user == null) {
                response.sendRedirect(request.getContextPath() + "/login");
                return;
            }

            user.setFullName(fullName);
            user.setEmail(email);
            user.setPhone(phone);

            boolean updated = userDAO.updateUser(user);

            if (updated) {
                // Refresh the session user details
                session.setAttribute("loggedInUser", user);
                session.setAttribute("userName", user.getFullName());

                response.sendRedirect(
                    request.getContextPath() + "/profile?updated=1"
                );
            } else {
                request.setAttribute("error", "Unable to update profile.");
                request.setAttribute("user", user);

                request.getRequestDispatcher(
                    "/WEB-INF/views/edit-profile.jsp"
                ).forward(request, response);
            }

        } catch (SQLException e) {
            throw new ServletException("Unable to update profile", e);
        }
    }
}
