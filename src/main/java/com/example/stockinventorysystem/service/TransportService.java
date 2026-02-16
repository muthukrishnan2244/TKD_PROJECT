package com.example.stockinventorysystem.service;

import java.util.List;
import java.util.Optional;
import java.util.function.Consumer;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.stockinventorysystem.dto.TransportDTO;
import com.example.stockinventorysystem.dto.TransportResponseDTO;
import com.example.stockinventorysystem.model.Employee;
import com.example.stockinventorysystem.model.Role;
import com.example.stockinventorysystem.model.Supervisor;
import com.example.stockinventorysystem.model.Transport;
import com.example.stockinventorysystem.repository.EmployeeRepository;
import com.example.stockinventorysystem.repository.RoleRepository;
import com.example.stockinventorysystem.repository.SupervisorRepository;
import com.example.stockinventorysystem.repository.TransportRepository;

import jakarta.transaction.Transactional;

@Service
public class TransportService {

	  private final TransportRepository transportRepository;
	  private final SupervisorRepository supervisorRepository;
	  @Autowired
	  private EmployeeRepository employeeRepository;
	  @Autowired
	  private RoleRepository roleRepository;
	  public TransportService(TransportRepository transportRepository, SupervisorRepository supervisorRepository) {
		super();
		this.transportRepository = transportRepository;
		this.supervisorRepository = supervisorRepository;
	  }
	  
	  public Transport saveTransport(TransportDTO dto) {
//		 Supervisor supOptional = supervisorRepository.findBySupervisorName(dto.getSupervisorName())
//				  .orElseThrow(() -> new RuntimeException("Supervisor not found with id: " + dto.getSupervisorName()));
		  
		  Optional<Role> roleOptional = Optional.empty();
			 Optional<Employee> emplOptional = employeeRepository.findByEmployeeName(dto.getSupervisorName());
			 if(emplOptional.isPresent()) {
				 roleOptional = roleRepository.findById(emplOptional.get().getRoleId());
			 }
			  if(roleOptional.isEmpty() && !roleOptional.get().getRoleName().equalsIgnoreCase("Supervisor")) {
				  throw new RuntimeException("Supervisor does not exists");
			  }
		  try {
			  Transport transport = new Transport();
		        transport.setTransportName(dto.getTransportName());
		        transport.setDate(dto.getDate());
		        transport.setDcNumber(dto.getDcNumber());
		        transport.setVehicleType(dto.getVehicleType());
		        transport.setVehicleProvider(dto.getVehicleProvider());
		        transport.setTransporterName(dto.getTransporterName());
		        transport.setStartingReading(dto.getStartingReading());
		        transport.setEndingReading(dto.getEndingReading());
		        transport.setTotalHours(dto.getTotalHours());
		        transport.setTotalAmount(dto.getTotalAmount());
		        transport.setAdvance(dto.getAdvance());
		        transport.setBalance(dto.getBalance());
		        transport.setSupervisor(emplOptional.get());
		        transport.setTimeIn(dto.getTimeIn());
		        transport.setTimeOut(dto.getTimeOut());
		        transport.setTotalReading(dto.getTotalReading());
		        transport.setShiftType(dto.getShiftType());
		        transport.setStartDate(dto.getStartDate());
		        transport.setEndDate(dto.getEndDate());
		        transport.setNumberOfDays(dto.getNumberOfDays());
		        transport.setNumberOfLoads(dto.getNumberOfLoads());
		        transport.setGrossWeight(dto.getGrossWeight());
		        transport.setTareWeight(dto.getTareWeight());
		        transport.setNetWeight(dto.getNetWeight());
		        transport.setSites(dto.getSites());
		        return transportRepository.save(transport);
		  }catch(Exception e) {
			  throw new RuntimeException(e);
		  }
	  }
	  
	  
	  public List<TransportResponseDTO> getAllTransports() {
		  List<Transport> transport = transportRepository.findAll();
		  List<TransportResponseDTO> liTransportResponseDTOs = transport.stream().map(trans -> {
			  TransportResponseDTO transportResponseDTO = new TransportResponseDTO();
			  transportResponseDTO.setTransportId(trans.getTransportId());
			  transportResponseDTO.setAdvance(trans.getAdvance());
			  transportResponseDTO.setBalance(trans.getBalance());
			  transportResponseDTO.setDate(trans.getDate());
			  transportResponseDTO.setDcNumber(trans.getDcNumber());
			  transportResponseDTO.setEndingReading(trans.getEndingReading());
			  transportResponseDTO.setStartingReading(trans.getStartingReading());
			  transportResponseDTO.setSupervisorName(trans.getSupervisor().getEmployeeName());
			  transportResponseDTO.setTotalAmount(trans.getTotalAmount());
			  transportResponseDTO.setTotalHours(trans.getTotalHours());
			  transportResponseDTO.setTransporterName(trans.getTransporterName());
			  transportResponseDTO.setVehicleProvider(trans.getVehicleProvider());
			  transportResponseDTO.setVehicleType(trans.getVehicleType());
			  transportResponseDTO.setTimeIn(trans.getTimeIn());
			  transportResponseDTO.setTimeOut(trans.getTimeOut());
			  transportResponseDTO.setTransportName(trans.getTransportName());
			  transportResponseDTO.setTotalReading(trans.getTotalReading());
			  transportResponseDTO.setShiftType(trans.getShiftType());
			  transportResponseDTO.setStartDate(trans.getStartDate());
			  transportResponseDTO.setEndDate(trans.getEndDate());
			  transportResponseDTO.setNumberOfDays(trans.getNumberOfDays());
			  transportResponseDTO.setNumberOfLoads(trans.getNumberOfLoads());
			  transportResponseDTO.setGrossWeight(trans.getGrossWeight());
			  transportResponseDTO.setTareWeight(trans.getTareWeight());
		        transportResponseDTO.setNetWeight(trans.getNetWeight());
		        transportResponseDTO.setSites(trans.getSites());
			  return transportResponseDTO;
		  }).collect(Collectors.toList());
	        return liTransportResponseDTOs;
	  }
	  
	  @Transactional
	  public Transport updateTransport(TransportDTO dto) {

	      // 1. Fetch existing Transport (MANDATORY for update)
		  System.out.println(dto.getId()+"=================dto.getId()");
	      Transport transport = transportRepository.findById(dto.getId())
	              .orElseThrow(() ->
	                      new RuntimeException("Transport not found with id: " + dto.getId())
	              );

	      // 2. Update supervisor ONLY if provided
	      if (dto.getSupervisorName() != null) {
	    	  Optional<Role> roleOptional = Optional.empty();
				 Optional<Employee> emplOptional = employeeRepository.findByEmployeeName(dto.getSupervisorName());
				 if(emplOptional.isPresent()) {
					 roleOptional = roleRepository.findById(emplOptional.get().getRoleId());
				 }
				  if(roleOptional.isEmpty() && !roleOptional.get().getRoleName().equalsIgnoreCase("Supervisor")) {
					  throw new RuntimeException("Supervisor does not exists");
				  }
	          transport.setSupervisor(emplOptional.get());
	      }
	      // 3. Update fields
	      setIfNotNull(dto.getTransportName(), transport::setTransportName);
	      setIfNotNull(dto.getDate(), transport::setDate);
	      setIfNotNull(dto.getDcNumber(), transport::setDcNumber);
	      setIfNotNull(dto.getVehicleType(), transport::setVehicleType);
	      setIfNotNull(dto.getVehicleProvider(), transport::setVehicleProvider);
	      setIfNotNull(dto.getTransporterName(), transport::setTransporterName);
	      setIfNotNull(dto.getStartingReading(), transport::setStartingReading);
	      setIfNotNull(dto.getEndingReading(), transport::setEndingReading);
	      setIfNotNull(dto.getTotalHours(), transport::setTotalHours);
	      setIfNotNull(dto.getTotalAmount(), transport::setTotalAmount);
	      setIfNotNull(dto.getAdvance(), transport::setAdvance);
	      setIfNotNull(dto.getBalance(), transport::setBalance);
	      setIfNotNull(dto.getTimeIn(),transport::setTimeIn);
	      setIfNotNull(dto.getTimeOut(), transport::setTimeOut);

	      setIfNotNull(dto.getTotalReading(), transport::setTotalReading);
	      setIfNotNull(dto.getShiftType(), transport::setShiftType);
	      setIfNotNull(dto.getStartDate(), transport::setStartDate);
	      setIfNotNull(dto.getEndDate(), transport::setEndDate);
	      setIfNotNull(dto.getNumberOfDays(), transport::setNumberOfDays);
	      setIfNotNull(dto.getNumberOfLoads(), transport::setNumberOfLoads);
	      setIfNotNull(dto.getGrossWeight(), transport::setGrossWeight);
	      setIfNotNull(dto.getTareWeight(), transport::setTareWeight);
	      setIfNotNull(dto.getNetWeight(), transport::setNetWeight);
	      setIfNotNull(dto.getSites(), transport::setSites);

	      // 4. Save updated entity
	      return transportRepository.save(transport);
	  }

	  
	  private <T> void setIfNotNull(T value, Consumer<T> setter) {
		    if (value != null) {
		        setter.accept(value);
		    }
		}

}
