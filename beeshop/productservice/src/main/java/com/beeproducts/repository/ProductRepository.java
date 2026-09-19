package com.beeproducts.repository;

import com.beeproducts.model.jpa.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;

public interface ProductRepository extends JpaRepository<Product, Integer> {

    @Query(value = "SELECT p.* FROM products p WHERE p.name= :name", nativeQuery = true)
    Optional<Product> findByName(@Param("name") String email);
    @Query(value = "DELETE p.* FROM products p WHERE p.name= :name", nativeQuery = true)
    Optional<Product> deleteByName(@Param("name") String email);

}
