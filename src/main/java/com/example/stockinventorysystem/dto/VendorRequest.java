package com.example.stockinventorysystem.dto;

import java.time.LocalDate;
import java.time.LocalDateTime;

public class VendorRequest {

	    private Long id;
	    private String vendors;            
	    private LocalDate date;                 // Use LocalDate if you want strict date format
	    private String vendorName;
	    private String contactName;
	    private String materialSupplied;
	    private String supplyType;

	    private Double advance;
	    private Double totalAmount;
	    private Double balance;

	    private String invoiceStatus;
	    private String gstNumber;

	    private String modeOfPayment;        // Cash / Cheque / RTGS-NEFT-IMPS
	    private String transactionDetails;
	    private String bank;
	    private String chequeNo;
	    private String transcationId;
	    
	    private String invoiceNo;
	    private String contactNumber;
	    private LocalDateTime dateOfTranscation;
	    private String amount;
	    private String comments;
	    
	    
	    
		public String getInvoiceNo() {
			return invoiceNo;
		}
		public void setInvoiceNo(String invoiceNo) {
			this.invoiceNo = invoiceNo;
		}
		public String getContactNumber() {
			return contactNumber;
		}
		public void setContactNumber(String contactNumber) {
			this.contactNumber = contactNumber;
		}
		public LocalDateTime getDateOfTranscation() {
			return dateOfTranscation;
		}
		public void setDateOfTranscation(LocalDateTime dateOfTranscation) {
			this.dateOfTranscation = dateOfTranscation;
		}
		public String getAmount() {
			return amount;
		}
		public void setAmount(String amount) {
			this.amount = amount;
		}
		public String getComments() {
			return comments;
		}
		public void setComments(String comments) {
			this.comments = comments;
		}
		public String getChequeNo() {
			return chequeNo;
		}
		public void setChequeNo(String chequeNo) {
			this.chequeNo = chequeNo;
		}
		public String getTranscationId() {
			return transcationId;
		}
		public void setTranscationId(String transcationId) {
			this.transcationId = transcationId;
		}
		public String getVendors() {
			return vendors;
		}
		public void setVendors(String vendors) {
			this.vendors = vendors;
		}
		public LocalDate getDate() {
			return date;
		}
		public void setDate(LocalDate date) {
			this.date = date;
		}
		public String getVendorName() {
			return vendorName;
		}
		public void setVendorName(String vendorName) {
			this.vendorName = vendorName;
		}
		public String getContactName() {
			return contactName;
		}
		public void setContactName(String contactName) {
			this.contactName = contactName;
		}
		public String getMaterialSupplied() {
			return materialSupplied;
		}
		public Long getId() {
			return id;
		}
		public void setId(Long id) {
			this.id = id;
		}
		public void setMaterialSupplied(String materialSupplied) {
			this.materialSupplied = materialSupplied;
		}
		public String getSupplyType() {
			return supplyType;
		}
		public void setSupplyType(String supplyType) {
			this.supplyType = supplyType;
		}
		public Double getAdvance() {
			return advance;
		}
		public void setAdvance(Double advance) {
			this.advance = advance;
		}
		public Double getTotalAmount() {
			return totalAmount;
		}
		public void setTotalAmount(Double totalAmount) {
			this.totalAmount = totalAmount;
		}
		public Double getBalance() {
			return balance;
		}
		public void setBalance(Double balance) {
			this.balance = balance;
		}
		public String getInvoiceStatus() {
			return invoiceStatus;
		}
		public void setInvoiceStatus(String invoiceStatus) {
			this.invoiceStatus = invoiceStatus;
		}
		public String getGstNumber() {
			return gstNumber;
		}
		public void setGstNumber(String gstNumber) {
			this.gstNumber = gstNumber;
		}
		public String getModeOfPayment() {
			return modeOfPayment;
		}
		public void setModeOfPayment(String modeOfPayment) {
			this.modeOfPayment = modeOfPayment;
		}
		public String getTransactionDetails() {
			return transactionDetails;
		}
		public void setTransactionDetails(String transactionDetails) {
			this.transactionDetails = transactionDetails;
		}
		public String getBank() {
			return bank;
		}
		public void setBank(String bank) {
			this.bank = bank;
		}
	    
	    
}
