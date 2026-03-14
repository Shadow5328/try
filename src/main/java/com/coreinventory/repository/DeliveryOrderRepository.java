package com.coreinventory.repository;

import com.coreinventory.model.entity.DeliveryOrder;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DeliveryOrderRepository extends JpaRepository<DeliveryOrder, Long> {
    long countByStatus(String status);
}
