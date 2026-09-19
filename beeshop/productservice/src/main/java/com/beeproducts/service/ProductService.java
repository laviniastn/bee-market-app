package com.beeproducts.service;

import com.beeproducts.dto.ProductDTO;
import com.beeproducts.exceptions.types.DataNotFoundException;
import com.beeproducts.model.jpa.Category;
import com.beeproducts.model.jpa.Product;
import com.beeproducts.repository.ProductRepository;
import com.beeproducts.service.interfaces.ProductServiceInterface;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.security.NoSuchAlgorithmException;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.Set;

@Service
public class ProductService implements ProductServiceInterface {
    ProductRepository productRepository;

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    @Override
    public List<Product> findAll() {
        return productRepository.findAll();
    }

    @Override
    public Product createProduct(Product product) {
        return productRepository.save(product);
    }

    public Product createProductRecord(ProductDTO request, Category category) throws NoSuchAlgorithmException {
        Product product = new Product(request.name(), request.description(), request.price(), request.stockQuantity(), request.origin(), request.brandName(), request.weightInGrams(), request.active(), request.createdAt(),
                request.updatedAt(), request.beekeeperId(), category);
        createProduct(product);
        return product;
    }

    @Override
    public Product findById(Integer id) throws DataNotFoundException {
        Optional<Product> productOptional = productRepository.findById(id);

        if (!productOptional.isPresent()) {
            throw new DataNotFoundException(String.format("Product with id %s cannot be found!", id.toString()));
        }
        return productOptional.get();
    }

    @Override
    public Product findByName(String name) throws DataNotFoundException {
        Optional<Product> productOptional = productRepository.findByName(name);

        if (!productOptional.isPresent()) {
            throw new DataNotFoundException(String.format("Product with name %s cannot be found!", name));
        }
        return productOptional.get();
    }

    public void deleteProductById(Integer id) throws DataNotFoundException {
        Optional<Product> productOptional = productRepository.findById(id);

        if (!productOptional.isPresent()) {
            throw new DataNotFoundException(String.format("Product with id %s cannot be found!", id.toString()));
        }

        productRepository.deleteById(id);
    }

    public void deleteProductByName(String name) throws DataNotFoundException {
        Optional<Product> productOptional = productRepository.findByName(name);

        if (!productOptional.isPresent()) {
            throw new DataNotFoundException(String.format("Product with name %s cannot be found!", name));
        }

        productRepository.deleteByName(name);
    }
    @Override
    public Product updateProduct(Product updateProduct) throws DataNotFoundException {
        Optional<Product> productOptional = productRepository.findById(updateProduct.getId());

        if (!productOptional.isPresent()) {
            throw new DataNotFoundException("Product cannot be found!");
        }

        Product product = productOptional.get();
        product.setName(updateProduct.getName());


        return productRepository.save(product);

    }

}
