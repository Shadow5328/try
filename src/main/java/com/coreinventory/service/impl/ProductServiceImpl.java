package com.coreinventory.service.impl;

import com.coreinventory.exception.ResourceNotFoundException;
import com.coreinventory.model.entity.Product;
import com.coreinventory.repository.ProductRepository;
import com.coreinventory.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService {
    private final ProductRepository productRepository;

    @Override
    public Page<Product> getAll(String category, int page, int size) {
        if (category != null && !category.isBlank()) {
            return productRepository.findByCategoryIgnoreCase(category, PageRequest.of(page, size));
        }
        return productRepository.findAll(PageRequest.of(page, size));
    }

    @Override
    public Product getById(Long id) {
        return productRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Product not found"));
    }

    @Override
    public Product create(Product product) { return productRepository.save(product); }

    @Override
    public Product update(Long id, Product product) {
        Product existing = getById(id);
        existing.setName(product.getName());
        existing.setSku(product.getSku());
        existing.setCategory(product.getCategory());
        existing.setUnitOfMeasure(product.getUnitOfMeasure());
        existing.setReorderLevel(product.getReorderLevel());
        return productRepository.save(existing);
    }

    @Override
    public void delete(Long id) { productRepository.delete(getById(id)); }

    @Override
    public Product findBySku(String sku) {
        return productRepository.findBySku(sku).orElseThrow(() -> new ResourceNotFoundException("Product not found for sku"));
    }
}
