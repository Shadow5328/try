package com.coreinventory.repository;

import com.coreinventory.model.entity.*;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface StockRepository extends JpaRepository<Stock, Long> {
    Optional<Stock> findByProductAndWarehouse(Product product, Warehouse warehouse);
    long countByQuantityLessThan(Integer quantity);
}
