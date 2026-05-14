package com.mycodethesaurus.revisitingbeanvalidation.validator;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.mock;

import com.mycodethesaurus.revisitingbeanvalidation.validator.annotation.ValidAmount;
import com.mycodethesaurus.revisitingbeanvalidation.validator.impl.AmountValidator;
import jakarta.validation.ConstraintValidatorContext;
import java.math.BigDecimal;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class AmountValidatorTest {
  private AmountValidator validator;
  private ConstraintValidatorContext context;
  private ValidAmount annotation;

  @BeforeEach
  void setUp() {
    validator = new AmountValidator();
    context = mock(ConstraintValidatorContext.class);
    annotation = mock(ValidAmount.class);
  }

  @Test
  void validAmount_shouldReturnTrue() {
    org.mockito.Mockito.when(annotation.min()).thenReturn("0.01");
    org.mockito.Mockito.when(annotation.max()).thenReturn("999999999.99");
    validator.initialize(annotation);

    assertTrue(validator.isValid(new BigDecimal("100.50"), context));
  }

  @Test
  void amountAtMinimum_shouldReturnTrue() {
    org.mockito.Mockito.when(annotation.min()).thenReturn("0.01");
    org.mockito.Mockito.when(annotation.max()).thenReturn("999999999.99");
    validator.initialize(annotation);

    assertTrue(validator.isValid(new BigDecimal("0.01"), context));
  }

  @Test
  void amountAtMaximum_shouldReturnTrue() {
    org.mockito.Mockito.when(annotation.min()).thenReturn("0.01");
    org.mockito.Mockito.when(annotation.max()).thenReturn("999999999.99");
    validator.initialize(annotation);

    assertTrue(validator.isValid(new BigDecimal("999999999.99"), context));
  }

  @Test
  void amountBelowMinimum_shouldReturnFalse() {
    org.mockito.Mockito.when(annotation.min()).thenReturn("0.01");
    org.mockito.Mockito.when(annotation.max()).thenReturn("999999999.99");
    validator.initialize(annotation);

    assertFalse(validator.isValid(new BigDecimal("0.00"), context));
  }

  @Test
  void amountAboveMaximum_shouldReturnFalse() {
    org.mockito.Mockito.when(annotation.min()).thenReturn("0.01");
    org.mockito.Mockito.when(annotation.max()).thenReturn("999999999.99");
    validator.initialize(annotation);

    assertFalse(validator.isValid(new BigDecimal("1000000000.00"), context));
  }

  @Test
  void amountWithMoreThanTwoDecimals_shouldReturnFalse() {
    org.mockito.Mockito.when(annotation.min()).thenReturn("0.01");
    org.mockito.Mockito.when(annotation.max()).thenReturn("999999999.99");
    validator.initialize(annotation);

    assertFalse(validator.isValid(new BigDecimal("100.123"), context));
  }

  @Test
  void nullAmount_shouldReturnTrue() {
    org.mockito.Mockito.when(annotation.min()).thenReturn("0.01");
    org.mockito.Mockito.when(annotation.max()).thenReturn("999999999.99");
    validator.initialize(annotation);

    assertTrue(validator.isValid(null, context));
  }
}
