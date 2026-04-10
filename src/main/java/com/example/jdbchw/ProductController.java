package com.example.jdbchw;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ProductController {

    private final ProductRepository productRepository;

    @Autowired
    public ProductController(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    @GetMapping("/fetch-product")
    public ResponseEntity<String> fetchProduct(@RequestParam(name = "name") String name) {
        if (name == null || name.trim().isEmpty()) {
            return ResponseEntity.badRequest().body("Parameter 'name' is required and cannot be empty");
        }

        String productName = productRepository.getProductName(name);

        if (productName == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(productName);
    }
}
