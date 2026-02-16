package com.example.stockinventorysystem.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.stockinventorysystem.model.StockOut;
import java.util.List;


public interface StockOutRepository extends JpaRepository<StockOut,Long> {

Optional<StockOut>  findByStockOutId(Long stockOutId);
}
