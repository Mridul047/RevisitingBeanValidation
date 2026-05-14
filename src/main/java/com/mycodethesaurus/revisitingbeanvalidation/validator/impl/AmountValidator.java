package com.mycodethesaurus.revisitingbeanvalidation.validator.impl;

import com.mycodethesaurus.revisitingbeanvalidation.validator.annotation.ValidAmount;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import java.math.BigDecimal;

public class AmountValidator implements ConstraintValidator<ValidAmount, BigDecimal> {

  private BigDecimal min;
  private BigDecimal max;

  @Override
  public void initialize(ValidAmount annotation) {
    this.min = new BigDecimal(annotation.min());
    this.max = new BigDecimal(annotation.max());
  }

  @Override
  public boolean isValid(BigDecimal value, ConstraintValidatorContext context) {
    if (value == null) {
      return true;
    }

    // Check scale (must be <= 2 decimal places)
    if (value.scale() > 2) {
      return false;
    }

    // Check if value is within range
    return value.compareTo(min) >= 0 && value.compareTo(max) <= 0;
  }
}
