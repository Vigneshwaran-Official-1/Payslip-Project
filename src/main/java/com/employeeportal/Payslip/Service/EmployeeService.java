package com.employeeportal.Payslip.Service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.employeeportal.Payslip.Repository.EmployeeRepository;
import com.employeeportal.Payslip.Repository.PayslipRepository;
import com.employeeportal.Payslip.entity.Employee;
import com.employeeportal.Payslip.entity.Payslip;
@Service
public class EmployeeService {
	
	@Autowired
    private EmployeeRepository employeeRepository;

    @Autowired
    private PayslipRepository payslipRepository;

 
    public Employee registerEmployee(Employee employee) {
        return employeeRepository.save(employee);
    }

   
    public Optional<Employee> getEmployeeById(String empId) {
        return employeeRepository. findByEmpId(empId);
    }

    
    public Payslip uploadPayslip(Payslip payslip) {
        return payslipRepository.save(payslip);
    }

    
    public List<Payslip> getPayslipsByEmployeeId(String empId) {
        return payslipRepository. findByEmployeeEmpId(empId);
    }
//    public Optional<Employee> getEmployeById(String employeeId) {
//        return employeeRepository.findById(employeeId);
//    }

  
    public List<Employee> getAllEmployees() {
        return employeeRepository.findAll();
    }

   
    public List<Payslip> getAllPayslips() {
        return payslipRepository.findAll();
    
    }
    
    
    public Employee updateEmployee(String id, Employee update) throws Exception {
        Optional<Employee> existingEmpOpt = employeeRepository. findByEmpId(id);
        if (existingEmpOpt.isEmpty()) {
            throw new Exception("Employee with ID " + id + " not found");
        }

        Employee existingEmp = existingEmpOpt.get();

        
        existingEmp.setName(update.getName());
        existingEmp.setDesignation(update.getDesignation());
        existingEmp.setEmail(update.getEmail());
        existingEmp.setMobile(update.getMobile());
        existingEmp.setPanNo(update.getPanNo());
        existingEmp.setDob(update.getDob());
        existingEmp.setJoiningDate(update.getJoiningDate());
        existingEmp.setLocation(update.getLocation());
        existingEmp.setSalary(update.getSalary());

        return employeeRepository.save(existingEmp);
    }

    public String deleteEmployee(String id) throws Exception {
        Optional<Employee> existingEmpOpt = employeeRepository.findByEmpId(id);
        if (existingEmpOpt.isEmpty()) {
            throw new Exception("Employee with ID " + id + " not found");
        }

        employeeRepository.deleteById(id);
        return "Employee with ID " + id + " has been deleted successfully.";
    }

	
}
