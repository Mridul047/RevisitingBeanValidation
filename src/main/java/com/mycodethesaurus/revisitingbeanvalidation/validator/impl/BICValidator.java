package com.mycodethesaurus.revisitingbeanvalidation.validator.impl;

import com.mycodethesaurus.revisitingbeanvalidation.validator.annotation.ValidBIC;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class BICValidator implements ConstraintValidator<ValidBIC, String> {

  private static final String BIC_PATTERN = "^[A-Z]{4}[A-Z]{2}[A-Z0-9]{2}([A-Z0-9]{3})?$";

  @Override
  public boolean isValid(String value, ConstraintValidatorContext context) {
    if (value == null) {
      return true;
    }

    // Check length (must be 8 or 11)
    if (value.length() != 8 && value.length() != 11) {
      return false;
    }

    // Validate pattern
    return value.matches(BIC_PATTERN);
  }
}
