package com.mediflow.hms.patient_service.utils.validators;

import com.mediflow.hms.patient_service.enums.Gender;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class GenderValidator implements ConstraintValidator<ValidGender, Gender> {
    @Override
    public boolean isValid(Gender value, ConstraintValidatorContext context) {
        return value != null && (value == Gender.MALE || value == Gender.FEMALE || value == Gender.OTHERS || value == Gender.PREFER_NOT_TO_SAY);
    }

}
