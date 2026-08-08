package com.example.session07.validation;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

//exercise 6
public class ViettelPhoneValidator implements ConstraintValidator<ViettelPhone, String> {
    @Override
    public boolean isValid(String value, ConstraintValidatorContext context) {
        if(value == null) {
            return true;
        }else if(value.startsWith("086")||value.startsWith("032")||value.startsWith("096")||value.startsWith("097")||value.startsWith("098")) {
            return true;
        }else {
            return false;
        }
    }
}
