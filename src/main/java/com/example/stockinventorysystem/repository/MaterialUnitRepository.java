package com.example.stockinventorysystem.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.example.stockinventorysystem.model.MaterialUnit;

public interface MaterialUnitRepository extends JpaRepository<MaterialUnit,Long>{

	
	 @Query(value = "SELECT * FROM material_unit WHERE material_id = :materialId", nativeQuery = true)
	 List<Object[]> getByMaterialId(@Param("materialId") Long materialId) throws Exception;
}
