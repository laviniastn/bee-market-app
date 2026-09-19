package com.beeproducts.service.interfaces;

import com.beeproducts.exceptions.types.DataNotFoundException;
import com.beeproducts.model.jpa.Category;

import java.util.List;

public interface CategoryServiceInterface {

    List<Category> findAll();
    Category createCategory(Category category);

    Category findByName(String name) throws DataNotFoundException;

    void deleteCategoryById(Integer id) throws DataNotFoundException;

    void deleteCategoryByName(String name) throws DataNotFoundException;

    Category updateCategory(Category updateCategory) throws DataNotFoundException;
}
