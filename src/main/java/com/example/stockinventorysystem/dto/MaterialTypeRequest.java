package com.example.stockinventorysystem.dto;

public class MaterialTypeRequest {

	private String materialType;
	private String[] materialGrade;
	private String[] materialUnit;
	private String type;
	
	public String getType() {
		return type;
	}
	public void setType(String type) {
		this.type = type;
	}
	public String getMaterialType() {
		return materialType;
	}
	public void setMaterialType(String materialType) {
		this.materialType = materialType;
	}
	public String[] getMaterialGrade() {
		return materialGrade;
	}
	public void setMaterialGrade(String[] materialGrade) {
		this.materialGrade = materialGrade;
	}
	public String[] getMaterialUnit() {
		return materialUnit;
	}
	public void setMaterialUnit(String[] materialUnit) {
		this.materialUnit = materialUnit;
	}
	
	
	
}
