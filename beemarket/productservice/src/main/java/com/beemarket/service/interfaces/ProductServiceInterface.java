package com.beemarket.service.interfaces;

import com.beemarket.exceptions.types.DataNotFoundException;
import com.beemarket.model.jpa.Product;
import com.beemarket.model.jpa.ProductRequest;

import java.util.List;

public interface ProductServiceInterface {

    List<Product> findAll();
    Product createProduct(Product product);

    Product findById(Integer id) throws DataNotFoundException;
    Product findByName(String name) throws DataNotFoundException;

    void deleteProductById(Integer id) throws DataNotFoundException;
    void deleteProductByName(String name) throws DataNotFoundException;

    Product updateProduct(Product updateProduct) throws DataNotFoundException;
}
