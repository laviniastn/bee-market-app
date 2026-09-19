package com.beeproducts.service;

import com.beeproducts.exceptions.types.DataNotFoundException;
import com.beeproducts.model.jpa.Category;
import com.beeproducts.repository.CategoryRepository;
import com.beeproducts.service.interfaces.CategoryServiceInterface;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CategoryService implements CategoryServiceInterface {

    CategoryRepository categoryRepository;

    public CategoryService(CategoryRepository categoryRepository) {
        this.categoryRepository = categoryRepository;
    }

    @Override
    public List<Category> findAll() {
        return categoryRepository.findAll();
    }

    @Override
    public Category createCategory(Category category) {
        return categoryRepository.save(category);
    }

    @Override
    public Category findByName(String name) {
        Optional<Category> categoryOptional = categoryRepository.findByName(name);

        if (!categoryOptional.isPresent()) {
            throw new DataNotFoundException(String.format("Category with name %s cannot be found!", name));
        }

        return categoryOptional.get();
    }

    public void deleteCategoryById(Integer id){
        Optional<Category> categoryOptional = categoryRepository.findById(id);

        if (!categoryOptional.isPresent()) {
            throw new DataNotFoundException(String.format("Role with id %s cannot be found!", id.toString()));
        }

        categoryRepository.deleteById(id);
    }

    public void deleteCategoryByName(String name) {
        Optional<Category> categoryOptional = categoryRepository.findByName(name);

        if (!categoryOptional.isPresent()) {
            throw new DataNotFoundException(String.format("Category with name %s cannot be found!", name));
        }

        categoryRepository.deleteByName(name);
    }

    @Override
    public Category updateCategory( Category updateCategory)  {

        Optional<Category> categoryOptional = categoryRepository.findById(updateCategory.getId());

        if (!categoryOptional.isPresent()) {
            throw new DataNotFoundException("Category cannot be found!");
        }

        Category category = categoryOptional.get();
        category.setName(updateCategory.getName());
        return categoryRepository.save(category);

    }

}
