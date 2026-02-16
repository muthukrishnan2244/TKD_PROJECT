package com.example.stockinventorysystem.model;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.ForeignKey;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "transport")
public class Transport {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long transportId;
	private String transportName;
	private LocalDate date;
	private String dcNumber;
	private String vehicleType;
    private String vehicleProvider;
    private String transporterName;
    private String startingReading;
    private String endingReading;
    private String totalHours;
    private BigDecimal totalAmount;
    private BigDecimal advance;
    private BigDecimal balance;
    private LocalTime timeIn;
    private LocalTime timeOut;
    
    private BigDecimal totalReading;
    private String shiftType;
    private LocalDate startDate;
    private LocalDate endDate;
    private Integer numberOfDays;
    private Integer numberOfLoads;
    private BigDecimal grossWeight;
    private BigDecimal tareWeight;
    private BigDecimal netWeight;
    private String sites;
    
    
   // private String supervisorName;
    
public BigDecimal getTotalReading() {
		return totalReading;
	}
	public void setTotalReading(BigDecimal totalReading) {
		this.totalReading = totalReading;
	}
	public String getShiftType() {
		return shiftType;
	}
	public void setShiftType(String shiftType) {
		this.shiftType = shiftType;
	}
	public LocalDate getStartDate() {
		return startDate;
	}
	public void setStartDate(LocalDate startDate) {
		this.startDate = startDate;
	}
	public LocalDate getEndDate() {
		return endDate;
	}
	public void setEndDate(LocalDate endDate) {
		this.endDate = endDate;
	}
	public Integer getNumberOfDays() {
		return numberOfDays;
	}
	public void setNumberOfDays(Integer numberOfDays) {
		this.numberOfDays = numberOfDays;
	}
	public Integer getNumberOfLoads() {
		return numberOfLoads;
	}
	public void setNumberOfLoads(Integer numberOfLoads) {
		this.numberOfLoads = numberOfLoads;
	}
	public BigDecimal getGrossWeight() {
		return grossWeight;
	}
	public void setGrossWeight(BigDecimal grossWeight) {
		this.grossWeight = grossWeight;
	}
	public BigDecimal getTareWeight() {
		return tareWeight;
	}
	public void setTareWeight(BigDecimal tareWeight) {
		this.tareWeight = tareWeight;
	}
	public BigDecimal getNetWeight() {
		return netWeight;
	}
	public void setNetWeight(BigDecimal netWeight) {
		this.netWeight = netWeight;
	}
	public String getSites() {
		return sites;
	}
	public void setSites(String sites) {
		this.sites = sites;
	}
	//    public String getSupervisorName() {
//		return supervisorName;
//	}
//	public void setSupervisorName(String supervisorName) {
//		this.supervisorName = supervisorName;
//	}
	public LocalTime getTimeIn() {
		return timeIn;
	}
	public void setTimeIn(LocalTime timeIn) {
		this.timeIn = timeIn;
	}
	public LocalTime getTimeOut() {
		return timeOut;
	}
	public void setTimeOut(LocalTime timeOut) {
		this.timeOut = timeOut;
	}
	@ManyToOne(fetch=FetchType.LAZY)
    @JoinColumn(name="supervisor_id",nullable = false,foreignKey =@ForeignKey(name="fk_transport_supervisor"))
    @JsonIgnore
    private Employee supervisor;
	public Long getTransportId() {
		return transportId;
	}
	public void setTransportId(Long transportId) {
		this.transportId = transportId;
	}
	public String getTransportName() {
		return transportName;
	}
	public void setTransportName(String transportName) {
		this.transportName = transportName;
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
	public String getVehicleType() {
		return vehicleType;
	}
	public void setVehicleType(String vehicleType) {
		this.vehicleType = vehicleType;
	}
	public String getVehicleProvider() {
		return vehicleProvider;
	}
	public void setVehicleProvider(String vehicleProvider) {
		this.vehicleProvider = vehicleProvider;
	}
	public String getTransporterName() {
		return transporterName;
	}
	public void setTransporterName(String transporterName) {
		this.transporterName = transporterName;
	}
	public String getStartingReading() {
		return startingReading;
	}
	public void setStartingReading(String startingReading) {
		this.startingReading = startingReading;
	}
	public String getEndingReading() {
		return endingReading;
	}
	public void setEndingReading(String endingReading) {
		this.endingReading = endingReading;
	}
	public String getTotalHours() {
		return totalHours;
	}
	public void setTotalHours(String totalHours) {
		this.totalHours = totalHours;
	}
	public BigDecimal getTotalAmount() {
		return totalAmount;
	}
	public void setTotalAmount(BigDecimal totalAmount) {
		this.totalAmount = totalAmount;
	}
	public BigDecimal getAdvance() {
		return advance;
	}
	public void setAdvance(BigDecimal advance) {
		this.advance = advance;
	}
	public BigDecimal getBalance() {
		return balance;
	}
	public void setBalance(BigDecimal balance) {
		this.balance = balance;
	}
	public Employee getSupervisor() {
		return supervisor;
	}
	public void setSupervisor(Employee supervisor) {
		this.supervisor = supervisor;
	}
	


}
