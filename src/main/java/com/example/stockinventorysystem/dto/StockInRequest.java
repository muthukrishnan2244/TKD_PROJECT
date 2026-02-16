package com.example.stockinventorysystem.dto;

import java.time.LocalDate;
import java.util.List;

public class StockInRequest {

	 private Long stockInId; 	 
	private String plant;
    private String materialType;
    private List<String> materialGrade;
    private List<String> materialUnit;
    private String vendor;
    private Double totalAmount;
    private Double advance;
    private Double balance;
    private String supervisor;
    private LocalDate date;
    private String stockType;
    private String siteCode;
    private String deliveryChallan;
    private Double grossWeight;
    private Double tareWeight;
    private Double netWeight;
    private int quantity;
    private Double rate;
    
    
	public Double getGrossWeight() {
		return grossWeight;
	}
	public void setGrossWeight(Double grossWeight) {
		this.grossWeight = grossWeight;
	}
	public Double getTareWeight() {
		return tareWeight;
	}
	public void setTareWeight(Double tareWeight) {
		this.tareWeight = tareWeight;
	}
	public Double getNetWeight() {
		return netWeight;
	}
	public void setNetWeight(Double netWeight) {
		this.netWeight = netWeight;
	}
	public int getQuantity() {
		return quantity;
	}
	public void setQuantity(int quantity) {
		this.quantity = quantity;
	}
	public Double getRate() {
		return rate;
	}
	public void setRate(Double rate) {
		this.rate = rate;
	}
	public Long getStockInId() {
		return stockInId;
	}
	public void setStockInId(Long stockInId) {
		this.stockInId = stockInId;
	}
	public String getPlant() {
		return plant;
	}
	public void setPlant(String plant) {
		this.plant = plant;
	}
	public String getMaterialType() {
		return materialType;
	}
	public void setMaterialType(String materialType) {
		this.materialType = materialType;
	}
	public List<String> getMaterialGrade() {
		return materialGrade;
	}
	public void setMaterialGrade(List<String> materialGrade) {
		this.materialGrade = materialGrade;
	}
	public List<String> getMaterialUnit() {
		return materialUnit;
	}
	public void setMaterialUnit(List<String> materialUnit) {
		this.materialUnit = materialUnit;
	}
	public String getVendor() {
		return vendor;
	}
	public void setVendor(String vendor) {
		this.vendor = vendor;
	}
	public Double getTotalAmount() {
		return totalAmount;
	}
	public void setTotalAmount(Double totalAmount) {
		this.totalAmount = totalAmount;
	}
	public Double getAdvance() {
		return advance;
	}
	public void setAdvance(Double advance) {
		this.advance = advance;
	}
	public Double getBalance() {
		return balance;
	}
	public void setBalance(Double balance) {
		this.balance = balance;
	}
	public String getSupervisor() {
		return supervisor;
	}
	public void setSupervisor(String supervisor) {
		this.supervisor = supervisor;
	}
	public LocalDate getDate() {
		return date;
	}
	public void setDate(LocalDate date) {
		this.date = date;
	}
	public String getStockType() {
		return stockType;
	}
	public void setStockType(String stockType) {
		this.stockType = stockType;
	}
	public String getSiteCode() {
		return siteCode;
	}
	public void setSiteCode(String siteCode) {
		this.siteCode = siteCode;
	}
	public String getDeliveryChallan() {
		return deliveryChallan;
	}
	public void setDeliveryChallan(String deliveryChallan) {
		this.deliveryChallan = deliveryChallan;
	}
    
    
}
