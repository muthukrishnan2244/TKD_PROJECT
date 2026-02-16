package com.example.stockinventorysystem.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Table
@Entity(name="material_grade")
public class MaterialGrade {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long materialGradeId;
	
	@Column(nullable = false)
	private String grade;
	
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "material_id",nullable=false)
	private MaterialType materialType;

	public Long getMaterialGradeId() {
		return materialGradeId;
	}

	public void setMaterialGradeId(Long materialGradeId) {
		this.materialGradeId = materialGradeId;
	}

	public String getGrade() {
		return grade;
	}

	public void setGrade(String grade) {
		this.grade = grade;
	}

	public MaterialType getMaterialType() {
		return materialType;
	}

	public void setMaterialType(MaterialType materialType) {
		this.materialType = materialType;
	}
    
    
}
