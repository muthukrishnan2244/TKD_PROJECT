package com.example.stockinventorysystem.dto;

import java.sql.Date;

public class AdvanceDetailsResponse {

	private Long advanceId;
	private String supervisorName;
	private String modeOfTranscation;
	private String transcationId;
	private String comments;
	private Date dateOfTranscation;
	private Double amount;
	 private String chequeNo;
	    
		
		public String getChequeNo() {
			return chequeNo;
		}
		 public void setChequeNo(String chequeNo) {
			 this.chequeNo = chequeNo;
		 }
	
	public Double getAmount() {
		return amount;
	}
	public void setAmount(Double amount) {
		this.amount = amount;
	}
	public Long getAdvanceId() {
		return advanceId;
	}
	public void setAdvanceId(Long advanceId) {
		this.advanceId = advanceId;
	}
	public Date getDateOfTranscation() {
		return dateOfTranscation;
	}
	public void setDateOfTranscation(Date dateOfTranscation) {
		this.dateOfTranscation = dateOfTranscation;
	}
	public String getSupervisorName() {
		return supervisorName;
	}
	public void setSupervisorName(String supervisorName) {
		this.supervisorName = supervisorName;
	}
	public String getModeOfTranscation() {
		return modeOfTranscation;
	}
	public void setModeOfTranscation(String modeOfTranscation) {
		this.modeOfTranscation = modeOfTranscation;
	}
	public String getTranscationId() {
		return transcationId;
	}
	public void setTranscationId(String transcationId) {
		this.transcationId = transcationId;
	}
	public String getComments() {
		return comments;
	}
	public void setComments(String comments) {
		this.comments = comments;
	}
}
