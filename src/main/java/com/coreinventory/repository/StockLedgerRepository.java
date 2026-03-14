package com.coreinventory.repository;

import com.coreinventory.model.entity.StockLedger;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StockLedgerRepository extends JpaRepository<StockLedger, Long> {}
