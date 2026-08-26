package com.example.delivery_app.service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

import org.springframework.stereotype.Service;

import com.example.delivery_app.entity.DeliveryReport;
import com.example.delivery_app.entity.ReportStatus;
import com.example.delivery_app.entity.User;
import com.example.delivery_app.entity.UserRole;
import com.example.delivery_app.repository.DeliveryReportRepository;

@Service
public class DeliveryReportService {

    private final DeliveryReportRepository deliveryReportRepository;

    public DeliveryReportService(DeliveryReportRepository deliveryReportRepository) {
        this.deliveryReportRepository = deliveryReportRepository;
    }

    // 全件取得(ADMIN用)
    public List<DeliveryReport> findAll() {
        return deliveryReportRepository.findAll();
    }

    // 特定ドライバーの日報だけ取得(DRIVER用)
    public List<DeliveryReport> findByDriverId(Long driverId) {
        return deliveryReportRepository.findByDriverId(driverId);
    }

    public DeliveryReport findById(Long id) {
        return deliveryReportRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("日報が見つかりません: id=" + id));
    }

    public void save(DeliveryReport report) {
        deliveryReportRepository.save(report);
    }

    public DeliveryReport updateStatusToArrived(Long reportId, User loginUser, Long requestUserId, LocalDateTime eventAt, BigDecimal lat, BigDecimal lng, Integer accuracyM, String remarks) {

        //①レポートを取得
        DeliveryReport report = findById(reportId);

        //②権限チェック:　DRIVERは自分のレポートのみ更新可
        if (loginUser.getRole() == UserRole.DRIVER) {
            if (!report.getDriver().getId().equals(loginUser.getDriver().getId())) {
                throw new SecurityException("自分のレポート以外は更新できません");
            }
        }
        //③userIdの照合:　リクエストのuserIdとログイン中のユーザーのIDが一致するか
        if (!loginUser.getId().equals(requestUserId)) {
            throw new SecurityException("userIdがログイン中のユーザーと一致しません");
        }

        //④ステータス遷移のチェック:　出発→到着　のみ許可
        if (report.getStatus() != ReportStatus.出発) {
            throw new IllegalStateException("出発の状態でないと到着できません");
        }

        //⑤到着情報をセット
        report.setStatus(ReportStatus.到着);
        report.setArrivedAt(eventAt);
        report.setArriveLat(lat);
        report.setArriveLng(lng);
        report.setArriveAccuracyM(accuracyM);
        if (remarks != null) {
            report.setRemarks(remarks);
        }

        //⑥所要時間を自動計算（分単位）
        long minutes = java.time.Duration.between(report.getDepartedAt(), eventAt).toMinutes();
        report.setDurationMin((int) minutes);

        deliveryReportRepository.save(report);

        return report;
    }

    // 権限チェック: DRIVERは自分のレポートのみ操作可
    private void checkAccess(DeliveryReport report, User loginUser) {
        if (loginUser.getRole() == UserRole.DRIVER) {
            if (!report.getDriver().getId().equals(loginUser.getDriver().getId())) {
                throw new SecurityException("自分のレポート以外は操作できません");
            }
        }
    }

    // 編集
    public void update(Long id, User loginUser, DeliveryReport form) {
    	if (loginUser.getRole() == UserRole.ADMIN) {
    		throw new SecurityException("管理者は日報を編集できません");
    	}
    	
        DeliveryReport report = findById(id);
        checkAccess(report, loginUser);

        report.setDestination(form.getDestination());
        report.setWorkDate(form.getWorkDate());
        report.setRemarks(form.getRemarks());

        deliveryReportRepository.save(report);
    }

    // 削除
    public void delete(Long id, User loginUser) {
    	if (loginUser.getRole() == UserRole.ADMIN) {
    		throw new SecurityException("管理者は日報を錯書できません");
    	}
    	
        DeliveryReport report = findById(id);
        checkAccess(report, loginUser);

        deliveryReportRepository.deleteById(id);
    }

}