package com.mycodethesaurus.revisitingbeanvalidation.validator;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.mock;

import com.mycodethesaurus.revisitingbeanvalidation.validator.impl.IBANValidator;
import jakarta.validation.ConstraintValidatorContext;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class IBANValidatorTest {
  private IBANValidator validator;
  private ConstraintValidatorContext context;

  @BeforeEach
  void setUp() {
    validator = new IBANValidator();
    context = mock(ConstraintValidatorContext.class);
  }

  @Test
  void validIBANGB_shouldReturnTrue() {
    assertTrue(validator.isValid("GB82WEST12345698765432", context));
  }

  @Test
  void validIBANDE_shouldReturnTrue() {
    assertTrue(validator.isValid("DE89370400440532013000", context));
  }

  @Test
  void validIBANFR_shouldReturnTrue() {
    assertTrue(validator.isValid("FR1420041010050500013M02606", context));
  }

  @Test
  void validIBANWithSpaces_shouldReturnTrue() {
    assertTrue(validator.isValid("GB82 WEST 1234 5698 7654 32", context));
  }

  @Test
  void invalidChecksum_shouldReturnFalse() {
    assertFalse(validator.isValid("GB82WEST12345698765433", context));
  }

  @Test
  void tooShort_shouldReturnFalse() {
    assertFalse(validator.isValid("GB82", context));
  }

  @Test
  void tooLong_shouldReturnFalse() {
    assertFalse(validator.isValid("GB82WEST123456987654321234567890123456", context));
  }

  @Test
  void invalidCountryCode_shouldReturnFalse() {
    assertFalse(validator.isValid("1282WEST12345698765432", context));
  }

  @Test
  void invalidCheckDigits_shouldReturnFalse() {
    assertFalse(validator.isValid("GBABWEST12345698765432", context));
  }

  @Test
  void emptyIBAN_shouldReturnFalse() {
    assertFalse(validator.isValid("", context));
  }

  @Test
  void nullIBAN_shouldReturnTrue() {
    assertTrue(validator.isValid(null, context));
  }
}
