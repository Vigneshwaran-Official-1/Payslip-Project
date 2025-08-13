package com.employeeportal.Payslip.Exception;

import java.time.LocalDateTime;

public class ErrorResponse {

	private  LocalDateTime times;
	private int status;
	private String error;
	private String message;
	
	public ErrorResponse(LocalDateTime times, int status, String error, String message) {
		
		this.times = times;
		this.status = status;
		this.error = error;
		this.message = message;
	}

	public LocalDateTime getTimes() {
		return times;
	}

	public void setTimes(LocalDateTime times) {
		this.times = times;
	}

	public int getStatus() {
		return status;
	}

	public void setStatus(int status) {
		this.status = status;
	}

	public String getError() {
		return error;
	}

	public void setError(String error) {
		this.error = error;
	}

	public String getMessage() {
		return message;
	}

	public void setMessage(String message) {
		this.message = message;
	}
	


	
	
}
