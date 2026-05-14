package com.mycodethesaurus.revisitingbeanvalidation.validator;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.mock;

import com.mycodethesaurus.revisitingbeanvalidation.validator.impl.CardNumberValidator;
import jakarta.validation.ConstraintValidatorContext;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class CardNumberValidatorTest {
  private CardNumberValidator validator;
  private ConstraintValidatorContext context;

  @BeforeEach
  void setUp() {
    validator = new CardNumberValidator();
    context = mock(ConstraintValidatorContext.class);
  }

  @Test
  void validVisaCard_shouldReturnTrue() {
    assertTrue(validator.isValid("4532015112830366", context));
  }

  @Test
  void validMastercardCard_shouldReturnTrue() {
    assertTrue(validator.isValid("5425233430109903", context));
  }

  @Test
  void validAmexCard_shouldReturnTrue() {
    assertTrue(validator.isValid("378282246310005", context));
  }

  @Test
  void validCardWithSpaces_shouldReturnTrue() {
    assertTrue(validator.isValid("4532 0151 1283 0366", context));
  }

  @Test
  void validCardWithDashes_shouldReturnTrue() {
    assertTrue(validator.isValid("4532-0151-1283-0366", context));
  }

  @Test
  void wrongChecksum_shouldReturnFalse() {
    assertFalse(validator.isValid("4532015112830367", context));
  }

  @Test
  void tooShort_shouldReturnFalse() {
    assertFalse(validator.isValid("123", context));
  }

  @Test
  void tooLong_shouldReturnFalse() {
    assertFalse(validator.isValid("12345678901234567890", context));
  }

  @Test
  void nonNumeric_shouldReturnFalse() {
    assertFalse(validator.isValid("abcd1234efgh5678", context));
  }

  @Test
  void emptyCard_shouldReturnFalse() {
    assertFalse(validator.isValid("", context));
  }

  @Test
  void nullCard_shouldReturnTrue() {
    assertTrue(validator.isValid(null, context));
  }
}
