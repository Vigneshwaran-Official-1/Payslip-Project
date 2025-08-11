package com.employeeportal.Payslip.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.employeeportal.Payslip.entity.Employee;
import com.employeeportal.Payslip.entity.Payslip;
@Repository
public interface PayslipRepository extends JpaRepository<Payslip, Long> {
		
//	  List<Payslip> findByEmployeeId(String id);
//	  Optional<Employee> findByEmployeeId(String employeeId);
//	  List<Payslip> findByEmployeeIdAndUploadDateBetween(String empId, LocalDate start, LocalDate end);
//	  List<Payslip> findByEmployeeIdAndYearAndMonthBetween(String empId, int year, int startMonth, int endMonth);
	  
//	  List<Payslip> findByEmployeeId(String empId);
		List<Payslip> findByEmployeeEmpId(String empId);
//	  @Query("SELECT p FROM Payslip p WHERE p.employee.empId = :empId AND p.uploadDate BETWEEN :start AND :end")
//	  List<Payslip> findPayslips(@Param("empId") String empId, @Param("start") LocalDate start, @Param("end") LocalDate end);
	  List<Payslip> findByEmployeeEmpIdAndUploadDateBetween(String empId, LocalDate startDate, LocalDate endDate);

	  
	  

	
}
