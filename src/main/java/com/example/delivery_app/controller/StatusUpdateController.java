package com.example.delivery_app.controller;

import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.delivery_app.dto.StatusUpdateRequest;
import com.example.delivery_app.dto.StatusUpdateResponse;
import com.example.delivery_app.entity.DeliveryReport;
import com.example.delivery_app.entity.User;
import com.example.delivery_app.repository.UserRepository;
import com.example.delivery_app.service.DeliveryReportService;

@RestController
public class StatusUpdateController {

    private final DeliveryReportService deliveryReportService;
    private final UserRepository userRepository;

    public StatusUpdateController(DeliveryReportService deliveryReportService, UserRepository userRepository) {
        this.deliveryReportService = deliveryReportService;
        this.userRepository = userRepository;
    }

    @PatchMapping("/api/reports/{id}/status")
    public StatusUpdateResponse updateStatus(@PathVariable Long id,
                                              @RequestBody StatusUpdateRequest request,
                                              Authentication authentication) {

        User loginUser = userRepository.findByUsername(authentication.getName())
                .orElseThrow(() -> new IllegalStateException("ログインユーザーが見つかりません"));

        String previousStatus = deliveryReportService.findById(id).getStatus().name();

        DeliveryReport updated = deliveryReportService.updateStatusToArrived(
                id,
                loginUser,
                request.getUserId(),
                request.getEventAt().toLocalDateTime(),
                request.getLocation().getLatitude(),
                request.getLocation().getLongitude(),
                request.getLocation().getAccuracyM(),
                request.getRemarks()
        );

        return new StatusUpdateResponse(
                updated.getId(),
                updated.getStatus().name(),
                previousStatus,
                updated.getDepartedAt(),
                updated.getArrivedAt(),
                updated.getDurationMin(),
                loginUser.getUsername()
        );
    }
}