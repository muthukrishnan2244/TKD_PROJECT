package com.example.stockinventorysystem.model;

import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="employee")
public class Employee{
	
	 @Id
	 @GeneratedValue(strategy = GenerationType.IDENTITY)
	 private Long id;
	 
	 @Column(nullable = false)
	 private String employeeName;
	 
	 @Column
	 private String firstName;

	 @Column
	 private String lastName;
	 
	 @Column
	 private String email;

	 @Column
	 private Long roleId;
	 
	 @Column
	 private String phoneNumber;
	 
	 @Column
	 private String alternatePhoneNumber;
	 
	 @Column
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

	 public Long getId() {
			return id;
		}

		 public void setId(Long id) {
			 this.id = id;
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

		 public String getEmail() {
			 return email;
		 }

		 public void setEmail(String email) {
			 this.email = email;
		 }

		 public Long getRoleId() {
			 return roleId;
		 }

		 public void setRoleId(Long roleId) {
			 this.roleId = roleId;
		 }

		 public String getEmployeeName() {
			 return employeeName;
		 }

		 public void setEmployeeName(String employeeName) {
			 this.employeeName = employeeName;
		 }
}
