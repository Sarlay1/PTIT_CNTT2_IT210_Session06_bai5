package com.example.session8_bai5.validator;


import com.example.session8_bai5.dto.TourDto;
import com.example.session8_bai5.annotation.ValidTour;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class TourValidator implements ConstraintValidator<ValidTour, TourDto> {

    @Override
    public boolean isValid(TourDto dto, ConstraintValidatorContext context) {

        if (dto == null) return true;

        boolean valid = true;

        if (dto.getChildPrice() != null && dto.getAdultPrice() != null &&
                dto.getChildPrice() > dto.getAdultPrice()) {

            context.disableDefaultConstraintViolation();

            context.buildConstraintViolationWithTemplate("Giá trẻ em phải <= giá người lớn")
                    .addPropertyNode("childPrice")
                    .addConstraintViolation();

            valid = false;
        }

        if (dto.getStartDate() != null && dto.getEndDate() != null &&
                dto.getEndDate().isBefore(dto.getStartDate())) {

            context.disableDefaultConstraintViolation();

            context.buildConstraintViolationWithTemplate("Ngày kết thúc phải sau ngày khởi hành")
                    .addPropertyNode("endDate")
                    .addConstraintViolation();

            valid = false;
        }

        return valid;
    }
}