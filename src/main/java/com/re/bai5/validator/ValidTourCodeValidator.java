package com.re.bai5.validator;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class ValidTourCodeValidator implements ConstraintValidator<ValidTourCode, String> {
    @Override
    public boolean isValid(String value, ConstraintValidatorContext context) {
        if(value == null){
            return true;
        }

        return value.matches("^VN_\\d{5}$") || value.matches("^INT_\\d{5}$");
    }
}
