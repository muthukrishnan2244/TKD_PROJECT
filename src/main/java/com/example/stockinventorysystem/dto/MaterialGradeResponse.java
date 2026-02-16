package com.example.stockinventorysystem.dto;

public class MaterialGradeResponse {

	private Long gradeId;
	private String grade;
	public Long getGradeId() {
		return gradeId;
	}
	public void setGradeId(Long gradeId) {
		this.gradeId = gradeId;
	}
	public String getGrade() {
		return grade;
	}
	public void setGrade(String grade) {
		this.grade = grade;
	}
	public MaterialGradeResponse(Long gradeId, String grade) {
		super();
		this.gradeId = gradeId;
		this.grade = grade;
	}
	
	public MaterialGradeResponse() {
		
	}
	
}
