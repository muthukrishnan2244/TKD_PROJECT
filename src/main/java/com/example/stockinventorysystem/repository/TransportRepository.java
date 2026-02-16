package com.example.stockinventorysystem.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.stockinventorysystem.model.Transport;
import java.util.List;


public interface TransportRepository extends JpaRepository<Transport,Long> {

	Optional<Transport>  findByTransportName(String transportName);
	
	Optional<Transport>  findByTransportId(Long transportId);
	
}
