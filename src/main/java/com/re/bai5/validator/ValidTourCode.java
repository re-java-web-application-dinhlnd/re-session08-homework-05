package com.re.bai5.validator;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Target(ElementType.FIELD)
@Retention(RetentionPolicy.RUNTIME)
@Constraint(validatedBy = ValidTourCodeValidator.class)
public @interface ValidTourCode {
    String message() default "Mã Tour không hợp lệ - phải bắt đầu bằng VN_ hoặc INT_";
    Class<?>[] groups() default {};
    Class<? extends Payload>[] payload() default {};
}
