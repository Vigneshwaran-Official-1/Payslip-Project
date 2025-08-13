package com.employeeportal.Payslip.entity;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonManagedReference;

import jakarta.persistence.CascadeType;
import jakarta.persistence.CollectionTable;
import jakarta.persistence.Column;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.JoinColumn;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Employee {

	@Id
	@NotBlank(message = "Employee ID is required")
	@Column(name = "emp_id", length = 255)
	private String empId;

	@NotBlank(message = "Employee name is required")
	private String name;

	@NotBlank(message = "Designation is required")
	private String designation;

	@NotNull(message = "Date of Birth is required")
	private LocalDate dob;

	@NotNull(message = "Joining Date is required")
	private LocalDate joiningDate;

	@NotNull(message = "City is required")
	@Enumerated(EnumType.STRING)
	private City city;

	@NotNull(message = "State is required")
	@Enumerated(EnumType.STRING)
	private State state;

	@NotNull(message = "Nationality is required")
	@Enumerated(EnumType.STRING)
	private National national;

	@ElementCollection
	@CollectionTable(name = "employee_skills", joinColumns = @JoinColumn(name = "emp_id"))
	@Column(name = "skill")
	private List<String> skillSet;

	@Email(message = "Email should be valid")
	@NotBlank(message = "Email is required")
	private String email;

	@NotBlank(message = "Password is required")
	private String password;

	@Pattern(regexp = "\\d{10}", message = "Mobile number must be 10 digits")
	@NotBlank(message = "Mobile number is required")
	private String mobile;

	@Enumerated(EnumType.STRING)
	private Roles role;

	@OneToMany(mappedBy = "employee", cascade = CascadeType.ALL)
	@JsonManagedReference
	private List<Payslip> payslips;

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public Roles getRole() {
		return role;
	}

	public void setRole(Roles role) {
		this.role = role;
	}

	public String getEmpId() {
		return empId;
	}

	public void setEmpId(String empId) {
		this.empId = empId;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getDesignation() {
		return designation;
	}

	public void setDesignation(String designation) {
		this.designation = designation;
	}

	public LocalDate getDob() {
		return dob;
	}

	public void setDob(LocalDate dob) {
		this.dob = dob;
	}

	public LocalDate getJoiningDate() {
		return joiningDate;
	}

	public void setJoiningDate(LocalDate joiningDate) {
		this.joiningDate = joiningDate;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getMobile() {
		return mobile;
	}

	public void setMobile(String mobile) {
		this.mobile = mobile;
	}

	public List<Payslip> getPayslips() {
		return payslips;
	}

	public City getCity() {
		return city;
	}

	public void setCity(City city) {
		this.city = city;
	}

	public State getState() {
		return state;
	}

	public void setState(State state) {
		this.state = state;
	}

	public National getNational() {
		return national;
	}

	public void setNational(National national) {
		this.national = national;
	}

	public List<String> getSkillSet() {
		return skillSet;
	}

	public void setSkillSet(List<String> skillSet) {
		this.skillSet = skillSet;
	}

	public void setPayslips(List<Payslip> payslips) {
		this.payslips = payslips;
	}

}
