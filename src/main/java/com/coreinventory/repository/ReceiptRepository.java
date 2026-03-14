package com.coreinventory.repository;

import com.coreinventory.model.entity.Receipt;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ReceiptRepository extends JpaRepository<Receipt, Long> {
    long countByStatus(String status);
}
