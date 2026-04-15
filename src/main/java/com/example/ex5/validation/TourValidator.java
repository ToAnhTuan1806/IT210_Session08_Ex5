package com.example.ex5.validation;

import com.example.ex5.dto.TourDto;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class TourValidator implements ConstraintValidator<ValidTour, TourDto> {

    @Override
    public boolean isValid(TourDto dto, ConstraintValidatorContext context) {

        if (dto == null) return true;

        boolean valid = true;
        context.disableDefaultConstraintViolation();

        // check gia
        if (dto.getChildPrice() != null && dto.getAdultPrice() != null) {
            if (dto.getChildPrice() > dto.getAdultPrice()) {
                context.buildConstraintViolationWithTemplate("Gia tre em phai <= nguoi lon")
                        .addPropertyNode("childPrice")
                        .addConstraintViolation();
                valid = false;
            }
        }

        // check ngay
        if (dto.getStartDate() != null && dto.getEndDate() != null) {
            if (!dto.getEndDate().isAfter(dto.getStartDate())) {
                context.buildConstraintViolationWithTemplate("Ngay ket thuc phai sau ngay khoi hanh")
                        .addPropertyNode("endDate")
                        .addConstraintViolation();
                valid = false;
            }
        }
        return valid;
    }
}
