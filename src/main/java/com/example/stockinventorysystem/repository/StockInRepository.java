package com.example.stockinventorysystem.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.example.stockinventorysystem.model.StockIn;
import java.util.List;


public interface StockInRepository extends JpaRepository<StockIn,Long>{

	Optional<StockIn> findByPlant(String plant);
	
	Optional<StockIn>  findBySiteCode(String siteCode);

	Optional<StockIn>  findByPlantAndSiteType(String plant,String type);
	
	Optional<StockIn>  findBySiteCodeAndSiteType(String plant,String type);
	
	@Query("SELECT s FROM StockIn s WHERE s.siteCode IS NOT NULL")
	List<StockIn> findAllWithSiteCode();

	@Query("SELECT s FROM StockIn s WHERE s.plant IS NOT NULL")
	List<StockIn> findAllWithPlant();

	Optional<StockIn> findByStockInId(Long stockInId);
}
