package com.example.stockinventorysystem.dto;

import java.time.LocalDate;
import java.util.List;

public class StockInResponse {

	private Long stockId;
    private String plant;
    private String materialType;
    private String vendor;
    private Double totalAmount;
    private Double advance;
    private Double balance;
    private String supervisor;
    private LocalDate date;
    private List<StockDetailResponse> details;
	private String siteCode;
    private String deliveryChallan;
	private Double grossWeight;
    private Double tareWeight;
    private Double netWeight;
    private int quantity;
    private Double rate;
	    
    public String getDeliveryChallan() {
		return deliveryChallan;
	}
	public void setDeliveryChallan(String deliveryChallan) {
		this.deliveryChallan = deliveryChallan;
	}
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

	public String getSiteCode() {
		return siteCode;
	}
	public void setSiteCode(String siteCode) {
		this.siteCode = siteCode;
	}
	public Long getStockId() {
		return stockId;
	}
	public void setStockId(Long stockId) {
		this.stockId = stockId;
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
	public List<StockDetailResponse> getDetails() {
		return details;
	}
	public void setDetails(List<StockDetailResponse> details) {
		this.details = details;
	}
	public StockInResponse(Long stockId, String plant, String materialType, String vendor, Double totalAmount,
			Double advance, Double balance, String supervisor, LocalDate date,String siteCode, List<StockDetailResponse> details) {
		super();
		this.stockId = stockId;
		this.plant = plant;
		this.materialType = materialType;
		this.vendor = vendor;
		this.totalAmount = totalAmount;
		this.advance = advance;
		this.balance = balance;
		this.supervisor = supervisor;
		this.date = date;
		this.siteCode = siteCode;
		this.details = details;
	}
    
	public StockInResponse(Long stockId, String plant, String materialType, String vendor, Double totalAmount,
			Double advance, Double balance, String supervisor, LocalDate date,String siteCode, List<StockDetailResponse> details,Double grossWeight,
     Double tareWeight,
     Double netWeight,
     int quantity,
   Double rate) {
		super();
		this.stockId = stockId;
		this.plant = plant;
		this.materialType = materialType;
		this.vendor = vendor;
		this.totalAmount = totalAmount;
		this.advance = advance;
		this.balance = balance;
		this.supervisor = supervisor;
		this.date = date;
		this.siteCode = siteCode;
		this.details = details;
		this.tareWeight = tareWeight;
		this.rate = rate;
		this.netWeight = netWeight;
		this.quantity = quantity;
		this.grossWeight = grossWeight;
	}
    
}
