package com.employeeportal.Payslip.Repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.employeeportal.Payslip.entity.Employee;
@Repository
public interface EmployeeRepository extends JpaRepository<Employee, String>{
	
//	Optional<Employee> findByEmail(String email);
	
	Optional<Employee> findByEmail(String email);
//	Optional<Employee> findByEmployeeEmpId(String empId);
	  Optional<Employee> findByEmpId(String empId);


	

}
