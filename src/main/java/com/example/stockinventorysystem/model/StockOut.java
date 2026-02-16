package com.example.stockinventorysystem.model;

import java.time.LocalDate;

import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name="StockOut")
public class StockOut {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long stockOutId;
	private String stockOut; 
    public String getStockOut() {
		return stockOut;
	}
	public void setStockOut(String stockOut) {
		this.stockOut = stockOut;
	}
	private LocalDate date;
    private String dcNumber;
    private String material;
    private String grade;
    private Double gross;
    private Double netwt;
    private String vechileNumber;
    private String vechileType;
//    @ManyToOne(fetch=FetchType.LAZY)
//    @JoinColumn(name="transport_id",nullable = false)
 //   private Transport transport;
    private String transport;
//    @ManyToOne(fetch=FetchType.LAZY)
//    @JoinColumn(name="stockInPlant",nullable = false)
//    private StockIn stockInPlant;
    private String stockInPlant;
//    @ManyToOne(fetch=FetchType.LAZY)
//    @JoinColumn(name="stockInSite",nullable = false)
//    private StockIn stockInSite;
    private String stockInSite;
    private Double advToDriver;
    private Double balanceAmount;
    private String tarWeight;
    private String quanity;
    
	public String getTarWeight() {
		return tarWeight;
	}
	public void setTarWeight(String tarWeight) {
		this.tarWeight = tarWeight;
	}
	public String getQuanity() {
		return quanity;
	}
	public void setQuanity(String quanity) {
		this.quanity = quanity;
	}
	public Long getStockOutId() {
		return stockOutId;
	}
	public void setStockOutId(Long stockOutId) {
		this.stockOutId = stockOutId;
	}
	public LocalDate getDate() {
		return date;
	}
	public void setDate(LocalDate date) {
		this.date = date;
	}
	public String getDcNumber() {
		return dcNumber;
	}
	public void setDcNumber(String dcNumber) {
		this.dcNumber = dcNumber;
	}
	public String getMaterial() {
		return material;
	}
	public void setMaterial(String material) {
		this.material = material;
	}
	public String getGrade() {
		return grade;
	}
	public void setGrade(String grade) {
		this.grade = grade;
	}
	public Double getGross() {
		return gross;
	}
	public void setGross(Double gross) {
		this.gross = gross;
	}
	public Double getNetwt() {
		return netwt;
	}
	public void setNetwt(Double netwt) {
		this.netwt = netwt;
	}
	public String getVechileNumber() {
		return vechileNumber;
	}
	public void setVechileNumber(String vechileNumber) {
		this.vechileNumber = vechileNumber;
	}
	public String getVechileType() {
		return vechileType;
	}
	public void setVechileType(String vechileType) {
		this.vechileType = vechileType;
	}
//	public Transport getTransport() {
//		return transport;
//	}
//	public void setTransport(Transport transport) {
//		this.transport = transport;
//	}
//	public StockIn getStockInPlant() {
//		return stockInPlant;
//	}
//	public void setStockInPlant(StockIn stockInPlant) {
//		this.stockInPlant = stockInPlant;
//	}
//	public StockIn getStockInSite() {
//		return stockInSite;
//	}
//	public void setStockInSite(StockIn stockInSite) {
//		this.stockInSite = stockInSite;
//	}
	
	public Double getAdvToDriver() {
		return advToDriver;
	}
	public String getTransport() {
		return transport;
	}
	public void setTransport(String transport) {
		this.transport = transport;
	}
	public String getStockInPlant() {
		return stockInPlant;
	}
	public void setStockInPlant(String stockInPlant) {
		this.stockInPlant = stockInPlant;
	}
	public String getStockInSite() {
		return stockInSite;
	}
	public void setStockInSite(String stockInSite) {
		this.stockInSite = stockInSite;
	}
	public void setAdvToDriver(Double advToDriver) {
		this.advToDriver = advToDriver;
	}
	public Double getBalanceAmount() {
		return balanceAmount;
	}
	public void setBalanceAmount(Double balanceAmount) {
		this.balanceAmount = balanceAmount;
	}
    
    
}
