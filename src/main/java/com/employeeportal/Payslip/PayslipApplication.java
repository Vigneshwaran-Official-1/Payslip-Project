package com.employeeportal.Payslip;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication
@EntityScan(basePackages = "com.employeeportal.Payslip.entity")
@EnableJpaRepositories(basePackages = "com.employeeportal.Payslip.Repository")
@ComponentScan(basePackages = "com.employeeportal")

public class PayslipApplication {

	public static void main(String[] args) {
		SpringApplication.run(PayslipApplication.class, args);
	}

}
