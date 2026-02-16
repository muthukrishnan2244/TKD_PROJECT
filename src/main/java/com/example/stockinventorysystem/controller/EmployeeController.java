package com.example.stockinventorysystem.controller;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.stockinventorysystem.dto.EmployeeRequest;
import com.example.stockinventorysystem.dto.EmployeeResponse;
import com.example.stockinventorysystem.dto.MessageResponse;
import com.example.stockinventorysystem.model.Attendance;
import com.example.stockinventorysystem.model.Employee;
import com.example.stockinventorysystem.model.Role;
import com.example.stockinventorysystem.repository.AttendanceRepository;
import com.example.stockinventorysystem.repository.EmployeeRepository;
import com.example.stockinventorysystem.repository.RoleRepository;

import jakarta.validation.Valid;

@CrossOrigin
@RestController
@RequestMapping("/api/employee")
public class EmployeeController{
	
	private final EmployeeRepository employeeRepository;
	
	private final RoleRepository roleRepository;
	@Autowired
	private AttendanceRepository attendanceRepository;
	
	
	
	public EmployeeController(EmployeeRepository employeeRepository,RoleRepository roleRepository) {
		this.employeeRepository = employeeRepository;
		this.roleRepository = roleRepository;
	}


	@PostMapping
	public ResponseEntity<?> createEmployee(@Valid @RequestBody EmployeeRequest employeeRequest){
	  Optional<Employee> emplOptional = employeeRepository.findByEmployeeName(employeeRequest.getEmployeeName());
	  Long empId= employeeRepository.getMaxEmpId();
	  if(emplOptional.isPresent()) {
		  return ResponseEntity
                  .badRequest()
                  .body(new MessageResponse("Error: Employee Already Exists"));
	  }
	  Optional<Role> roleOptional = roleRepository.findByRoleCode(employeeRequest.getRole());
	  if(roleOptional.isEmpty()) {
		  return ResponseEntity
                  .badRequest()
                  .body(new MessageResponse("Error: Invalid Role"));
	  }
	  Employee employee =  new Employee();
	  employee.setEmail(employeeRequest.getEmail());	   
	  employee.setEmployeeId(employeeRequest.getEmployeeId() != null ? employeeRequest.getEmployeeId() : "TKD_"+String.valueOf(empId+1));
	  employee.setEmployeeName(employeeRequest.getEmployeeName());
	  employee.setFirstName(employeeRequest.getFirstName());
	  employee.setLastName(employeeRequest.getLastName());
	  employee.setAlternatePhoneNumber(employeeRequest.getAlternatePhoneNumber());
	  employee.setRoleId(roleOptional.get().getId());
	  employee.setPhoneNumber(employeeRequest.getPhoneNumber());
	  employee.setDateOfJoining(employeeRequest.getDateOfJoining());
	  employeeRepository.save(employee);
	  
	  
      return ResponseEntity.status(HttpStatus.CREATED).body(employeeRequest); 
	}
	
	@GetMapping
	public ResponseEntity<?> getAllEmpolyee(){
		List<Employee> list= employeeRepository.findAll();
		List<EmployeeResponse> responseList = list.stream().map(emp -> {
			String role ="";
			if(emp.getRoleId() != null) {
				Optional<Role> roleOptional = roleRepository.findById(emp.getRoleId());
				role = roleOptional.get().getRoleCode();
			}
			 EmployeeResponse response = new EmployeeResponse();
			    response.setEmpId(emp.getId());
			    response.setEmployeeId(emp.getEmployeeId());
			    response.setFirstName(emp.getFirstName());
			    response.setLastName(emp.getLastName());
			    response.setEmployeeName(emp.getFirstName() + " " + emp.getLastName());
			    response.setEmail(emp.getEmail());
			    response.setRole(role); // if role is another entity
			    response.setPhoneNumber(emp.getPhoneNumber());
			    response.setDateOfJoining(emp.getDateOfJoining());
			    response.setAlternatePhoneNumber(emp.getAlternatePhoneNumber());
			    return response;
		}).collect(Collectors.toList());
	    return ResponseEntity.status(HttpStatus.CREATED).body(responseList); 

	}
	
	@DeleteMapping
	public ResponseEntity<?> deleteEmployee(){
		 employeeRepository.deleteAll();
	      return ResponseEntity.status(HttpStatus.OK).build(); 

	}
	
	 @DeleteMapping("/{id}")
	    //@PreAuthorize("hasRole('ADMIN')")
	    public ResponseEntity<?> deleteEmployee(@PathVariable Long id) {
		    deleteAttendance(id);
	        return employeeRepository.findById(id)
	                .map(employee -> {
	                	employeeRepository.delete(employee);
	                    return ResponseEntity.ok(new MessageResponse("Employee record deleted successfully"));
	                })
	                .orElse(ResponseEntity.notFound().build());
	    }
	
	
	@PutMapping
	public ResponseEntity<?> updateEmployee(
	        @Valid @RequestBody EmployeeRequest request) {

	    Optional<Employee> employeeOpt =
	            employeeRepository.findByEmployeeNameOrEmployeeId(
	                    request.getEmployeeName(),
	                    request.getEmployeeId()
	            );

	    if (employeeOpt.isEmpty()) {
	        return ResponseEntity
	                .badRequest()
	                .body(new MessageResponse("Employee does not exist"));
	    }

	    Employee employee = employeeOpt.get();

	    // Update only non-null fields (PATCH-style safety)
	    if (request.getEmail() != null)
	        employee.setEmail(request.getEmail());

	    if (request.getEmployeeId() != null)
	        employee.setEmployeeId(request.getEmployeeId());

	    if (request.getEmployeeName() != null)
	        employee.setEmployeeName(request.getEmployeeName());

	    if (request.getFirstName() != null)
	        employee.setFirstName(request.getFirstName());

	    if (request.getLastName() != null)
	        employee.setLastName(request.getLastName());

	    if (request.getPhoneNumber() != null)
	        employee.setPhoneNumber(request.getPhoneNumber());

	    if (request.getAlternatePhoneNumber() != null)
	        employee.setAlternatePhoneNumber(request.getAlternatePhoneNumber());
	    
	    if (request.getDateOfJoining() != null)
	        employee.setDateOfJoining(request.getDateOfJoining());


	    if (request.getRole() != null) {
	        Role role = roleRepository.findByRoleCode(request.getRole())
	                .orElseThrow(() ->
	                        new RuntimeException("Invalid role code"));
	        employee.setRoleId(role.getId());
	    }

	    Employee updatedEmployee = employeeRepository.save(employee);

	    return ResponseEntity.ok(updatedEmployee);
	}

	public void deleteAttendance(Long empId) {
		try {
			List<Attendance> lisAttendances = attendanceRepository.findByEmpId(String.valueOf(empId));
			lisAttendances.forEach(emp -> {
				attendanceRepository.delete(emp);
			});
		}catch(Exception e) {
			throw new RuntimeException(e);
		}
	}
	
}