package com.example.recruitment.repository;

import java.util.List;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.example.recruitment.model.Product;

public interface ProductRepository extends JpaRepository<Product, UUID>{
    boolean existsByName(String name);

    @Query("SELECT u FROM Product u WHERE u.name ILIKE %:query%")
    List<Product> findByProductNameQuery(@Param("query") String query);
}
