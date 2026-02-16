package com.example.stockinventorysystem.dto;

import java.time.LocalDate;

public class EmployeeResponse{
	
	 private Long empId;

	 private String firstName;

	 private String lastName;
	 
	 private String employeeName;

	 private String email;

	 private String role;
	 
	 private String phoneNumber;
	 
	 private String alternatePhoneNumber;
	 
	 private String employeeId;
	 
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

	 public Long getEmpId() {
			return empId;
		}

		 public void setEmpId(Long empId) {
			 this.empId = empId;
		 }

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
}

