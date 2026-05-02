package com.re.bai5.validator;

import com.re.bai5.dto.TourDto;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;


import java.time.LocalDate;


public class ValidScheduleValidator implements ConstraintValidator<ValidSchedule, TourDto> {
    @Override
    public boolean isValid(TourDto value, ConstraintValidatorContext context) {
        if(value == null) return true;

        LocalDate startDate = value.getStartDate();
        LocalDate endDate = value.getEndDate();

        if(startDate == null || endDate == null) return true;

        if(!startDate.isBefore(endDate)){

            context.buildConstraintViolationWithTemplate(context.getDefaultConstraintMessageTemplate())
                    .addPropertyNode("endDate")
                    .addConstraintViolation();

            return false;
        }

        return true;
    }
}
