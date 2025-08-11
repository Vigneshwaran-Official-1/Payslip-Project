package com.employeeportal.Payslip.Service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.employeeportal.Payslip.Repository.AdminRepository;
import com.employeeportal.Payslip.Repository.EmployeeRepository;
import com.employeeportal.Payslip.entity.Admin;
import com.employeeportal.Payslip.entity.Employee;
@Service
public class UserDetailsServiceImpl implements UserDetailsService {

	@Autowired
	private AdminRepository adminRepo;

	@Autowired
	private EmployeeRepository employeeRepo;

	@Override
	public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {

		Optional<Admin> adminOpt = adminRepo.findByEmail(email);
		if (adminOpt.isPresent()) {
			Admin admin = adminOpt.get();
			return User.builder().username(admin.getEmail()).password(admin.getPassword()).roles(admin.getRole().name())
					.build();
		}

		Optional<Employee> employeeOpt = employeeRepo.findByEmail(email);
		if (employeeOpt.isPresent()) { 
			Employee emp = employeeOpt.get();
			return User.builder().username(emp.getEmail()).password(emp.getPassword()).roles(emp.getRole().name())
					.build();
		}

		throw new UsernameNotFoundException("User not found with email: " + email);
	}

}
