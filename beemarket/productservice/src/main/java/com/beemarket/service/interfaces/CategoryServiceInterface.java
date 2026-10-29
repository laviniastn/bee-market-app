package com.beemarket.service.interfaces;

import com.beemarket.exceptions.types.DataNotFoundException;
import com.beemarket.model.jpa.Category;

import java.util.List;

public interface CategoryServiceInterface {

    List<Category> findAll();
    Category createCategory(Category category);

    Category findByName(String name) throws DataNotFoundException;

    void deleteCategoryById(Integer id) throws DataNotFoundException;

    void deleteCategoryByName(String name) throws DataNotFoundException;

    Category updateCategory(Category updateCategory) throws DataNotFoundException;
}
