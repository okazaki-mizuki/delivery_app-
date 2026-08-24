package com.example.delivery_app.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.delivery_app.entity.Driver;
import com.example.delivery_app.repository.DriverRepository;

@Service
public class DriverService {

    private final DriverRepository driverRepository;

    public DriverService(DriverRepository driverRepository) {
        this.driverRepository = driverRepository;
    }

    public List<Driver> findAll() {
        return driverRepository.findAll();
    }

    public Driver findById(Long id) {
        return driverRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("ドライバーが見つかりません: id=" + id));
    }

    public void save(Driver driver) {
        driverRepository.save(driver);
    }

    public void deleteById(Long id) {
        driverRepository.deleteById(id);
    }
}