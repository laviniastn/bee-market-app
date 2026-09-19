package com.beeproducts.service.interfaces;

import com.beeproducts.exceptions.types.DataNotFoundException;
import com.beeproducts.model.jpa.Product;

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
