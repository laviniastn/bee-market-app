package com.beeproducts.repository;

import com.beeproducts.model.jpa.Category;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;

public interface CategoryRepository extends JpaRepository<Category, Integer> {

    @Query(value = "SELECT c.* FROM categories c WHERE c.name= :name", nativeQuery = true)
    Optional<Category> findByName(@Param("name") String name);

    @Query(value = "DELETE c.* FROM categories c WHERE c.name= :name", nativeQuery = true)
    Optional<Category> deleteByName(@Param("name") String name);
}
