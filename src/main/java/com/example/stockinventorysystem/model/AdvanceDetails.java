package com.example.stockinventorysystem.model;

import java.sql.Date;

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
@Table(name="AdvanceDetails")
public class AdvanceDetails {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long advId;
	private String modeOfTranscation;
	private String transcationId;
	private String comments;
	private Date transcationDate;
	@ManyToOne(fetch=FetchType.LAZY)
    @JoinColumn(name="employee_id",nullable = false)
	private Employee supervisor;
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
	public Long getAdvId() {
		return advId;
	}
	public void setAdvId(Long advId) {
		this.advId = advId;
	}
	public Date getTranscationDate() {
		return transcationDate;
	}
	public void setTranscationDate(Date transcationDate) {
		this.transcationDate = transcationDate;
	}
	public Employee getSupervisor() {
		return supervisor;
	}
	public void setSupervisor(Employee supervisor) {
		this.supervisor = supervisor;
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
