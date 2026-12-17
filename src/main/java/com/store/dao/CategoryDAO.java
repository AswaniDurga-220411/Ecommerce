
package com.store.dao;

import java.sql.SQLException;
import java.util.List;
import com.store.model.Category;

public interface CategoryDAO {

    // Add a new category
    boolean addCategory(Category category) throws SQLException;

    // Retrieve all categories
    List<Category> getAllCategories() throws SQLException;

    // Retrieve a category using its ID
    Category getCategoryById(int categoryId) throws SQLException;

    // Update category details
    boolean updateCategory(Category category) throws SQLException;

    // Delete a category
    boolean deleteCategory(int categoryId) throws SQLException;
}
