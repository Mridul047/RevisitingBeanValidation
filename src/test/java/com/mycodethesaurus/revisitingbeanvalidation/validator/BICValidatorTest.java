package com.mycodethesaurus.revisitingbeanvalidation.validator;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.mock;

import com.mycodethesaurus.revisitingbeanvalidation.validator.impl.BICValidator;
import jakarta.validation.ConstraintValidatorContext;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class BICValidatorTest {
  private BICValidator validator;
  private ConstraintValidatorContext context;

  @BeforeEach
  void setUp() {
    validator = new BICValidator();
    context = mock(ConstraintValidatorContext.class);
  }

  @Test
  void validBIC8Characters_shouldReturnTrue() {
    assertTrue(validator.isValid("DEUTDEFF", context));
  }

  @Test
  void validBIC11Characters_shouldReturnTrue() {
    assertTrue(validator.isValid("DEUTDEFFXXX", context));
  }

  @Test
  void validBICChasus_shouldReturnTrue() {
    assertTrue(validator.isValid("CHASUS33", context));
  }

  @Test
  void validBICWithDigitsInLocation_shouldReturnTrue() {
    assertTrue(validator.isValid("DEUTDE12", context));
  }

  @Test
  void tooShort_shouldReturnFalse() {
    assertFalse(validator.isValid("DEUT", context));
  }

  @Test
  void tooLong_shouldReturnFalse() {
    assertFalse(validator.isValid("DEUTDEFFXXXX", context));
  }

  @Test
  void lowercase_shouldReturnFalse() {
    assertFalse(validator.isValid("deutdeff", context));
  }

  @Test
  void digitsInBankCode_shouldReturnFalse() {
    assertFalse(validator.isValid("12UTDEFF", context));
  }

  @Test
  void wrongLength_shouldReturnFalse() {
    assertFalse(validator.isValid("DEUT12FF123", context));
  }

  @Test
  void emptyBIC_shouldReturnFalse() {
    assertFalse(validator.isValid("", context));
  }

  @Test
  void nullBIC_shouldReturnTrue() {
    assertTrue(validator.isValid(null, context));
  }
}
