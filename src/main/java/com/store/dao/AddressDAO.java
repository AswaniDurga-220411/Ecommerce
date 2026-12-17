
package com.store.dao;

import java.sql.SQLException;
import java.util.List;
import com.store.model.Address;

public interface AddressDAO {

    // Add a new delivery address
    boolean addAddress(Address address) throws SQLException;

    // Get all addresses belonging to a customer
    List<Address> getAddressesByUserId(int userId)
            throws SQLException;

    // Get a particular address using its ID
    Address getAddressById(int addressId) throws SQLException;

    // Update an existing address
    boolean updateAddress(Address address) throws SQLException;

    // Delete an address
    boolean deleteAddress(int addressId) throws SQLException;

    // Set an address as the customer's default address
    boolean setDefaultAddress(int addressId, int userId)
            throws SQLException;
}