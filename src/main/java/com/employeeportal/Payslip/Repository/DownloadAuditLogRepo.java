package com.employeeportal.Payslip.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.employeeportal.Payslip.entity.DownloadAuditLog;
@Repository
public interface DownloadAuditLogRepo extends JpaRepository<DownloadAuditLog, Long>{
	 List<DownloadAuditLog> findByEmployeeEmpId(String empId);
}
