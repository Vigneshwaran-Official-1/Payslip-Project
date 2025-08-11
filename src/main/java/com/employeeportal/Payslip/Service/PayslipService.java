package com.employeeportal.Payslip.Service;

import java.io.File;
import java.io.FileInputStream;
import java.time.LocalDate;
import java.time.YearMonth;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.web.format.DateTimeFormatters;
import org.springframework.core.io.InputStreamResource;
import org.springframework.http.ContentDisposition;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import com.employeeportal.Payslip.Repository.EmployeeRepository;
import com.employeeportal.Payslip.Repository.PayslipRepository;
import com.employeeportal.Payslip.entity.Employee;
import com.employeeportal.Payslip.entity.Payslip;
import com.employeeportal.Payslip.entity.PayslipRequest;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class PayslipService {

	@Autowired
	private EmployeeRepository employeeRepo;
	@Autowired
	private PayslipRepository payslipRepository;
	@Autowired
	private EmployeeService employeeService;
	
	DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");

	public ResponseEntity<?> savePayslip(PayslipRequest request) {
	    // Step 1: Validate employee
	    Optional<Employee> employeeOpt = employeeService.getEmployeeById(request.getEmployeeId());
	    if (employeeOpt.isEmpty()) {
	        return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Employee ID not found!");
	    }
	    Employee employee = employeeOpt.get();

	    // Step 2: Calculate totals
	    double totalEarnings = calculateTotal(request);
	    double totalDeductions = calculateTotalDeductions(request);
	    double netSalary = totalEarnings - totalDeductions;

	    // Step 3: Create payslip
	    Payslip payslip = new Payslip();
	    payslip.setEmployee(employee); // ✅ IMPORTANT
	    payslip.setBasicSalary(request.getBasicSalary());
	    payslip.setHra(request.getHra());
	    payslip.setMedical(request.getMedical());
	    payslip.setConveyance(request.getConveyance());
	    payslip.setFlexi(request.getFlexi());
	    payslip.setLeaveDeductions(request.getLeaveDeductions());
	    payslip.setTds(request.getTds());
	    payslip.setTotalEarnings(totalEarnings);
	    payslip.setTotalDeductions(totalDeductions);
	    payslip.setNetSalary(netSalary);
	    payslip.setMonth(request.getMonth());
	    payslip.setYear(request.getYear());

	    // File details
	    payslip.setFileName(request.getFileName());
	    payslip.setFilePath(uploadDir + request.getFileName());
	    payslip.setUploadDate(LocalDate.now());

	    payslipRepository.save(payslip);

	    return ResponseEntity.ok("Payslip saved successfully for employee: " + employee.getName());
	}	
	private double calculateGrossSalary(PayslipRequest request) {
	    return request.getBasicSalary() 
	            + request.getHra() 
	            + request.getMedical() 
	            + request.getConveyance()
	            + request.getFlexi();
	}

	private double calculateTotalDeductions(PayslipRequest request) {
	    return request.getLeaveDeductions()  
	            + request.getOtherDeductions() 
	            + request.getTds();
	}

	private double calculateTotal(PayslipRequest request) {
		return request.getBasicSalary() + request.getHra() + request.getMedical() + request.getConveyance()
				+ request.getFlexi() - request.getLeaveDeductions();
	}

	public List<Payslip> getPayslipsByRange(String empId, int year, int startMonth, int endMonth) {
	    LocalDate startDate = LocalDate.of(year, startMonth, 1);
	    LocalDate endDate = LocalDate.of(year, endMonth, YearMonth.of(year, endMonth).lengthOfMonth());
	    return payslipRepository.findByEmployeeEmpIdAndUploadDateBetween(empId, startDate, endDate);
	}


	public List<Payslip> getPayslipsByEmployeeId(String employeeId) {
		return payslipRepository.findByEmployeeEmpId(employeeId);
	}

	private final String uploadDir = "C:/payslips/";

	public ResponseEntity<?> downloadPayslipByEmployeeId(String employeeId) {
		List<Payslip> list = payslipRepository.findByEmployeeEmpId(employeeId);
		if (list.isEmpty()) {
			return ResponseEntity.status(404).body("No payslip found for this employee.");
		}

		try {
			Payslip payslip = list.get(0);
			File file = new File(payslip.getFilePath());

			HttpHeaders headers = new HttpHeaders();
			headers.setContentDisposition(
					ContentDisposition.builder("attachment").filename(payslip.getFileName()).build());

			InputStreamResource resource = new InputStreamResource(new FileInputStream(file));

			return ResponseEntity.ok().headers(headers).contentType(MediaType.APPLICATION_PDF).body(resource);
		} catch (Exception e) {
			return ResponseEntity.status(500).body("Failed to download file.");
		}
	}

}
