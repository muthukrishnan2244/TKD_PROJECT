package com.example.stockinventorysystem.model;

import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name="material_type")
public class MaterialType {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long materialId;
	
	@Column(nullable = false,unique = true)
	private String materialType;
	
	@OneToMany(mappedBy = "materialType", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<MaterialGrade> grades;

    @OneToMany(mappedBy = "materialType", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<MaterialUnit> units;
    
    private String type;
	
	public String getType() {
		return type;
	}
	public void setType(String type) {
		this.type = type;
	}

	public Long getMaterialId() {
		return materialId;
	}

	public void setMaterialId(Long materialId) {
		this.materialId = materialId;
	}

	public String getMaterialType() {
		return materialType;
	}

	public void setMaterialType(String materialType) {
		this.materialType = materialType;
	}

	public List<MaterialGrade> getGrades() {
		return grades;
	}

	public void setGrades(List<MaterialGrade> grades) {
		this.grades = grades;
	}

	public List<MaterialUnit> getUnits() {
		return units;
	}

	public void setUnits(List<MaterialUnit> units) {
		this.units = units;
	}


	
}
