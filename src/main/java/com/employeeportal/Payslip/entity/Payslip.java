package com.employeeportal.Payslip.entity;

import java.time.LocalDate;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonBackReference;

import lombok.*;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;
import jakarta.validation.constraints.PositiveOrZero;

@Entity
@Table(name = "payslip")
public class Payslip {
	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "emp_id", referencedColumnName = "emp_id", nullable = false)
    @NotNull(message = "Employee is required")
    @JsonBackReference
    private Employee employee;

    @PastOrPresent(message = "Upload date cannot be in the future")
    private LocalDate uploadDate;
    
    @NotBlank(message = "File name is required")
    private String fileName;

    @NotBlank(message = "File path is required")
    private String filePath;

    @Enumerated(EnumType.STRING)
    private MonthName month;

    @Min(value = 2000, message = "Year must be greater than or equal to 2000")
    private int year;

    @PositiveOrZero(message = "Basic salary must be zero or positive")
    private double basicSalary;

    @PositiveOrZero(message = "HRA must be zero or positive")
    private double hra;

    @PositiveOrZero(message = "Medical allowance must be zero or positive")
    private double medical;

    @PositiveOrZero(message = "Conveyance must be zero or positive")
    private double conveyance;

    @PositiveOrZero(message = "Flexi pay must be zero or positive")
    private double flexi;

    @PositiveOrZero(message = "Leave deductions must be zero or positive")
    private double leaveDeductions;

    @PositiveOrZero(message = "TDS must be zero or positive")
    private double tds;

    @PositiveOrZero(message = "Total earnings must be zero or positive")
    private double totalEarnings;

    @PositiveOrZero(message = "Total deductions must be zero or positive")
    private double totalDeductions;

    @PositiveOrZero(message = "Net salary must be zero or positive")
    private double netSalary;

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public Employee getEmployee() {
		return employee;
	}

	public void setEmployee(Employee employee) {
		this.employee = employee;
	}

	public LocalDate getUploadDate() {
		return uploadDate;
	}

	public void setUploadDate(LocalDate uploadDate) {
		this.uploadDate = uploadDate;
	}

	public String getFileName() {
		return fileName;
	}

	public void setFileName(String fileName) {
		this.fileName = fileName;
	}

	public String getFilePath() {
		return filePath;
	}

	public void setFilePath(String filePath) {
		this.filePath = filePath;
	}

	

	public int getYear() {
		return year;
	}

	public void setYear(int year) {
		this.year = year;
	}

	public double getBasicSalary() {
		return basicSalary;
	}

	public void setBasicSalary(double basicSalary) {
		this.basicSalary = basicSalary;
	}

	public double getHra() {
		return hra;
	}

	public void setHra(double hra) {
		this.hra = hra;
	}

	public double getMedical() {
		return medical;
	}

	public void setMedical(double medical) {
		this.medical = medical;
	}

	public double getConveyance() {
		return conveyance;
	}

	public void setConveyance(double conveyance) {
		this.conveyance = conveyance;
	}

	public double getFlexi() {
		return flexi;
	}

	public void setFlexi(double flexi) {
		this.flexi = flexi;
	}

	public double getLeaveDeductions() {
		return leaveDeductions;
	}

	public void setLeaveDeductions(double leaveDeductions) {
		this.leaveDeductions = leaveDeductions;
	}

	public double getTds() {
		return tds;
	}

	public void setTds(double tds) {
		this.tds = tds;
	}

	public double getTotalEarnings() {
		return totalEarnings;
	}

	public void setTotalEarnings(double totalEarnings) {
		this.totalEarnings = totalEarnings;
	}

	public double getTotalDeductions() {
		return totalDeductions;
	}

	public void setTotalDeductions(double totalDeductions) {
		this.totalDeductions = totalDeductions;
	}

	public double getNetSalary() {
		return netSalary;
	}

	public void setNetSalary(double netSalary) {
		this.netSalary = netSalary;
	}

	public MonthName getMonth() {
		return month;
	}

	public void setMonth(MonthName month) {
		this.month = month;
	}
	
    

	}
