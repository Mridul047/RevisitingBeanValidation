package com.mycodethesaurus.revisitingbeanvalidation.validator;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.mock;

import com.mycodethesaurus.revisitingbeanvalidation.validator.impl.CurrencyValidator;
import jakarta.validation.ConstraintValidatorContext;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class CurrencyValidatorTest {
  private CurrencyValidator validator;
  private ConstraintValidatorContext context;

  @BeforeEach
  void setUp() {
    validator = new CurrencyValidator();
    context = mock(ConstraintValidatorContext.class);
  }

  @Test
  void validCurrencyUSD_shouldReturnTrue() {
    assertTrue(validator.isValid("USD", context));
  }

  @Test
  void validCurrencyEUR_shouldReturnTrue() {
    assertTrue(validator.isValid("EUR", context));
  }

  @Test
  void validCurrencyGBP_shouldReturnTrue() {
    assertTrue(validator.isValid("GBP", context));
  }

  @Test
  void lowercaseCurrency_shouldReturnFalse() {
    assertFalse(validator.isValid("usd", context));
  }

  @Test
  void tooShortCurrency_shouldReturnFalse() {
    assertFalse(validator.isValid("US", context));
  }

  @Test
  void tooLongCurrency_shouldReturnFalse() {
    assertFalse(validator.isValid("USDD", context));
  }

  @Test
  void notInSetCurrency_shouldReturnFalse() {
    assertFalse(validator.isValid("XXX", context));
  }

  @Test
  void numericCurrency_shouldReturnFalse() {
    assertFalse(validator.isValid("123", context));
  }

  @Test
  void emptyCurrency_shouldReturnFalse() {
    assertFalse(validator.isValid("", context));
  }

  @Test
  void nullCurrency_shouldReturnTrue() {
    assertTrue(validator.isValid(null, context));
  }
}
