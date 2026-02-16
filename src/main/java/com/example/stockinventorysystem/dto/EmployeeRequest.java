package com.example.stockinventorysystem.dto;

import java.time.LocalDate;

import jakarta.validation.constraints.NotEmpty;

public class EmployeeRequest{
	
	 private String empID;
	 
	 private String firstName;

	 
	 private String employeeName;

	 
	 private String lastName;
	 
	 private String email;
	 
	 private String phoneNumber;
	 
	 private String alternatePhoneNumber;
	 
	 private String employeeId;
	 
	// Employee Date of Joining
	    private LocalDate dateOfJoining;

	 public LocalDate getDateOfJoining() {
			return dateOfJoining;
		}

		public void setDateOfJoining(LocalDate dateOfJoining) {
			this.dateOfJoining = dateOfJoining;
		}

	 public String getEmployeeId() {
		return employeeId;
	}

	 public void setEmployeeId(String employeeId) {
		 this.employeeId = employeeId;
	 }

	 public String getPhoneNumber() {
		return phoneNumber;
	}

	 public void setPhoneNumber(String phoneNumber) {
		 this.phoneNumber = phoneNumber;
	 }

	 public String getAlternatePhoneNumber() {
		 return alternatePhoneNumber;
	 }

	 public void setAlternatePhoneNumber(String alternatePhoneNumber) {
		 this.alternatePhoneNumber = alternatePhoneNumber;
	 }
     
	 private String role;
	 
	 public String getFirstName() {
			return firstName;
		}

		 public void setFirstName(String firstName) {
			 this.firstName = firstName;
		 }

		 public String getLastName() {
			 return lastName;
		 }

		 public void setLastName(String lastName) {
			 this.lastName = lastName;
		 }

		 public String getRole() {
			 return role;
		 }

		 public void setRole(String role) {
			 this.role = role;
		 }

		 public String getEmployeeName() {
			 return employeeName;
		 }

		 public void setEmployeeName(String employeeName) {
			 this.employeeName = employeeName;
		 }

		 public String getEmail() {
			 return email;
		 }

		 public void setEmail(String email) {
			 this.email = email;
		 }

		 public String getEmpID() {
			 return empID;
		 }

		 public void setEmpID(String empID) {
			 this.empID = empID;
		 }
		 
		 
}