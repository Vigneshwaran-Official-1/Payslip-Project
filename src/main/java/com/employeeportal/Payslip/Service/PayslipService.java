package com.employeeportal.Payslip.Service;

import java.io.File;
import java.io.FileInputStream;
import java.time.LocalDate;
import java.time.YearMonth;
import java.time.format.DateTimeFormatter;
import java.util.Comparator;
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

import com.employeeportal.Payslip.Exception.ResourceNotFoundException;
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
	
	  private final String uploadDir = "C:/payslips/";

	    public void createUploadDirIfNotExists() {
	        File directory = new File(uploadDir);
	        if (!directory.exists()) {
	            boolean created = directory.mkdirs();
	            if (!created) {
	                throw new RuntimeException("Could not create upload directory");
	            }
	        }
	    }
	    public ResponseEntity<String> savePayslip(PayslipRequest request) {
	        try {
	            Employee employee = employeeRepo.findById(request.getEmployeeId())
	                .orElseThrow(() -> new ResourceNotFoundException("Employee ID not found!"));

	            createUploadDirIfNotExists();

	            double totalEarnings = calculateGrossSalary(request);
	            double totalDeductions = calculateTotalDeductions(request);
	            double netSalary = totalEarnings - totalDeductions;

	            Payslip payslip = new Payslip();
	            payslip.setEmployee(employee);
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
	            payslip.setUploadDate(LocalDate.now());

	            String fileName = "payslip_" + request.getMonth().name().toLowerCase() + "_" + request.getYear() + ".pdf";
	            String filePath = uploadDir + fileName;
	            payslip.setFileName(fileName);
	            payslip.setFilePath(filePath);

	            payslipRepository.save(payslip);

	            return ResponseEntity.ok("Payslip saved successfully for employee: " + employee.getName());

	        } catch (Exception e) {
	            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
	                                 .body("Failed to save payslip due to: " + e.getMessage());
	        }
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

	public List<Payslip> getPayslipsByRange(String empId, int year, int startMonth, int endMonth) throws ResourceNotFoundException {
	    if (startMonth < 1 || startMonth > 12) {
	        throw new IllegalArgumentException("startMonth must be between 1 and 12");
	    }
	    if (endMonth < 1 || endMonth > 12) {
	        throw new IllegalArgumentException("endMonth must be between 1 and 12");
	    }
	    if (startMonth > endMonth) {
	        throw new IllegalArgumentException("startMonth cannot be greater than endMonth");
	    }

	    LocalDate startDate = LocalDate.of(year, startMonth, 1);
	    LocalDate endDate = LocalDate.of(year, endMonth, YearMonth.of(year, endMonth).lengthOfMonth());

	    List<Payslip> payslips = payslipRepository.findByEmployeeEmpIdAndUploadDateBetween(empId, startDate, endDate);
	    if (payslips == null || payslips.isEmpty()) {
	        throw new ResourceNotFoundException("No payslips found for employee in the given date range.");
	    }
	    return payslips;
	}


	public List<Payslip> getPayslipsByEmployeeId(String employeeId) throws ResourceNotFoundException {
	    List<Payslip> payslips = payslipRepository.findByEmployeeEmpId(employeeId);
	    if (payslips == null || payslips.isEmpty()) {
	        throw new ResourceNotFoundException("No payslips found for employee ID: " + employeeId);
	    }
	    return payslips;
	}




	public ResponseEntity<?> downloadPayslipByEmployeeId(String employeeId) {
	    List<Payslip> list = payslipRepository.findByEmployeeEmpId(employeeId);
	    if (list.isEmpty()) {
	        return ResponseEntity.status(HttpStatus.NOT_FOUND).body("No payslip found for this employee.");
	    }

	    try {
	        Payslip payslip = list.stream()
	                              .max(Comparator.comparing(Payslip::getUploadDate))
	                              .orElse(null);

	        if (payslip == null) {
	            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("No payslip available.");
	        }

	        File file = new File(payslip.getFilePath());

	        if (!file.exists() || !file.canRead()) {
	            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Payslip file not found.");
	        }

	        HttpHeaders headers = new HttpHeaders();
	        headers.setContentDisposition(
	            ContentDisposition.builder("attachment").filename(payslip.getFileName()).build());

	        InputStreamResource resource = new InputStreamResource(new FileInputStream(file));

	        return ResponseEntity.ok()
	                             .headers(headers)
	                             .contentType(MediaType.APPLICATION_PDF)
	                             .body(resource);

	    } catch (Exception e) {
	        
	        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Failed to download file.");
	    }
	}

}
