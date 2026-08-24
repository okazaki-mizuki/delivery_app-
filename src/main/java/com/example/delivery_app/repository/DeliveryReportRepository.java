package com.example.delivery_app.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.delivery_app.entity.DeliveryReport;

public interface DeliveryReportRepository extends JpaRepository<DeliveryReport, Long> {

    List<DeliveryReport> findByDriverId(Long driverId);
}