package com.example.delivery_app.entity;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "delivery_reports")
public class DeliveryReport {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "driver_id", nullable = false)
    private Driver driver;

    @ManyToOne
    @JoinColumn(name = "destination_id", nullable = false)
    private Destination destination;

    @Column(name = "work_date")
    private LocalDate workDate;

    @Enumerated(EnumType.STRING)
    private ReportStatus status;

    @Column(name = "departed_at")
    private LocalDateTime departedAt;

    @Column(name = "depart_lat")
    private BigDecimal departLat;

    @Column(name = "depart_lng")
    private BigDecimal departLng;

    @Column(name = "depart_accuracy_m")
    private Integer departAccuracyM;

    @Column(name = "arrived_at")
    private LocalDateTime arrivedAt;

    @Column(name = "arrive_lat")
    private BigDecimal arriveLat;

    @Column(name = "arrive_lng")
    private BigDecimal arriveLng;

    @Column(name = "arrive_accuracy_m")
    private Integer arriveAccuracyM;

    @Column(name = "distance_km")
    private BigDecimal distanceKm;

    @Column(name = "duration_min")
    private Integer durationMin;

    private String remarks;

    @Column(name = "created_at")
    private LocalDateTime createdAt;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Driver getDriver() {
        return driver;
    }

    public void setDriver(Driver driver) {
        this.driver = driver;
    }

    public Destination getDestination() {
        return destination;
    }

    public void setDestination(Destination destination) {
        this.destination = destination;
    }

    public LocalDate getWorkDate() {
        return workDate;
    }

    public void setWorkDate(LocalDate workDate) {
        this.workDate = workDate;
    }

    public ReportStatus getStatus() {
        return status;
    }

    public void setStatus(ReportStatus status) {
        this.status = status;
    }

    public LocalDateTime getDepartedAt() {
        return departedAt;
    }

    public void setDepartedAt(LocalDateTime departedAt) {
        this.departedAt = departedAt;
    }

    public BigDecimal getDepartLat() {
        return departLat;
    }

    public void setDepartLat(BigDecimal departLat) {
        this.departLat = departLat;
    }

    public BigDecimal getDepartLng() {
        return departLng;
    }

    public void setDepartLng(BigDecimal departLng) {
        this.departLng = departLng;
    }

    public Integer getDepartAccuracyM() {
        return departAccuracyM;
    }

    public void setDepartAccuracyM(Integer departAccuracyM) {
        this.departAccuracyM = departAccuracyM;
    }

    public LocalDateTime getArrivedAt() {
        return arrivedAt;
    }

    public void setArrivedAt(LocalDateTime arrivedAt) {
        this.arrivedAt = arrivedAt;
    }

    public BigDecimal getArriveLat() {
        return arriveLat;
    }

    public void setArriveLat(BigDecimal arriveLat) {
        this.arriveLat = arriveLat;
    }

    public BigDecimal getArriveLng() {
        return arriveLng;
    }

    public void setArriveLng(BigDecimal arriveLng) {
        this.arriveLng = arriveLng;
    }

    public Integer getArriveAccuracyM() {
        return arriveAccuracyM;
    }

    public void setArriveAccuracyM(Integer arriveAccuracyM) {
        this.arriveAccuracyM = arriveAccuracyM;
    }

    public BigDecimal getDistanceKm() {
        return distanceKm;
    }

    public void setDistanceKm(BigDecimal distanceKm) {
        this.distanceKm = distanceKm;
    }

    public Integer getDurationMin() {
        return durationMin;
    }

    public void setDurationMin(Integer durationMin) {
        this.durationMin = durationMin;
    }

    public String getRemarks() {
        return remarks;
    }

    public void setRemarks(String remarks) {
        this.remarks = remarks;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
}