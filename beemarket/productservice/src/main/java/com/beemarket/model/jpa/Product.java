package com.beemarket.model.jpa;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name="products")
@Data // Generates getters, setters, toString, equals, and hashCode methods.
@NoArgsConstructor // Generates a no-args constructor.
@AllArgsConstructor // Generates a constructor with all arguments.
@JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    @Column(nullable = false)
    private String name;

    @Column(length = 2000)
    private String description;

    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal price;

    @Column(nullable = false)
    private Integer stockQuantity;

    private String origin;

    private String brandName;

    private Integer weightInGrams;

    private boolean active;


    @Column(name = "product_image", columnDefinition = "bytea")
    private byte[] productImage;

    @Column(name = "product_image_type")
    private String productImageType;


    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    @Column(name = "beekeeper_id", nullable = false)
    private Integer beekeeperId;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "category_id", nullable = false)
    private Category category;

    public Product(String name, String description, BigDecimal price, Integer stockQuantity, String origin, String brandName, Integer weightInGrams, boolean active, LocalDateTime createdAt, LocalDateTime updatedAt, Integer beekeeperId, Category category) {
        this.name = name;
        this.description = description;
        this.price = price;
        this.stockQuantity = stockQuantity;
        this.origin = origin;
        this.brandName = brandName;
        this.weightInGrams = weightInGrams;
        this.active = active;
        this.createdAt = LocalDateTime.now();
        this.updatedAt = LocalDateTime.now();
        this.beekeeperId = beekeeperId;
        this.category = category;
    }

    public Product( ProductRequest productRequest, Category category) {
        this.name =productRequest.getName();
        this.description = productRequest.getDescription();
        this.price = productRequest.getPrice();
        this.stockQuantity = productRequest.getStockQuantity();
        this.origin = productRequest.getOrigin();
        this.brandName = productRequest.getBrandName();
        this.weightInGrams = productRequest.getWeightInGrams();
        this.active = productRequest.isActive();
        this.createdAt = LocalDateTime.now();
        this.updatedAt = LocalDateTime.now();
        this.beekeeperId = productRequest.getBeekeeperId();
        this.category = category;
    }
}
