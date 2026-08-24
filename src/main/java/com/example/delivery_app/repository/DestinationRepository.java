package com.example.delivery_app.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.delivery_app.entity.Destination;

public interface DestinationRepository extends JpaRepository<Destination, Long> {
}