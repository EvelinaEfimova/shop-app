package com.example.shop.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.shop.model.Order;

public interface OrderRepository extends JpaRepository<Order, Long> {
}
