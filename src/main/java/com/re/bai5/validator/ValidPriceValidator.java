package com.re.bai5.validator;

import com.re.bai5.dto.TourDto;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class ValidPriceValidator implements ConstraintValidator<ValidPrice, TourDto> {
    @Override
    public boolean isValid(TourDto value, ConstraintValidatorContext context) {
        if(value == null)   return true;

        Double adultPrice= value.getAdultPrice();
        Double childPrice = value.getChildPrice();

        if(adultPrice == null || childPrice == null)    return true;

        if(childPrice.compareTo(adultPrice) > 0){
            context.buildConstraintViolationWithTemplate(context.getDefaultConstraintMessageTemplate())
                    .addPropertyNode("childPrice")
                    .addConstraintViolation();

            return false;
        }

        return true;
    }
}
