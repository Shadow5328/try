package com.coreinventory.service;

import com.coreinventory.model.entity.Product;
import org.springframework.data.domain.Page;

public interface ProductService {
    Page<Product> getAll(String category, int page, int size);
    Product getById(Long id);
    Product create(Product product);
    Product update(Long id, Product product);
    void delete(Long id);
    Product findBySku(String sku);
}
