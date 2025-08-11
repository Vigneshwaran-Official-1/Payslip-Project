package com.employeeportal.Payslip.Controller;

import java.util.Collections;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.employeeportal.Payslip.Repository.AdminRepository;
import com.employeeportal.Payslip.config.JwtUtil;
import com.employeeportal.Payslip.entity.Admin;
import com.employeeportal.Payslip.entity.LoginRequest;
import com.employeeportal.Payslip.entity.Roles;

import jakarta.validation.Valid;
@RestController
@RequestMapping("/auth")
public class AuthController {

	
    @Autowired
    private JwtUtil jwtUtil;
    @Autowired
    private AdminRepository adminRepo;
    
    @Autowired
    private PasswordEncoder passwordEncoder;

    @PostMapping("/login")
    public ResponseEntity<?> login(@Valid @RequestBody LoginRequest request) {
        Optional<Admin> adminOpt = adminRepo.findByEmail(request.getUsername());

        if (adminOpt.isPresent()) {
            Admin admin = adminOpt.get();

            if (passwordEncoder.matches(request.getPassword(), admin.getPassword())) {
            	String roleStr = admin.getRole().name();
            	Roles roleEnum = Roles.valueOf(roleStr.trim().toUpperCase());
                String token = jwtUtil.generateToken(admin.getEmail(), roleEnum);
                return ResponseEntity.ok(Collections.singletonMap("token", token));
            } else {
                throw new BadCredentialsException("Invalid password");
            }

        } else {
            throw new UsernameNotFoundException("Admin not found with email: " + request.getUsername());
        }
    }
    }
