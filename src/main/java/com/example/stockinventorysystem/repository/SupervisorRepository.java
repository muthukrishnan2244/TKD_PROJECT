package com.example.stockinventorysystem.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.stockinventorysystem.model.Supervisor;
import java.util.List;


public interface SupervisorRepository extends JpaRepository<Supervisor,Long>{

	Optional<Supervisor>  findBySupervisorName(String supervisorName);
}
