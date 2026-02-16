package com.example.stockinventorysystem.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.example.stockinventorysystem.model.Employee;
import java.util.List;
import java.util.Optional;

@Repository
public interface EmployeeRepository extends JpaRepository<Employee, Long>{

	Optional<Employee> findByEmployeeName(String employeeName);
	
	List<Employee> findAll();
	
	Optional<Employee>  findById(Long id);
	
	@Query(value="select max(id) from employee",nativeQuery = true)
	Long getMaxEmpId();
	
	Optional<Employee> findByEmployeeNameOrEmployeeId(String employeeName,String empId);
	
}
