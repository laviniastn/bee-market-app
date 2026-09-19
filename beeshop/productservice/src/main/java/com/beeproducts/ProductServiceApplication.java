package com.beeproducts;

import com.beeproducts.dto.ProductDTO;
import com.beeproducts.hashing.PasswordHash;
import com.beeproducts.model.jpa.Category;
import com.beeproducts.service.CategoryService;
import com.beeproducts.service.ProductService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

@SpringBootApplication
public class ProductServiceApplication {
    public static void main(String[] args) {
        SpringApplication.run(ProductServiceApplication.class, args);
    }

    @Bean
    CommandLineRunner run(ProductService productService, CategoryService categoryService) {
        return args -> {

            Category category1 = new Category(Category.HONEY, "Raw honey", true);

            Category category2 = new Category(Category.BEESWAX, "Raw bee wax", true);

            categoryService.createCategory(category1);
            categoryService.createCategory(category2);

            productService.createProductRecord(new ProductDTO("Spring Flowers Honey", "Raw", new BigDecimal(50), 20, "Romania", "SmartHive", 1000, true, LocalDateTime.now(), LocalDateTime.now(), 1), category1);
            productService.createProductRecord(new ProductDTO("Natural Bee Wax", "Raw", new BigDecimal(20), 10, "Romania", "SmartHive", 500, true, LocalDateTime.now(), LocalDateTime.now(), 1), category2);

        };
    }
}