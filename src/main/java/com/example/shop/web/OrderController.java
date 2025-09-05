package com.example.shop.web;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.example.shop.dto.CreateOrderRequest;
import com.example.shop.model.Customer;
import com.example.shop.model.Order;
import com.example.shop.model.Product;
import com.example.shop.repo.CustomerRepository;
import com.example.shop.repo.OrderRepository;
import com.example.shop.repo.ProductRepository;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/orders")
public class OrderController {

    private final OrderRepository orders;
    private final ProductRepository products;
    private final CustomerRepository customers;

    public OrderController(OrderRepository orders, ProductRepository products, CustomerRepository customers) {
        this.orders = orders;
        this.products = products;
        this.customers = customers;
    }

    @GetMapping("/{id}")
    public Order get(@PathVariable Long id) {
        return orders.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Order " + id + " not found"));
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Order create(@Valid @RequestBody CreateOrderRequest req) {
        if (req.getProductIds() == null || req.getProductIds().isEmpty()) {
            throw new IllegalArgumentException("productIds is required");
        }

        Customer customer = customers.findById(req.getCustomerId())
                .orElseThrow(() -> new NoSuchElementException("Customer " + req.getCustomerId() + " not found"));

        List<Product> items = new ArrayList<>();
        BigDecimal total = BigDecimal.ZERO;

        for (Long pid : req.getProductIds()) {
            Product p = products.findById(pid)
                    .orElseThrow(() -> new NoSuchElementException("Product " + pid + " not found"));
            items.add(p);
            if (p.getPrice() != null) {
                total = total.add(p.getPrice());
            }
        }

        Order o = new Order();
        o.setCustomer(customer);
        o.setProducts(items);
        o.setOrderDate(Instant.now());
        o.setShippingAddress(req.getShippingAddress());
        o.setTotalPrice(total);
        o.setOrderStatus("NEW");

        return orders.save(o);
    }
}
