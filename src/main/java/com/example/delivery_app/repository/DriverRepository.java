package com.example.delivery_app.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.delivery_app.entity.Driver;

public interface DriverRepository extends JpaRepository<Driver, Long> {
}