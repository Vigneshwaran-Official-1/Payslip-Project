package com.employeeportal.Payslip.entity;

import java.time.LocalDate;
import java.util.Map;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PayslipResponseDTO {	
	
	private String employeeId;
    private String employeeName;
    private String designation;
    private String location;
    private MonthName month;
    private int year;
    private String fileName;           
    private String fileDownloadUrl;

    private Map<String, Double> earnings;
    private Map<String, Double> deductions;
    
    private double totalEarnings;
    private double totalDeductions;
    private double netSalary;
    
	public String getEmployeeId() {
		return employeeId;
	}
	public void setEmployeeId(String employeeId) {
		this.employeeId = employeeId;
	}
	public String getEmployeeName() {
		return employeeName;
	}
	public void setEmployeeName(String employeeName) {
		this.employeeName = employeeName;
	}
	public String getDesignation() {
		return designation;
	}
	public void setDesignation(String designation) {
		this.designation = designation;
	}
	public String getLocation() {
		return location;
	}
	public void setLocation(String location) {
		this.location = location;
	}
	public MonthName getMonth() {
		return month;
	}
	public void setMonth(MonthName month) {
		this.month = month;
	}
	public int getYear() {
		return year;
	}
	public void setYear(int year) {
		this.year = year;
	}
	
	public Map<String, Double> getEarnings() {
		return earnings;
	}
	public void setEarnings(Map<String, Double> earnings) {
		this.earnings = earnings;
	}
	public Map<String, Double> getDeductions() {
		return deductions;
	}
	public void setDeductions(Map<String, Double> deductions) {
		this.deductions = deductions;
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

   
    
    
    

}
