package com.example.stockinventorysystem.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.stockinventorysystem.model.AdvancePayment;

public interface AdvancePaymentRepository extends JpaRepository<AdvancePayment, Long>  {

}
