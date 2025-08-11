package com.employeeportal.Payslip.entity;

import java.time.LocalDate;

import com.fasterxml.jackson.annotation.JsonFormat;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PayslipRequest {
	
	@NotBlank(message = "Employee ID is required")
    private String employeeId;

    @NotBlank(message = "Employee name is required")
    private String employeeName;

    // Company
    @NotBlank(message = "Company name is required")
    private String companyName;

    private String companyAddress;

    @NotBlank(message = "Designation is required")
    private String designation;
    
    private String fileName;
    private String filePath;

    // Salary
    @Positive(message = "Basic salary must be positive")
    private double basicSalary;

    private double hra;
    private double medical;
    private double conveyance;
    private double flexi;
    private double leaveTravel;
    private double special;

    @Pattern(regexp = "[A-Z]{5}[0-9]{4}[A-Z]{1}", message = "Invalid PAN number")
    private String panNo;

    @NotNull(message = "Date of birth is required")
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate dob;

    private String location;


    @NotNull(message = "Joining date is required")
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate joiningDate;

    // Deductions
    private double professionalTax;
    private double incomeTax;
    private double leaveDeductions;
    private double otherDeductions;
    private double tds;

    // Leave Info
    private int totalLeaves;
    private int leavesTaken;
    private int paidLeaves;
    private int lossOfPayLeaves;

    @Min(1) @Max(12)
    private int month;

    @Positive(message = "Year must be positive")
    private int year;
    
    
    
    
}
