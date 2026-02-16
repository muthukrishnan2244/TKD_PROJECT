package com.example.stockinventorysystem.model;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name = "stock_in")
public class StockIn {

	 @Id
	 @GeneratedValue(strategy = GenerationType.IDENTITY)
	 private Long stockInId; 	 
	 private String plant;
	 private String siteCode;
	 private String siteType;
	 private String materialType;
	 private String vendor;
     private Double totalAmount;
     private Double advance;
     private Double balance;
     private String supervisor;
     private LocalDate date;
     private String deliveryChallan;
     private Double grossWeight;
     private Double tareWeight;
     private Double netWeight;
     private Long quantity;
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

	 public Long getQuantity() {
		 return quantity;
	 }

	 public void setQuantity(Long quantity) {
		 this.quantity = quantity;
	 }

	 public Double getRate() {
		 return rate;
	 }

	 public void setRate(Double rate) {
		 this.rate = rate;
	 }

	 @OneToMany(mappedBy = "stockIn", cascade = CascadeType.ALL, orphanRemoval = true)
     private List<StockDetail> stockDetails = new ArrayList<>();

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

	 public List<StockDetail> getStockDetails() {
		 return stockDetails;
	 }

	 public void setStockDetails(List<StockDetail> stockDetails) {
		 this.stockDetails = stockDetails;
	 }

	 public String getSiteCode() {
		 return siteCode;
	 }

	 public void setSiteCode(String siteCode) {
		 this.siteCode = siteCode;
	 }

	 public String getSiteType() {
		 return siteType;
	 }

	 public void setSiteType(String siteType) {
		 this.siteType = siteType;
	 }

	 public String getDeliveryChallan() {
		 return deliveryChallan;
	 }

	 public void setDeliveryChallan(String deliveryChallan) {
		 this.deliveryChallan = deliveryChallan;
	 }
	 
	 
}
