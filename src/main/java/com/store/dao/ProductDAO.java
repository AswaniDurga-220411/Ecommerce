
package com.store.dao;

import java.sql.SQLException;
import java.util.List;
import com.store.model.Product;

public interface ProductDAO {

    // Add a new product
    boolean addProduct(Product product) throws SQLException;

    // Retrieve all products
    List<Product> getAllProducts() throws SQLException;

    // Retrieve a product using its ID
    Product getProductById(int productId) throws SQLException;

    // Retrieve products belonging to a category
    List<Product> getProductsByCategory(int categoryId)
            throws SQLException;

    // Search products using their names
    List<Product> searchProducts(String keyword)
            throws SQLException;

    // Update product details
    boolean updateProduct(Product product) throws SQLException;

    // Delete a product
    boolean deleteProduct(int productId) throws SQLException;

    // Check available stock
    int getAvailableStock(int productId) throws SQLException;
    
    
}
