package com.mediflow.hms.doctor_service.utils.validators;

import com.mediflow.hms.doctor_service.enums.Specialization;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

import java.util.Set;

public class SpecializationValidator implements ConstraintValidator<ValidSpecialization, Set<Specialization>> {
    private static final Set<String> VALID_SPECIALIZATIONS = Set.of("CARDIOLOGY", "NEUROLOGY", "ORTHOPEDICS", "DERMATOLOGY", "PEDIATRICS", "GENERAL_MEDICINE", "RADIOLOGY", "PSYCHIATRY", "ONCOLOGY", "ENT");

    @Override
    public boolean isValid(Set<Specialization> value, ConstraintValidatorContext context) {
        return value.stream().allMatch(role -> VALID_SPECIALIZATIONS.contains(role.name()));
    }
}
