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
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.security.NoSuchAlgorithmException;
import java.util.List;
import java.util.Optional;
import java.util.Set;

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

    public Product createProductRequest(
            ProductRequest productRequest,
            MultipartFile productImage
    ) {

        Category category = categoryRepository
                .findByName(productRequest.getCategory())
                .orElseThrow(() ->
                        new DataNotFoundException("Category cannot be found!")
                );

        System.out.println("Category found: {} " + category.getName());
        Product product = new Product(productRequest, category);

        // Add product image
        if (productImage != null && !productImage.isEmpty()) {
            try {
                validateProductImage(productImage);
                product.setProductImage(productImage.getBytes());
                product.setProductImageType(productImage.getContentType());
            } catch (IOException e) {
                throw new RuntimeException("Error uploading product image!", e);
            }
        }

        return productRepository.save(product);
    }

    private void validateProductImage(MultipartFile image) {

        if (image == null || image.isEmpty()) {
            return;
        }

        List<String> allowedTypes = List.of(
                "image/jpeg",
                "image/png",
                "image/webp"
        );

        if (!allowedTypes.contains(image.getContentType())) {
            throw new IllegalArgumentException(
                    "Only JPEG, PNG and WebP images are allowed!"
            );
        }

        if (image.getSize() > 5 * 1024 * 1024) {
            throw new IllegalArgumentException(
                    "Product image cannot exceed 5 MB!"
            );
        }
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

    public Product updateProductRequest(
            ProductRequest updatedProduct,
            MultipartFile productImage
    ) throws Exception {

        Product existingProduct = productRepository
                .findById(updatedProduct.getId())
                .orElseThrow(() -> new DataNotFoundException("Product not found"));

        // Update product fields
        existingProduct.setName(updatedProduct.getName());
        existingProduct.setDescription(updatedProduct.getDescription());
        existingProduct.setPrice(updatedProduct.getPrice());
        existingProduct.setStockQuantity(updatedProduct.getStockQuantity());
        existingProduct.setWeightInGrams(updatedProduct.getWeightInGrams());
        existingProduct.setOrigin(updatedProduct.getOrigin());
        existingProduct.setBrandName(updatedProduct.getBrandName());
        existingProduct.setActive(updatedProduct.isActive());

        // Update image only if a new image was uploaded
        if (productImage != null && !productImage.isEmpty()) {
            existingProduct.setProductImage(productImage.getBytes());
            existingProduct.setProductImageType(productImage.getContentType());
        }

        return productRepository.save(existingProduct);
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
        product.setCategory(updateProduct.getCategory());
        product.setBeekeeperId(updateProduct.getBeekeeperId());
        product.setActive(updateProduct.isActive());


        return productRepository.save(product);

    }

    @Transactional
    public void uploadProductImage(Integer productId, MultipartFile photo) {

        Product product = productRepository.findById(productId)
                .orElseThrow(() ->
                        new RuntimeException("Product not found"));

        if (photo == null || photo.isEmpty()) {
            throw new IllegalArgumentException("Photo is required");
        }

        if (photo.getSize() > 5 * 1024 * 1024) {
            throw new IllegalArgumentException(
                    "Maximum image size is 5 MB");
        }

        String contentType = photo.getContentType();

        if (!Set.of("image/jpeg", "image/png").contains(contentType)) {
            throw new IllegalArgumentException(
                    "Only JPEG and PNG images are allowed");
        }

        try {
            BufferedImage image = ImageIO.read(photo.getInputStream());

            if (image == null || image.getWidth() > 5000 ||
                    image.getHeight() > 5000) {
                throw new IllegalArgumentException("Invalid image");
            }

            product.setProductImage(photo.getBytes());
            product.setProductImageType(contentType);

            productRepository.save(product);

        } catch (IOException e) {
            throw new RuntimeException("Could not read image", e);
        }
    }
}
