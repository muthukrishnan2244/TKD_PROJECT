package com.example.stockinventorysystem.dto;

import org.hibernate.validator.constraints.NotEmpty;

import jakarta.validation.constraints.NotBlank;

public class RoleRequest {

	@NotBlank
	private String roleCode;
	@NotBlank
	private String roleName;
	private String roleDescription;
	public String getRoleCode() {
		return roleCode;
	}
	public void setRoleCode(String roleCode) {
		this.roleCode = roleCode;
	}
	public String getRoleName() {
		return roleName;
	}
	public void setRoleName(String roleName) {
		this.roleName = roleName;
	}
	public String getRoleDescription() {
		return roleDescription;
	}
	public void setRoleDescription(String roleDescription) {
		this.roleDescription = roleDescription;
	}
	
	
}
