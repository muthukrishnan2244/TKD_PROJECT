package com.example.stockinventorysystem.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.example.stockinventorysystem.model.AdvanceDetails;
import com.example.stockinventorysystem.model.Supervisor;



public interface AdvanceDetailsRepository extends JpaRepository<AdvanceDetails,Long> {

	Optional<AdvanceDetails> findBySupervisor(Supervisor supervisor)throws Exception;
	
	@Query("select adv from AdvanceDetails adv")
	List<AdvanceDetails> getAllDetails()throws Exception;
	
	Optional<AdvanceDetails>  findByAdvId(Long advId);
}
