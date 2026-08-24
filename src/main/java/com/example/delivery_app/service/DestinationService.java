package com.example.delivery_app.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.delivery_app.entity.Destination;
import com.example.delivery_app.repository.DestinationRepository;

@Service
public class DestinationService {

    private final DestinationRepository destinationRepository;

    public DestinationService(DestinationRepository destinationRepository) {
        this.destinationRepository = destinationRepository;
    }

    public List<Destination> findAll() {
        return destinationRepository.findAll();
    }

    public Destination findById(Long id) {
        return destinationRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("配送先が見つかりません: id=" + id));
    }

    public void save(Destination destination) {
        destinationRepository.save(destination);
    }

    public void deleteById(Long id) {
        destinationRepository.deleteById(id);
    }
}