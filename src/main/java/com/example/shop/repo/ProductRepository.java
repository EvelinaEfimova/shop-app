package com.example.shop.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.shop.model.Product;

public interface ProductRepository extends JpaRepository<Product, Long> {
    boolean existsByName(String name);
}
