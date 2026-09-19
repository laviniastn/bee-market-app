package com.beeproducts.model.jpa;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name="categories")
@Data // Generates getters, setters, toString, equals, and hashCode methods.
@NoArgsConstructor // Generates a no-args constructor.
@AllArgsConstructor // Generates a constructor with all arguments.
@JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
public class Category {

    public static final String HONEY = "HONEY";
    public static final String BEESWAX = "BEESWAX";
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    @Column(nullable = false, unique = true, length = 100)
    private String name;

    @Column(length = 500)
    private String description;

    @Column(nullable = false)
    private boolean active = true;

    public Category(Integer id) {
        this.id = id;
    }

    public Category(String name, String description, boolean active ){
        this.name=name;
        this.description=description;
        this.active=active;

    }
}
