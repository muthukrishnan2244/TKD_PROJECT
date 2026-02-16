package com.example.stockinventorysystem.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.example.stockinventorysystem.model.Vendor;

public interface VendorRepository extends JpaRepository<Vendor, Long> {
	
	@Query("select v from Vendor v")
	List<Vendor> getAllVendors();
}
