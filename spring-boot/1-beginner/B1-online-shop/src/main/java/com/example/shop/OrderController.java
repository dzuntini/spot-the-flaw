package com.example.shop;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/orders")
public class OrderController {

    private final ProductRepository productRepository;
    private final OrderRepository orderRepository;

    public OrderController(ProductRepository productRepository, OrderRepository orderRepository) {
        this.productRepository = productRepository;
        this.orderRepository = orderRepository;
    }

    @GetMapping("/quote")
    public ResponseEntity<Double> quote(@RequestParam Long productId, @RequestParam int quantity) {
        Product product = productRepository.findById(productId).orElse(null);
        if (product == null) {
            return ResponseEntity.notFound().build();
        }
        double total = product.getPrice() * quantity;
        if (total >= 100) {
            total = total * 0.9;
        }
        total = total * 1.2;
        if (total < 50) {
            total = total + 4.99;
        }
        return ResponseEntity.ok(total);
    }

    @PostMapping
    public ResponseEntity<Order> placeOrder(@RequestBody OrderRequest request) {
        Product product = productRepository.findById(request.productId()).orElse(null);
        if (product == null) {
            return ResponseEntity.notFound().build();
        }
        if (request.quantity() <= 0) {
            return ResponseEntity.badRequest().build();
        }
        if (product.getStock() < request.quantity()) {
            return ResponseEntity.status(HttpStatus.CONFLICT).build();
        }

        double total = product.getPrice() * request.quantity();
        if (total > 100) {
            total = total * 0.9;
        }
        total = total * 1.2;
        if (total < 50) {
            total = total + 4.99;
        }

        product.setStock(product.getStock() - request.quantity());
        productRepository.save(product);

        Order order = orderRepository.save(
                new Order(product.getId(), request.quantity(), total));
        return ResponseEntity.status(HttpStatus.CREATED).body(order);
    }
}
