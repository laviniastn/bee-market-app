package com.beeproducts.model.jpa;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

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
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
        this.beekeeperId = beekeeperId;
        this.category = category;
    }
}
