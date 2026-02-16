package com.example.stockinventorysystem.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.example.stockinventorysystem.model.MaterialType;

public interface MaterialTypeRepository extends JpaRepository<MaterialType,Long> {

	MaterialType findByMaterialType(String materialType)throws Exception;
	
	@Query("select m from MaterialType m")
	List<MaterialType> findAllList()throws Exception;
	
	List<MaterialType> findByType(String type);
}
