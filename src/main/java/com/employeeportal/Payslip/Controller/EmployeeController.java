package com.employeeportal.Payslip.Controller;


import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.ByteArrayResource;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.core.io.Resource;


import com.employeeportal.Payslip.Repository.DownloadAuditLogRepo;
import com.employeeportal.Payslip.Repository.EmployeeRepository;
import com.employeeportal.Payslip.Repository.PayslipRepository;
import com.employeeportal.Payslip.Service.EmployeeService;
import com.employeeportal.Payslip.entity.DownloadAuditLog;
import com.employeeportal.Payslip.entity.Employee;
import com.employeeportal.Payslip.entity.Payslip;

@RestController
@RequestMapping("/admin/emp")
public class EmployeeController {

	@Autowired
	EmployeeService empService;
	@Autowired
	PayslipRepository payRepo;
	@Autowired
	EmployeeRepository empRepo;
	@Autowired
	DownloadAuditLogRepo auditRepo;
	
	      @PreAuthorize("hasRole('ADMIN')")
	 	@PostMapping("/save")
	    public ResponseEntity<?> createEmployee(@RequestBody Employee emp) {
	        Employee createdEmp = empService.registerEmployee(emp);
	        return ResponseEntity.ok(createdEmp);
	    }

	    @GetMapping("/find/{id}")
	    public ResponseEntity<?> getEmployee(@PathVariable String id) {
	        try {
	            Optional<Employee> emp = empService.getEmployeeById(id);
	            return ResponseEntity.ok(emp);
	        } catch (Exception e) {
	            return ResponseEntity.status(404).body(e.getMessage());
	        }
	    }

	    
	    @PutMapping("/update/{id}")
	    public ResponseEntity<?> updateEmployee(@PathVariable String id, @RequestBody Employee update) {
	        try {
	            Employee updatedEmp = empService.updateEmployee(id, update);
	            return ResponseEntity.ok(updatedEmp);
	        } catch (Exception e) {
	            return ResponseEntity.status(404).body(e.getMessage());
	        }
	    }

	    
	    @DeleteMapping("/delete/{id}")
	    public ResponseEntity<?> deleteEmployee(@PathVariable String id) {
	        try {
	            String message = empService.deleteEmployee(id);
	            return ResponseEntity.ok(message);
	        } catch (Exception e) {
	            return ResponseEntity.status(404).body(e.getMessage());
	        }
	    }

	
	    @GetMapping("/payslip")
	    public ResponseEntity<List<Payslip>> getPayslipsByDateRange(
	            @RequestParam("id") String id,
	            @RequestParam("startMonth") int startMonth,
	            @RequestParam("startYear") int startYear,
	            @RequestParam("endMonth") int endMonth,
	            @RequestParam("endYear") int endYear
	    ) {
	        LocalDate startDate = LocalDate.of(startYear, startMonth, 1);
	        LocalDate endDate = LocalDate.of(endYear, endMonth, 28); // handle safe last day

	        List<Payslip> payslips = payRepo.findByEmployeeEmpIdAndUploadDateBetween(id, startDate, endDate);

	        return ResponseEntity.ok(payslips);
	    }
//	@GetMapping("/employee/payslips/{id}")
//	@PreAuthorize("hasRole('EMPLOYEE')")
//	public ResponseEntity<List<Payslip>> getEmployeePayslips(@PathVariable Long id) {
//	    Employee employee = empRepo.findById(id)
//	        .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Employee not found"));
//
//	    List<Payslip> payslips = employee.getPayslip();
//	    return ResponseEntity.ok(payslips);
//	}


}
