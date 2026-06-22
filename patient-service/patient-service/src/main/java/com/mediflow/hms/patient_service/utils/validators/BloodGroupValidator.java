package com.mediflow.hms.patient_service.utils.validators;

import com.mediflow.hms.patient_service.enums.BloodGroup;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

import java.util.Set;

public class BloodGroupValidator implements ConstraintValidator<ValidBloodGroup, BloodGroup> {
    private static final Set<String> VALID_GROUPS = Set.of( "A+", "A-", "B+", "B-", "AB+", "AB-", "O+", "O-");
    @Override
    public boolean isValid(BloodGroup value, ConstraintValidatorContext context) {
        return VALID_GROUPS.contains(value.getLabel().toUpperCase());
    }
}
