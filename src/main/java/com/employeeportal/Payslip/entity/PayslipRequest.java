package com.employeeportal.Payslip.entity;

import java.time.LocalDate;

import com.fasterxml.jackson.annotation.JsonFormat;

import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;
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

    @NotBlank(message = "Company name is required")
    private String companyName;

    private String companyAddress;

    @NotBlank(message = "Designation is required")
    private String designation;

  
    @Positive(message = "Basic salary must be positive")
    private double basicSalary;

    @PositiveOrZero(message = "HRA must be zero or positive")
    private double hra;

    @PositiveOrZero(message = "Medical allowance must be zero or positive")
    private double medical;

    @PositiveOrZero(message = "Conveyance must be zero or positive")
    private double conveyance;

    @PositiveOrZero(message = "Flexi pay must be zero or positive")
    private double flexi;

    @PositiveOrZero(message = "Leave travel must be zero or positive")
    private double leaveTravel;

    @PositiveOrZero(message = "Special allowance must be zero or positive")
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

    
    @PositiveOrZero(message = "Professional tax must be zero or positive")
    private double professionalTax;

    @PositiveOrZero(message = "Income tax must be zero or positive")
    private double incomeTax;

    @PositiveOrZero(message = "Leave deductions must be zero or positive")
    private double leaveDeductions;

    @PositiveOrZero(message = "Other deductions must be zero or positive")
    private double otherDeductions;

    @PositiveOrZero(message = "TDS must be zero or positive")
    private double tds;

  
    @Min(value = 0, message = "Total leaves cannot be negative")
    private int totalLeaves;

    @Min(value = 0, message = "Leaves taken cannot be negative")
    private int leavesTaken;

    @Min(value = 0, message = "Paid leaves cannot be negative")
    private int paidLeaves;

    @Min(value = 0, message = "Loss of pay leaves cannot be negative")
    private int lossOfPayLeaves;
    
    @Enumerated(EnumType.STRING)
    @NotNull(message = "Month is required")
    private MonthName month;

    @Positive(message = "Year must be positive")
    private int year;
    
    
    
    
}
