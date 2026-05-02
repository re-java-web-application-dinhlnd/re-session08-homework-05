package com.re.bai5.dto;

import com.re.bai5.validator.ValidPrice;
import com.re.bai5.validator.ValidSchedule;
import com.re.bai5.validator.ValidTourCode;
import jakarta.validation.constraints.*;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;

@ValidPrice(message = "Giá tiền không hợp lệ vé trẻ em phải rẻ hơn giá người lớn !")
@ValidSchedule(message = "Ngày bắt đầu phải trước ngày kết thúc !")
public class TourDto {
    @NotBlank(message = "Vui lòng không bỏ trống mã Tour")
    @ValidTourCode
    private String tourCode;

    @NotNull(message = "Vui lòng không bỏ trống giá tiền người lớn!")
    @Positive(message = "Giá tiền phải lớn hơn 0")
    private Double adultPrice;

    @NotNull(message = "Vui lòng không bỏ trống giá tiền trẻ em!")
    @Positive(message = "Giá tiền phải lớn hơn 0")
    private Double childPrice;

    @NotNull(message = "Vui lòng không bỏ trống ngày khởi hành")
    @FutureOrPresent(message = "Vui lòng không chọn ngày quá khứ")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate startDate;

    @NotNull(message = "Vui lòng không bỏ trống ngày kết thúc")
    @FutureOrPresent(message = "Vui lòng không chọn ngày quá khứ")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate endDate;

    public TourDto() {
    }

    public TourDto(String tourCode, Double adultPrice, Double childPrice, LocalDate startDate, LocalDate endDate) {
        this.tourCode = tourCode;
        this.adultPrice = adultPrice;
        this.childPrice = childPrice;
        this.startDate = startDate;
        this.endDate = endDate;
    }

    public String getTourCode() {
        return tourCode;
    }

    public void setTourCode(String tourCode) {
        this.tourCode = tourCode;
    }

    public Double getAdultPrice() {
        return adultPrice;
    }

    public void setAdultPrice(Double adultPrice) {
        this.adultPrice = adultPrice;
    }

    public Double getChildPrice() {
        return childPrice;
    }

    public void setChildPrice(Double childPrice) {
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
