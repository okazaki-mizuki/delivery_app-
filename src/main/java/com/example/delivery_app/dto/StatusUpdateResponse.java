package com.example.delivery_app.dto;

import java.time.LocalDateTime;

public class StatusUpdateResponse {
	
	private Long reportId;
	private String status;
	private String previousStatus;
	private LocalDateTime departedAt;
	private LocalDateTime arrivedAt;
	private Integer durationMin;
	private String updatedBy;
	
	public StatusUpdateResponse(Long reportId, String status, String previousStatus, LocalDateTime departedAt, LocalDateTime arrivedAt, Integer durationMin, String updatedBy) {
		this.reportId = reportId;
		this.status = status;
		this.previousStatus = previousStatus;
		this.departedAt = departedAt;
		this.arrivedAt = arrivedAt;
		this.durationMin = durationMin;
		this.updatedBy = updatedBy;
	}
	
	public Long getReportId() {
		return reportId;
	}
	
	public String getStatus() {
		return status;
	}
	
	public String getPreviousStatus() {
		return previousStatus;
	}
	
	public LocalDateTime getDepartedAt() {
		return departedAt;
	}
	
	public LocalDateTime getArrivedAt() {
		return arrivedAt;
	}
	
	public Integer getDurationMin() {
		return durationMin;
	}
	
	public String getUpdatedBy() {
		return updatedBy;
	}
	

}
