package com.example.stockinventorysystem.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.example.stockinventorysystem.model.MaterialGrade;

public interface MaterialGradeRepository extends JpaRepository<MaterialGrade,Long> {

	 @Query(value = "SELECT * FROM material_grade WHERE material_id = :materialId", nativeQuery = true)
	 List<Object[]> getByMaterialId(@Param("materialId") Long materialId) throws Exception;
	 
	 Optional<MaterialGrade> findByGrade(String grade);
}
