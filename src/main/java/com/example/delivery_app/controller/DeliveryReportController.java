package com.example.delivery_app.controller;

import java.math.BigDecimal;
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
import org.springframework.web.bind.annotation.RequestParam;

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
    public String create(@ModelAttribute DeliveryReport report,
                          @RequestParam(required = false) BigDecimal departLat,
                          @RequestParam(required = false) BigDecimal departLng,
                          @RequestParam(required = false) Integer departAccuracyM,
                          Authentication authentication) {

        User loginUser = userRepository.findByUsername(authentication.getName())
                .orElseThrow(() -> new IllegalStateException("ログインユーザーが見つかりません"));

        report.setDriver(loginUser.getDriver());
        report.setStatus(ReportStatus.出発);
        report.setDepartedAt(LocalDateTime.now());
        report.setCreatedAt(LocalDateTime.now());
        report.setDepartLat(departLat);
        report.setDepartLng(departLng);
        report.setDepartAccuracyM(departAccuracyM);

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
    
    // 編集画面の表示
    @GetMapping("/{id}/edit")
    public String editForm(@PathVariable Long id, Model model) {
        model.addAttribute("report", deliveryReportService.findById(id));
        model.addAttribute("destinations", destinationService.findAll());
        return "report-edit-form";
    }

    // 編集の処理
    @PostMapping("/{id}/edit")
    public String update(@PathVariable Long id, @ModelAttribute DeliveryReport form, Authentication authentication) {

        User loginUser = userRepository.findByUsername(authentication.getName())
                .orElseThrow(() -> new IllegalStateException("ログインユーザーが見つかりません"));

        deliveryReportService.update(id, loginUser, form);
        return "redirect:/driver/reports";
    }

    // 削除の処理
    @PostMapping("/{id}/delete")
    public String delete(@PathVariable Long id, Authentication authentication) {

        User loginUser = userRepository.findByUsername(authentication.getName())
                .orElseThrow(() -> new IllegalStateException("ログインユーザーが見つかりません"));

        deliveryReportService.delete(id, loginUser);
        return "redirect:/driver/reports";
    }
}