package com.coreinventory.controller;

import com.coreinventory.model.entity.Product;
import com.coreinventory.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/products")
@RequiredArgsConstructor
public class ProductController {
    private final ProductService productService;

    @GetMapping
    public Page<Product> list(@RequestParam(required = false) String category, @RequestParam(defaultValue = "0") int page, @RequestParam(defaultValue = "10") int size) {
        return productService.getAll(category, page, size);
    }

    @GetMapping("/{id}") public Product get(@PathVariable Long id){ return productService.getById(id); }
    @PostMapping public Product create(@RequestBody Product product){ return productService.create(product); }
    @PutMapping("/{id}") public Product update(@PathVariable Long id, @RequestBody Product product){ return productService.update(id, product); }
    @DeleteMapping("/{id}") public ResponseEntity<Void> delete(@PathVariable Long id){ productService.delete(id); return ResponseEntity.noContent().build(); }
    @GetMapping("/search") public Product bySku(@RequestParam String sku){ return productService.findBySku(sku); }
}
