package com.example.shop;

import java.math.BigDecimal;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import com.example.shop.model.Customer;
import com.example.shop.model.Product;
import com.example.shop.repo.CustomerRepository;
import com.example.shop.repo.ProductRepository;

@SpringBootApplication
public class ShopAppApplication {

    public static void main(String[] args) {
        SpringApplication.run(ShopAppApplication.class, args);
    }
    
    @Bean
    CommandLineRunner seedData(CustomerRepository customers, ProductRepository products) {
        return args -> {
            if (customers.count() == 0) {
                customers.save(new Customer("Alice", "Smith", "alice@example.com", "+1234567"));
            }
            if (products.count() == 0) {
                products.save(new Product("Clean Code", "Book by Robert Martin", new BigDecimal("19.99"), 10));
                products.save(new Product("Refactoring", "Book by Martin Fowler", new BigDecimal("25.50"), 5));
            }
        };
    }
}
