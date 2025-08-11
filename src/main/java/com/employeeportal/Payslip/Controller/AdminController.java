package com.employeeportal.Payslip.Controller;

import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.time.LocalDate;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.server.ResponseStatusException;

import com.employeeportal.Payslip.Repository.EmployeeRepository;
import com.employeeportal.Payslip.Repository.PayslipRepository;
import com.employeeportal.Payslip.Service.AdminService;
import com.employeeportal.Payslip.Service.EmployeeService;
import com.employeeportal.Payslip.Service.PayslipService;
import com.employeeportal.Payslip.entity.Admin;
import com.employeeportal.Payslip.entity.Employee;
import com.employeeportal.Payslip.entity.Payslip;
import com.employeeportal.Payslip.entity.PayslipRequest;
import com.employeeportal.Payslip.entity.PayslipResponseDTO;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/admin")
@RequiredArgsConstructor
public class AdminController {
	@Autowired
	private AdminService adminService;
	@Autowired
	PayslipService payslipService;
	@Autowired
	private PayslipRepository payslipRepo;
	@Autowired
	private EmployeeRepository empRepo;
	@Autowired
	private PasswordEncoder passwordEncoder;
	@Autowired
	EmployeeService employeeService;

	@PostMapping("/save")
	public ResponseEntity<Admin> createAdmin(@RequestBody Admin admin) {
		admin.setPassword(passwordEncoder.encode(admin.getPassword()));
		Admin savedAdmin = adminService.createAdmin(admin);
		return ResponseEntity.ok(savedAdmin);
	}

	@GetMapping("/find/{id}")
	public ResponseEntity<?> getAdminById(@PathVariable Long id) {
		Optional<Admin> admin = adminService.getAdminById(id);
		return admin.isPresent() ? ResponseEntity.ok(admin.get()) : ResponseEntity.status(404).body("Admin not found");
	}

	@DeleteMapping("/delete/{id}")
	public ResponseEntity<String> deleteAdmin(@PathVariable Long id) {
		return ResponseEntity.ok(adminService.deleteAdmin(id));
	}


	@GetMapping("/find/{employeeId}")
	public ResponseEntity<List<Payslip>> getPayslipsByEmployeeId1(@PathVariable String employeeId) {
		List<Payslip> payslips = payslipService.getPayslipsByEmployeeId(employeeId);
		return ResponseEntity.ok(payslips);
	}
	
	// Upload payslip
    @PostMapping("/upload")
    public ResponseEntity<?> uploadPayslip(@RequestBody PayslipRequest request) {
        return payslipService.savePayslip(request);
    }

    // Get all payslips by employee ID
    @GetMapping("/{employeeId}")
    public ResponseEntity<List<Payslip>> getPayslipsByEmployeeId(@PathVariable String employeeId) {
        List<Payslip> payslips = payslipService.getPayslipsByEmployeeId(employeeId);
        return ResponseEntity.ok(payslips);
    }

  
    @GetMapping("/range")
    public ResponseEntity<List<Payslip>> getPayslipsByRange(
            @RequestParam String employeeId,
            @RequestParam int year,
            @RequestParam int startMonth,
            @RequestParam int endMonth) {
        List<Payslip> payslips = payslipService.getPayslipsByRange(employeeId, year, startMonth, endMonth);
        return ResponseEntity.ok(payslips);
    }

   
    @GetMapping("/download/{employeeId}")
    public ResponseEntity<?> downloadPayslip(@PathVariable String employeeId) {
        return payslipService.downloadPayslipByEmployeeId(employeeId);
    }
}

	
