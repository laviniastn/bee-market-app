package com.beemarket.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record ProductDTO(String name, String description, BigDecimal price, Integer stockQuantity, String origin, String brandName,String imagePath, Integer weightInGrams, boolean active, LocalDateTime createdAt, LocalDateTime updatedAt, Integer beekeeperId) {
}
