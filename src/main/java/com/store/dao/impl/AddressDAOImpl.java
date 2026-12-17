
package com.store.dao.impl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.store.dao.AddressDAO;
import com.store.model.Address;
import com.store.util.DBConnection;

public class AddressDAOImpl implements AddressDAO {

    // Add a new delivery address
    @Override
    public boolean addAddress(Address address) throws SQLException {

        String sql = "INSERT INTO addresses "
                   + "(user_id, full_name, phone, address_line, "
                   + "city, state, pincode, is_default) "
                   + "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, address.getUserId());
            ps.setString(2, address.getFullName());
            ps.setString(3, address.getPhone());
            ps.setString(4, address.getAddressLine());
            ps.setString(5, address.getCity());
            ps.setString(6, address.getState());
            ps.setString(7, address.getPincode());
            ps.setBoolean(8, address.isDefault());

            return ps.executeUpdate() > 0;
        }
    }

    // Get all addresses belonging to a customer
    @Override
    public List<Address> getAddressesByUserId(int userId)
            throws SQLException {

        List<Address> addresses = new ArrayList<>();

        String sql = "SELECT * FROM addresses WHERE user_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, userId);

            try (ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {
                    addresses.add(mapResultSetToAddress(rs));
                }
            }
        }

        return addresses;
    }

    // Get a particular address using its ID
    @Override
    public Address getAddressById(int addressId)
            throws SQLException {

        String sql = "SELECT * FROM addresses WHERE address_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, addressId);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {
                    return mapResultSetToAddress(rs);
                }
            }
        }

        return null;
    }

    // Update an existing address
    @Override
    public boolean updateAddress(Address address)
            throws SQLException {

        String sql = "UPDATE addresses SET "
                   + "full_name = ?, phone = ?, address_line = ?, "
                   + "city = ?, state = ?, pincode = ?, is_default = ? "
                   + "WHERE address_id = ? AND user_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, address.getFullName());
            ps.setString(2, address.getPhone());
            ps.setString(3, address.getAddressLine());
            ps.setString(4, address.getCity());
            ps.setString(5, address.getState());
            ps.setString(6, address.getPincode());
            ps.setBoolean(7, address.isDefault());
            ps.setInt(8, address.getAddressId());
            ps.setInt(9, address.getUserId());

            return ps.executeUpdate() > 0;
        }
    }

    // Delete an address
    @Override
    public boolean deleteAddress(int addressId)
            throws SQLException {

        String sql = "DELETE FROM addresses WHERE address_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, addressId);

            return ps.executeUpdate() > 0;
        }
    }

    // Set an address as the customer's default address
    @Override
    public boolean setDefaultAddress(int addressId, int userId)
            throws SQLException {

        String resetSql = "UPDATE addresses SET is_default = FALSE "
                        + "WHERE user_id = ?";

        String setSql = "UPDATE addresses SET is_default = TRUE "
                      + "WHERE address_id = ? AND user_id = ?";

        try (Connection con = DBConnection.getConnection()) {

            try {
                con.setAutoCommit(false);

                // Reset the previous default address
                try (PreparedStatement resetPs =
                         con.prepareStatement(resetSql)) {

                    resetPs.setInt(1, userId);
                    resetPs.executeUpdate();
                }

                // Set the selected address as default
                int rows;

                try (PreparedStatement setPs =
                         con.prepareStatement(setSql)) {

                    setPs.setInt(1, addressId);
                    setPs.setInt(2, userId);

                    rows = setPs.executeUpdate();
                }

                if (rows > 0) {
                    con.commit();
                    return true;
                } else {
                    con.rollback();
                    return false;
                }

            } catch (SQLException e) {
                con.rollback();
                throw e;

            } finally {
                con.setAutoCommit(true);
            }
        }
    }

    // Convert ResultSet into an Address object
    private Address mapResultSetToAddress(ResultSet rs)
            throws SQLException {

        Address address = new Address();

        address.setAddressId(rs.getInt("address_id"));
        address.setUserId(rs.getInt("user_id"));
        address.setFullName(rs.getString("full_name"));
        address.setPhone(rs.getString("phone"));
        address.setAddressLine(rs.getString("address_line"));
        address.setCity(rs.getString("city"));
        address.setState(rs.getString("state"));
        address.setPincode(rs.getString("pincode"));
        address.setDefault(rs.getBoolean("is_default"));

        return address;
    }
}