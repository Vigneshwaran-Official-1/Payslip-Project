package com.employeeportal.Payslip.Service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.employeeportal.Payslip.Repository.AdminRepository;
import com.employeeportal.Payslip.entity.Admin;

@Service
public class AdminService {
	

    @Autowired
    private AdminRepository adminRepository;

    public Admin createAdmin(Admin admin) {
        return adminRepository.save(admin);
    }

    public Optional<Admin> getAdminById(Long id) {
        return adminRepository.findById(id);
    }
    public Optional<Admin> getAdminByUsername(String username) {
        return adminRepository.findByEmail(username);
    }
    public String deleteAdmin(Long id) {
        if (adminRepository.existsById(id)) {
            adminRepository.deleteById(id);
            return "Admin deleted successfully";
        } else {
            return "Admin not found";
        }
    }

}
