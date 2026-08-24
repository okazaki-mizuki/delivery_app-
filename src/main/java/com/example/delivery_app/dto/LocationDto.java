package com.example.delivery_app.dto;

import java.math.BigDecimal;

public class LocationDto {

    private BigDecimal latitude;
    private BigDecimal longitude;
    private Integer accuracyM;

    public BigDecimal getLatitude() {
        return latitude;
    }

    public void setLatitude(BigDecimal latitude) {
        this.latitude = latitude;
    }

    public BigDecimal getLongitude() {
        return longitude;
    }

    public void setLongitude(BigDecimal longitude) {
        this.longitude = longitude;
    }

    public Integer getAccuracyM() {
        return accuracyM;
    }

    public void setAccuracyM(Integer accuracyM) {
        this.accuracyM = accuracyM;
    }
}