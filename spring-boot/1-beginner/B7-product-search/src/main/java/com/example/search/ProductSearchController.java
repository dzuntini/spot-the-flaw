package com.example.search;

import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/products")
public class ProductSearchController {

    private final ProductSearchRepository repository;

    public ProductSearchController(ProductSearchRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public List<Product> search(@RequestParam String text, @RequestParam(defaultValue = "name") String sort) {
        return repository.search(text, sort);
    }
}
