package com.beemarket.service;

import com.beemarket.dto.ProductDTO;
import com.beemarket.exceptions.types.DataNotFoundException;
import com.beemarket.model.jpa.Category;
import com.beemarket.model.jpa.Product;
import com.beemarket.model.jpa.ProductRequest;
import com.beemarket.repository.CategoryRepository;
import com.beemarket.repository.ProductRepository;
import com.beemarket.service.interfaces.ProductServiceInterface;
import org.springframework.stereotype.Service;

import java.security.NoSuchAlgorithmException;
import java.util.List;
import java.util.Optional;

@Service
public class ProductService implements ProductServiceInterface {
    ProductRepository productRepository;
    CategoryRepository categoryRepository;


    public ProductService(ProductRepository productRepository,CategoryRepository categoryRepository) {
        this.productRepository = productRepository;
        this.categoryRepository = categoryRepository;
    }

    @Override
    public List<Product> findAll() {
        return productRepository.findAll();
    }

    @Override
    public Product createProduct(Product product) {
        return productRepository.save(product);
    }

    public Product createProductRequest(ProductRequest productRequest) {

        Optional<Category> category = categoryRepository.findByName(productRequest.getCategory());

        if (!category.isPresent()) {
            throw new DataNotFoundException("Category cannot be found!");
        }

        Product product = new Product(productRequest,category.get());
        return productRepository.save(product);
    }

    public Product createProductRecord(ProductDTO request, Category category) throws NoSuchAlgorithmException {
        Product product = new Product(request.name(), request.description(), request.price(), request.stockQuantity(), request.origin(), request.brandName(), request.imagePath(), request.weightInGrams(), request.active(), request.createdAt(),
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

    public Product updateProductRequest(ProductRequest productRequest) {
        Optional<Product> productOptional = productRepository.findById(productRequest.getId());

        if (!productOptional.isPresent()) {
            throw new DataNotFoundException("Product cannot be found!");
        }

        Optional<Category> category = categoryRepository.findByName(productRequest.getCategory());
        if (!category.isPresent()) {
            throw new DataNotFoundException("Category cannot be found!");
        }

        Product product = productOptional.get();
        product.setName(productRequest.getName());
        product.setDescription(productRequest.getDescription());
        product.setPrice(productRequest.getPrice());
        product.setOrigin(productRequest.getOrigin());
        product.setBrandName(productRequest.getBrandName());
        product.setStockQuantity(productRequest.getStockQuantity());
        product.setWeightInGrams(productRequest.getWeightInGrams());
        product.setImagePath(productRequest.getImagePath());
        product.setBeekeeperId(productRequest.getBeekeeperId());
        product.setActive(productRequest.isActive());
        product.setCategory(category.get());

        return productRepository.save(product);
    }
    @Override
    public Product updateProduct(Product updateProduct) throws DataNotFoundException {
        Optional<Product> productOptional = productRepository.findById(updateProduct.getId());

        if (!productOptional.isPresent()) {
            throw new DataNotFoundException("Product cannot be found!");
        }

        Product product = productOptional.get();
        product.setName(updateProduct.getName());
        product.setDescription(updateProduct.getDescription());
        product.setPrice(updateProduct.getPrice());
        product.setOrigin(updateProduct.getOrigin());
        product.setBrandName(updateProduct.getBrandName());
        product.setStockQuantity(updateProduct.getStockQuantity());
        product.setWeightInGrams(updateProduct.getWeightInGrams());
        product.setImagePath(updateProduct.getImagePath());
        product.setCategory(updateProduct.getCategory());
        product.setBeekeeperId(updateProduct.getBeekeeperId());
        product.setActive(updateProduct.isActive());


        return productRepository.save(product);

    }

}
