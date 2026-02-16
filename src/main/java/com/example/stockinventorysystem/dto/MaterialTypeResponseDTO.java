package com.example.stockinventorysystem.dto;

import java.util.List;

import com.example.stockinventorysystem.model.MaterialGrade;
import com.example.stockinventorysystem.model.MaterialUnit;

public class MaterialTypeResponseDTO {

	 private String materialType;
	    private List<MaterialGradeDTO> grades;
	    private List<String> units;
		public String getMaterialType() {
			return materialType;
		}
		public void setMaterialType(String materialType) {
			this.materialType = materialType;
		}
		public List<MaterialGradeDTO> getGrades() {
			return grades;
		}
		public void setGrades(List<MaterialGradeDTO> grades) {
			this.grades = grades;
		}
		public List<String> getUnits() {
			return units;
		}
		public void setUnits(List<String> units) {
			this.units = units;
		}
	    
	
	

}
