package com.example.stockinventorysystem.controller;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;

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
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.stockinventorysystem.dto.AdvanceDetailsRequest;
import com.example.stockinventorysystem.dto.AdvanceDetailsResponse;
import com.example.stockinventorysystem.dto.MessageResponse;
import com.example.stockinventorysystem.dto.StockInRequest;
import com.example.stockinventorysystem.dto.SupervisorRequest;
import com.example.stockinventorysystem.model.AdvanceDetails;
import com.example.stockinventorysystem.model.Supervisor;
import com.example.stockinventorysystem.repository.AdvanceDetailsRepository;
import com.example.stockinventorysystem.repository.SupervisorRepository;
import com.example.stockinventorysystem.service.SupervisorService;

@CrossOrigin
@RequestMapping("/api/supervisor")
@RestController
public class SupervisorController {

	@Autowired
	private SupervisorService supervisorService;
	@Autowired
	private SupervisorRepository supervisorRepository;
	@Autowired
	private AdvanceDetailsRepository advanceDetailsRepository;
	
	@PostMapping
    public ResponseEntity<?> createSupervisor(@RequestBody SupervisorRequest supervisorRequest) {
    	try {
    		Optional<Supervisor> superOptional = supervisorRepository.findBySupervisorName(supervisorRequest.getSupervisorName());
    		if(supervisorRequest.getSupervisorName() != null && !supervisorRequest.getSupervisorName().equals("")) {
    			 if(superOptional.isPresent()) {
   				  return ResponseEntity
   		                     .badRequest()
   		                     .body(new MessageResponse("Error: Record Already Exists")); 
   			 }
    		}
    	
    		supervisorService.createSupervisor(supervisorRequest);
    	}catch(Exception e) {
    		throw new RuntimeException(e);
    	}
        return ResponseEntity.status(HttpStatus.CREATED).body(Map.of(
                "message", "Data created successfully"
        ));
    }

	@PostMapping("/advanceDetails")
	public ResponseEntity<?> createAdvanceDetails(@RequestBody AdvanceDetailsRequest avAdvanceDetails){
		try {
			supervisorService.createAdvanceDetails(avAdvanceDetails);
		}catch(Exception e) {
			throw new RuntimeException(e);
		}
		  return ResponseEntity.status(HttpStatus.CREATED).body(Map.of(
	                "message", "Advance deatils has been saved successfully"
	        ));
	}
	
	@PutMapping("/advanceDetails")
	public ResponseEntity<?> updateAdvanceDetails(@RequestBody AdvanceDetailsRequest avAdvanceDetails){
		AdvanceDetailsResponse advanceDetailsResponse = new AdvanceDetailsResponse();
		try {
			 advanceDetailsResponse = supervisorService.updateAdvanceDetails(avAdvanceDetails.getAdvanceId(),
					avAdvanceDetails);
		}catch(Exception e) {
			throw new RuntimeException(e);
		}
		  return ResponseEntity.status(HttpStatus.OK).body(advanceDetailsResponse);
	}

	
	@GetMapping("/advanceDetails")
	public ResponseEntity<List<AdvanceDetailsResponse>> fetchAdvanceDetails(){
		List<AdvanceDetailsResponse> advanceDetailsResponse = new ArrayList<>();
	    try {
	    	advanceDetailsResponse = supervisorService.getAdvanceDetailsResponse();
	    }catch(Exception e) {
	    	throw new RuntimeException(e);
	    }
	    return new ResponseEntity<>(HttpStatus.OK).ok(advanceDetailsResponse);
	}
	
	 @DeleteMapping("/{id}")
	    //@PreAuthorize("hasRole('ADMIN')")
	    public ResponseEntity<?> deleteAdvance(@PathVariable Long id) {
	        return advanceDetailsRepository.findByAdvId(id)
	                .map(employee -> {
	                	advanceDetailsRepository.delete(employee);
	                    return ResponseEntity.ok(new MessageResponse("Advance record deleted successfully"));
	                })
	                .orElse(ResponseEntity.notFound().build());
	    }
}
