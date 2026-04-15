package com.example.ex5.dto;

import com.example.ex5.validation.ValidTour;
import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Pattern;

import java.time.LocalDate;

@ValidTour
public class TourDto {
    @Pattern(regexp = "^(VN|INT)_\\d{5}$",
            message = "Ma tour phai dang VN_12345 hoac INT_12345")
    private String tourCode;

    @Min(value = 1, message = "Gia nguoi lon phai > 0")
    private Long adultPrice;

    @Min(value = 1, message = "Gia tre em phai > 0")
    private Long childPrice;

    @FutureOrPresent(message = "Ngay khoi hanh phai tu hom nay")
    private LocalDate startDate;

    private LocalDate endDate;

    public String getTourCode() {
        return tourCode;
    }

    public void setTourCode(String tourCode) {
        this.tourCode = tourCode;
    }

    public Long getAdultPrice() {
        return adultPrice;
    }

    public void setAdultPrice(Long adultPrice) {
        this.adultPrice = adultPrice;
    }

    public Long getChildPrice() {
        return childPrice;
    }

    public void setChildPrice(Long childPrice) {
        this.childPrice = childPrice;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public void setStartDate(LocalDate startDate) {
        this.startDate = startDate;
    }

    public LocalDate getEndDate() {
        return endDate;
    }

    public void setEndDate(LocalDate endDate) {
        this.endDate = endDate;
    }
}
