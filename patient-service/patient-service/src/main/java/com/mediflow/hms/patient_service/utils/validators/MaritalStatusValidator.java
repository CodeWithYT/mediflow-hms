package com.mediflow.hms.patient_service.utils.validators;

import com.mediflow.hms.patient_service.enums.MaritalStatus;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class MaritalStatusValidator implements ConstraintValidator<ValidMaritalStatus, MaritalStatus> {
    @Override
    public boolean isValid(MaritalStatus value, ConstraintValidatorContext context) {
        return value == MaritalStatus.MARRIED || value == MaritalStatus.UNMARRIED || value == MaritalStatus.DIVORCED || value == MaritalStatus.WIDOWED;
    }
}
