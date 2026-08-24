package com.example.delivery_app.controller;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.example.delivery_app.entity.DeliveryReport;
import com.example.delivery_app.entity.ReportStatus;
import com.example.delivery_app.entity.User;
import com.example.delivery_app.entity.UserRole;
import com.example.delivery_app.repository.UserRepository;
import com.example.delivery_app.service.DeliveryReportService;
import com.example.delivery_app.service.DestinationService;

@Controller
@RequestMapping("/driver/reports")
public class DeliveryReportController {

    private final DeliveryReportService deliveryReportService;
    private final DestinationService destinationService;
    private final UserRepository userRepository;

    public DeliveryReportController(DeliveryReportService deliveryReportService,
                                     DestinationService destinationService,
                                     UserRepository userRepository) {
        this.deliveryReportService = deliveryReportService;
        this.destinationService = destinationService;
        this.userRepository = userRepository;
    }

    // 一覧表示(ADMINは全件、DRIVERは自分の分だけ)
    @GetMapping
    public String list(Authentication authentication, Model model) {

        User loginUser = userRepository.findByUsername(authentication.getName())
                .orElseThrow(() -> new IllegalStateException("ログインユーザーが見つかりません"));

        List<DeliveryReport> reports;

        if (loginUser.getRole() == UserRole.ADMIN) {
            reports = deliveryReportService.findAll();
        } else {
            reports = deliveryReportService.findByDriverId(loginUser.getDriver().getId());
        }

        model.addAttribute("reports", reports);
        model.addAttribute("loginUser", loginUser);
        return "report-list";
    }

    // 新規登録画面の表示(DRIVERのみ)
    @GetMapping("/new")
    public String newForm(Model model) {
        model.addAttribute("report", new DeliveryReport());
        model.addAttribute("destinations", destinationService.findAll());
        return "report-form";
    }

    // 新規登録の処理(出発登録)
    @PostMapping
    public String create(@ModelAttribute DeliveryReport report, Authentication authentication) {

        User loginUser = userRepository.findByUsername(authentication.getName())
                .orElseThrow(() -> new IllegalStateException("ログインユーザーが見つかりません"));

        report.setDriver(loginUser.getDriver());
        report.setStatus(ReportStatus.出発);
        report.setDepartedAt(LocalDateTime.now());
        report.setCreatedAt(LocalDateTime.now());

        deliveryReportService.save(report);
        return "redirect:/driver/reports";
    }
    
    // 到着登録の処理(一覧画面のボタンから)
    @PostMapping("/{id}/arrive")
    public String arrive(@PathVariable Long id, Authentication authentication) {

        User loginUser = userRepository.findByUsername(authentication.getName())
                .orElseThrow(() -> new IllegalStateException("ログインユーザーが見つかりません"));

        deliveryReportService.updateStatusToArrived(
                id,
                loginUser,
                loginUser.getId(),
                LocalDateTime.now(),
                null,
                null,
                null,
                null
        );

        return "redirect:/driver/reports";
    }
}