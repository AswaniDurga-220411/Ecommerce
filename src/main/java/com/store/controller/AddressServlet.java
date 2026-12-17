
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

import com.store.dao.impl.AddressDAOImpl;
import com.store.model.Address;

@WebServlet("/addresses")
public class AddressServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private AddressDAOImpl addressDAO;

    @Override
    public void init() throws ServletException {
        addressDAO = new AddressDAOImpl();
    }

    // Display addresses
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
            List<Address> addresses =
                    addressDAO.getAddressesByUserId(userId);

            request.setAttribute("addresses", addresses);

            request.getRequestDispatcher(
                    "/WEB-INF/views/addresses.jsp"
            ).forward(request, response);

        } catch (SQLException e) {
            throw new ServletException("Unable to retrieve addresses.", e);
        }
    }

    // Add, set default, and delete addresses
    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        if (session == null || session.getAttribute("userId") == null) {
            response.sendRedirect(request.getContextPath() + "/login");
            return;
        }

        int userId = (Integer) session.getAttribute("userId");

        String action = request.getParameter("action");

        try {

            if ("add".equals(action)) {

                String fullName = request.getParameter("fullName");
                String phone = request.getParameter("phone");
                String addressLine = request.getParameter("addressLine");
                String city = request.getParameter("city");
                String state = request.getParameter("state");
                String pincode = request.getParameter("pincode");

                if (isBlank(fullName) || isBlank(phone)
                        || isBlank(addressLine) || isBlank(city)
                        || isBlank(state) || isBlank(pincode)) {

                    response.sendRedirect(
                            request.getContextPath()
                            + "/addresses?error=empty"
                    );
                    return;
                }

                if (!phone.matches("[0-9]{10}")
                        || !pincode.matches("[0-9]{6}")) {

                    response.sendRedirect(
                            request.getContextPath()
                            + "/addresses?error=invalid"
                    );
                    return;
                }

                List<Address> existingAddresses =
                        addressDAO.getAddressesByUserId(userId);

                boolean makeDefault = existingAddresses.isEmpty();

                Address address = new Address(
                        userId,
                        fullName.trim(),
                        phone.trim(),
                        addressLine.trim(),
                        city.trim(),
                        state.trim(),
                        pincode.trim(),
                        makeDefault
                );

                addressDAO.addAddress(address);

            } else if ("default".equals(action)) {

                int addressId = Integer.parseInt(
                        request.getParameter("addressId")
                );

                Address address = addressDAO.getAddressById(addressId);

                if (address != null && address.getUserId() == userId) {
                    addressDAO.setDefaultAddress(addressId, userId);
                }

            } else if ("delete".equals(action)) {

                int addressId = Integer.parseInt(
                        request.getParameter("addressId")
                );

                Address address = addressDAO.getAddressById(addressId);

                if (address != null && address.getUserId() == userId) {
                    addressDAO.deleteAddress(addressId);
                }
            }

            response.sendRedirect(request.getContextPath() + "/addresses");

        } catch (NumberFormatException e) {
            response.sendError(
                    HttpServletResponse.SC_BAD_REQUEST,
                    "Invalid address ID."
            );

        } catch (SQLException e) {
            throw new ServletException("Unable to process address request.", e);
        }
    }

    private boolean isBlank(String value) {
        return value == null || value.trim().isEmpty();
    }
}