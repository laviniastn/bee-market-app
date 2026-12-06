package com.beemarket.model.jpa;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data // Generates getters, setters, toString, equals, and hashCode methods.
@NoArgsConstructor // Generates a no-args constructor.
@AllArgsConstructor // Generates a constructor with all arguments.
@JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
public class ProductRequest {

    private Integer id;
    private String name;

    private String description;

    private BigDecimal price;

    private Integer stockQuantity;

    private String origin;

    private String brandName;

    private Integer weightInGrams;

    private boolean active;

    private String imagePath;


    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    private Integer beekeeperId;

    private String category;

    public ProductRequest(String name, String description, BigDecimal price, Integer stockQuantity, String origin, String brandName, String imagePath, Integer weightInGrams, boolean active, LocalDateTime createdAt, LocalDateTime updatedAt, Integer beekeeperId, String category) {
        this.name = name;
        this.description = description;
        this.price = price;
        this.stockQuantity = stockQuantity;
        this.origin = origin;
        this.brandName = brandName;
        this.weightInGrams = weightInGrams;
        this.active = active;
        this.imagePath=imagePath;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
        this.beekeeperId = beekeeperId;
        this.category = category;
    }
}
