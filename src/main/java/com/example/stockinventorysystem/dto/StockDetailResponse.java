package com.example.stockinventorysystem.dto;

public class StockDetailResponse {

	private String grade;
    private String quantity;
	public String getGrade() {
		return grade;
	}
	public void setGrade(String grade) {
		this.grade = grade;
	}
	public String getQuantity() {
		return quantity;
	}
	public void setQuantity(String quantity) {
		this.quantity = quantity;
	}
	public StockDetailResponse(String grade, String quantity) {
		super();
		this.grade = grade;
		this.quantity = quantity;
	}
    public StockDetailResponse() {
    	
    }
    
}
