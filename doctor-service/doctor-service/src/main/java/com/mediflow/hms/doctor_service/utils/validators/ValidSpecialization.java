package com.mediflow.hms.doctor_service.utils.validators;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.Target;

import static java.lang.annotation.RetentionPolicy.RUNTIME;

@Target({ElementType.FIELD})
@Retention(RUNTIME)
@Constraint(validatedBy = SpecializationValidator.class)
public @interface ValidSpecialization {
    String message() default "Invalid specialization";
    Class<?>[] groups() default {};
    Class<? extends Payload>[] payload() default {};
}
