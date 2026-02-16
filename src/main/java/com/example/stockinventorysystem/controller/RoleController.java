package com.example.stockinventorysystem.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.stockinventorysystem.dto.AttendanceRequest;
import com.example.stockinventorysystem.dto.MessageResponse;
import com.example.stockinventorysystem.dto.RoleRequest;
import com.example.stockinventorysystem.model.Role;
import com.example.stockinventorysystem.repository.RoleRepository;

import jakarta.validation.Valid;

@RestController
@CrossOrigin
@RequestMapping("/api/role")
public class RoleController {
	
	private final RoleRepository roleRepository;
	
	public RoleController(RoleRepository roleRepository) {
		super();
		this.roleRepository = roleRepository;
	}

	@PostMapping
    public ResponseEntity<?> createRole(@Valid @RequestBody RoleRequest roleRequest) {     
		try {
			Optional<Role> roleOptional = roleRepository.findByRoleCode(roleRequest.getRoleCode());
			if(roleOptional.isPresent()) {
				 return ResponseEntity
		                    .badRequest()
		                    .body(new MessageResponse("Error: Role already exists!"));
			}
			Role role = new Role();
			role.setRoleCode(roleRequest.getRoleCode());
			role.setRoleName(roleRequest.getRoleName());
			role.setRoleDescription(roleRequest.getRoleDescription());
			roleRepository.save(role);
	        return ResponseEntity.status(HttpStatus.CREATED).body("Role created successfully");
		}catch(Exception e) {
			throw new RuntimeException(e);
		}
    }
	@GetMapping
	public ResponseEntity<List<Role>> getAllRoles(){
		List<Role> roles = roleRepository.findAll();
        return ResponseEntity.status(HttpStatus.OK).body(roles);
	}
}
