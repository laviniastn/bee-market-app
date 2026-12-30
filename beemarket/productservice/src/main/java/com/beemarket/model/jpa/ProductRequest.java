package com.beemarket.model.jpa;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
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

    private Integer beekeeperId;

    private String category;

    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
