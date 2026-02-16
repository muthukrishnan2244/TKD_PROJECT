package com.example.stockinventorysystem.model;

import java.math.BigDecimal;
import java.time.LocalDate;

public class StockOutResponseDTO {

	private Long stockOutId;
	 private String stockOut;          // Stock out identifier or name
	    private LocalDate date;           // Date of stock out
	    private String dcNumber;          // Delivery Challan Number
	    private String materialType;      // Type of material
	    private String grade;             // Material grade
	    private Double gross;             // Gross weight
	    private Double netWeight;         // Net weight
	    public Long getStockOutId() {
			return stockOutId;
		}
		public void setStockOutId(Long stockOutId) {
			this.stockOutId = stockOutId;
		}
		private String vehicleNumber;     // Vehicle registration number
	    private String vehicleType;       // Vehicle type (Truck, Van, etc.)
	    private String transporter;       // Transporter name
	    private String fromPlants;        // Origin plant name
	    private String toSites;           // Destination site name
	    private BigDecimal advanceToDriver; // Advance amount paid to driver
	    private BigDecimal balanceAmount;   // Remaining balance amount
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
		public String getStockOut() {
			return stockOut;
		}
		public void setStockOut(String stockOut) {
			this.stockOut = stockOut;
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
		public String getMaterialType() {
			return materialType;
		}
		public void setMaterialType(String materialType) {
			this.materialType = materialType;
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
		public Double getNetWeight() {
			return netWeight;
		}
		public void setNetWeight(Double netWeight) {
			this.netWeight = netWeight;
		}
		public String getVehicleNumber() {
			return vehicleNumber;
		}
		public void setVehicleNumber(String vehicleNumber) {
			this.vehicleNumber = vehicleNumber;
		}
		public String getVehicleType() {
			return vehicleType;
		}
		public void setVehicleType(String vehicleType) {
			this.vehicleType = vehicleType;
		}
		public String getTransporter() {
			return transporter;
		}
		public void setTransporter(String transporter) {
			this.transporter = transporter;
		}
		public String getFromPlants() {
			return fromPlants;
		}
		public void setFromPlants(String fromPlants) {
			this.fromPlants = fromPlants;
		}
		public String getToSites() {
			return toSites;
		}
		public void setToSites(String toSites) {
			this.toSites = toSites;
		}
		public BigDecimal getAdvanceToDriver() {
			return advanceToDriver;
		}
		public void setAdvanceToDriver(BigDecimal advanceToDriver) {
			this.advanceToDriver = advanceToDriver;
		}
		public BigDecimal getBalanceAmount() {
			return balanceAmount;
		}
		public void setBalanceAmount(BigDecimal balanceAmount) {
			this.balanceAmount = balanceAmount;
		}
	    
	    
}
