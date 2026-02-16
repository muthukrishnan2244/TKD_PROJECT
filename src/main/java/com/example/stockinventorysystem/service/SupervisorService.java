package com.example.stockinventorysystem.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.function.Consumer;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.stockinventorysystem.dto.AdvanceDetailsRequest;
import com.example.stockinventorysystem.dto.AdvanceDetailsResponse;
import com.example.stockinventorysystem.dto.SupervisorRequest;
import com.example.stockinventorysystem.model.AdvanceDetails;
import com.example.stockinventorysystem.model.Attendance;
import com.example.stockinventorysystem.model.Employee;
import com.example.stockinventorysystem.model.Role;
import com.example.stockinventorysystem.model.Supervisor;
import com.example.stockinventorysystem.repository.AdvanceDetailsRepository;
import com.example.stockinventorysystem.repository.EmployeeRepository;
import com.example.stockinventorysystem.repository.RoleRepository;
import com.example.stockinventorysystem.repository.SupervisorRepository;

import jakarta.transaction.Transactional;

@Service
public class SupervisorService {

	@Autowired
	private SupervisorRepository supervisorRepository;
	@Autowired
	private AdvanceDetailsRepository advanceDetailsRepository;
	@Autowired
	private EmployeeRepository employeeRepository;
	@Autowired
	private RoleRepository roleRepository;
	
	
	public void createSupervisor(SupervisorRequest supervisorRequest) {
		try {
			Supervisor supervisor = new Supervisor();
			supervisor.setContactNumber(supervisorRequest.getContactNumber());
			supervisor.setEmail(supervisorRequest.getEmail());
			supervisor.setSupervisorName(supervisorRequest.getSupervisorName());
			supervisorRepository.save(supervisor);
		}catch(Exception e) {
			throw new RuntimeException(e);
		}
	}
	

	public void createAdvanceDetails(AdvanceDetailsRequest avAdvanceDetails) {
		AdvanceDetails advanceDetails = new AdvanceDetails();
		try {
			Optional<Role> roleOptional = Optional.empty();
			 Optional<Employee> emplOptional = employeeRepository.findByEmployeeName(avAdvanceDetails.getSupervisorName());
			 if(emplOptional.isPresent()) {
				 roleOptional = roleRepository.findById(emplOptional.get().getRoleId());
			 }
			  if(roleOptional.isEmpty() && !roleOptional.get().getRoleName().equalsIgnoreCase("Supervisor")) {
				  throw new RuntimeException("Supervisor does not exists");
			  }
			  advanceDetails.setComments(avAdvanceDetails.getComments());
			  advanceDetails.setModeOfTranscation(avAdvanceDetails.getModeOfTranscation());
			  advanceDetails.setTranscationDate(avAdvanceDetails.getDateOfTranscation());
			  advanceDetails.setTranscationId(avAdvanceDetails.getTranscationId());
			  advanceDetails.setSupervisor(emplOptional.get());
			  advanceDetails.setAmount(avAdvanceDetails.getAmount());
			  advanceDetails.setChequeNo(avAdvanceDetails.getChequeNo());
			  advanceDetailsRepository.save(advanceDetails);
		}catch(Exception e) {
			throw new RuntimeException(e);
		}
	}
	
	public List<AdvanceDetailsResponse> getAdvanceDetailsResponse() {
		List<AdvanceDetailsResponse> advanceDetailsResponse =  new ArrayList<>();
		try {
           List<AdvanceDetails> listAdvanceDetails = advanceDetailsRepository.getAllDetails();
           advanceDetailsResponse = listAdvanceDetails.stream().map(adv -> {
        	   AdvanceDetailsResponse advanceDetailsRes = new AdvanceDetailsResponse();
        	   advanceDetailsRes.setAdvanceId(adv.getAdvId());
        	   advanceDetailsRes.setComments(adv.getComments());
        	   advanceDetailsRes.setDateOfTranscation(adv.getTranscationDate());
        	   advanceDetailsRes.setModeOfTranscation(adv.getModeOfTranscation());
        	   advanceDetailsRes.setTranscationId(adv.getTranscationId());
        	   advanceDetailsRes.setAmount(adv.getAmount());
        	   advanceDetailsRes.setChequeNo(adv.getChequeNo());
        	   Optional<Employee> emOptional = employeeRepository.findByEmployeeName(adv.getSupervisor().getEmployeeName());
        	   advanceDetailsRes.setSupervisorName(emOptional.get().getEmployeeName());
        	   return advanceDetailsRes;
           }).collect(Collectors.toList());
		}catch (Exception e) {
			 throw new RuntimeException(e);
		}
		return advanceDetailsResponse;
	}
	
	
	@Transactional
	public AdvanceDetailsResponse updateAdvanceDetails(
	        Long advanceId,
	        AdvanceDetailsRequest request) {

	    AdvanceDetails advance = advanceDetailsRepository.findById(advanceId)
	            .orElseThrow(() ->
	                    new RuntimeException("Advance details not found for id: " + advanceId));

	    updateIfNotNull(request.getComments(), advance::setComments);
	    updateIfNotNull(request.getDateOfTranscation(), advance::setTranscationDate);
	    updateIfNotNull(request.getModeOfTranscation(), advance::setModeOfTranscation);
	    updateIfNotNull(request.getTranscationId(), advance::setTranscationId);
	    updateIfNotNull(request.getAmount(), advance::setAmount);
	    updateIfNotNull(request.getChequeNo(), advance::setChequeNo);

	    if (request.getSupervisorName() != null) {
	        Employee supervisor = employeeRepository
	                .findByEmployeeName(request.getSupervisorName())
	                .orElseThrow(() ->
	                        new RuntimeException("Invalid supervisor name"));
	        advance.setSupervisor(supervisor);
	    }

	    return mapToResponse(advance);
	}

	
	private <T> void updateIfNotNull(T value, Consumer<T> setter) {
	    if (value != null) {
	        setter.accept(value);
	    }
	}
	
	private AdvanceDetailsResponse mapToResponse(AdvanceDetails adv) {
	    AdvanceDetailsResponse res = new AdvanceDetailsResponse();
	    res.setAdvanceId(adv.getAdvId());
	    res.setComments(adv.getComments());
	    res.setDateOfTranscation(adv.getTranscationDate());
	    res.setModeOfTranscation(adv.getModeOfTranscation());
	    res.setTranscationId(adv.getTranscationId());
	    res.setChequeNo(adv.getChequeNo());
	    res.setAmount(adv.getAmount());
	    if (adv.getSupervisor() != null) {
	        res.setSupervisorName(adv.getSupervisor().getEmployeeName());
	    }

	    return res;
	}



}
